package university.enums;

public enum TeacherPosition {
    ASSISTANT("Асистент"),
    LECTURER("Лектор"),
    PROFESSOR("Професор");

    private final String displayName;

    TeacherPosition(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

