FROM maven:3.9.6-eclipse-temurin-21

# Arbeitsverzeichnis im Container
WORKDIR /project

# Der dev-Modus benötigt die Projektdateien. 
# Diese werden über das Volume in docker-compose bereitgestellt.
# Wir installieren hier nur die Basis-Abhängigkeiten vorab, falls nötig.
EXPOSE 9080 9443 7777