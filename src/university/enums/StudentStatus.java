package university.enums;

public enum StudentStatus {
    ACTIVE("Активний"),
    ON_LEAVE("Академвідпустка"),
    EXPELLED("Відрахований"),
    GRADUATED("Випускник");

    private final String displayName;

    StudentStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

