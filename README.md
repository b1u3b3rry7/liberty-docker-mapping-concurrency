# Advanced Mapping and Concurrency Strategy

## 1. Inheritance Strategies (Vererbung)

In JPA gibt es drei Wege, eine Klassenhierarchie (z. B. Mitarbeiter -> Entwickler, Manager) abzubilden.
  - SINGLE_TABLE (Default)   	Eine Tabelle für alle Klassen. Unterscheidung per DTYPE-Spalte.	Schnellste Performance, da keine Joins nötig. Nachteil: Spalten der Unterklassen müssen NULLABLE sein.
  - JOINED	                    Basis-Tabelle + Spezial-Tabellen für jede Unterklasse.	Beste Normalisierung. Nachteil: Viele Joins bei Abfragen der Basisklasse ("Wer sind alle Mitarbeiter?").
  - TABLE_PER_CLASS	            Jede konkrete Klasse hat eine eigene, komplette Tabelle.	Vermeiden, wenn möglich. Polymorphe Abfragen erfordern teure UNION-Statements.

```java
package com.galactic.model;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "VEHICLE_TYPE")
public abstract class SpaceVehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Convert(converter = EngineStatusConverter.class)
    private EngineStatus status;

    @Version // Das Herzstück für Optimistic Locking
    private Long version;
}
```

## 2. Optimistic vs. Pessimistic Locking

Concurrency-Probleme entstehen, wenn zwei User gleichzeitig denselben Datensatz ändern.
### Optimistic Locking (@Version)

    Wie: Du fügst ein Feld @Version private Long version; hinzu.

    Ablauf: Beim Update prüft JPA: UPDATE ... WHERE id=? AND version=alt. Ist die Version in der DB bereits höher, wirft JPA eine OptimisticLockException.

    Vorteil: Keine echten DB-Locks; skaliert hervorragend.

### Pessimistic Locking

Man geht vom Schlimmsten aus (viele parallele Zugriffe auf gleiche Daten).

    Wie: Man setzt den Lock-Mode beim Laden (z. B. find(Entity.class, id, LockModeType.PESSIMISTIC_WRITE)).

    Ablauf: Die Datenbank sperrt die Zeile (SELECT ... FOR UPDATE), bis die Transaktion beendet ist.

    Vorteil: Garantiert Konsistenz; verhindert, dass andere überhaupt lesen/schreiben können. Achtung: Kann zu Deadlocks und Performance-Flaschenhälsen führen.

Mini-Entscheidungshilfe

“User speichert Profil / Kursdaten / Stammdaten” → optimistisch

“Viele gleichzeitige Buchungen auf denselben Kurs-Platz / Bestand” → eher pessimistisch

“Kollision ist selten, aber möglich” → optimistisch + sauberer Fehler/Retry

## 3. Attribute Converters (@Convert)

Manchmal passen Java-Typen nicht 1:1 zu SQL-Typen. Ein Converter übersetzt "on the fly".

    Beispiel: Du hast ein Enum Status { ACTIVE, INACTIVE }, willst aber in der DB nur "A" oder "I" speichern, um Platz zu sparen oder alte Konventionen zu erfüllen.

    Vorteil: Dein Java-Code bleibt sauber (nutzt Enums), die DB bleibt kompakt.

    Anwendung: Verschlüsselung von Feldern (String in Java -> Encrypted String in DB) oder komplexe Datentypen wie java.time.Period.

```java
package com.galactic.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

public enum EngineStatus {
    HYPERDRIVE("H"), SUB_LIGHT("S"), OFFLINE("O");

    private final String code;

    EngineStatus(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static EngineStatus fromCode(String code) {
        for (EngineStatus s : EngineStatus.values()) {
            if (s.code.equals(code)) return s;
        }
        return OFFLINE;
    }
}
```

```java
@Converter(autoApply = true)
class EngineStatusConverter implements AttributeConverter<EngineStatus, String> {
    @Override
    public String convertToDatabaseColumn(EngineStatus status) {
        return status == null ? null : status.getCode();
    }

    @Override
    public EngineStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : EngineStatus.fromCode(dbData);
    }
}
```

