package dev.java.advanced.jpa.enums;

public enum EngineStatus {

    HYPERDRIVE("H"),
    SUB_LIGHT("S"),
    OFFLINE("O");

    private final String code;

    EngineStatus(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static EngineStatus fromCode(String code) {
        for (EngineStatus s : EngineStatus.values()) {
            if (s.code.equals(code)) {
                return s;
            }
        }
        return OFFLINE;
    }
}
