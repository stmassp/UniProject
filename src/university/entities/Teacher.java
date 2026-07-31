package university.entities;

import university.enums.TeacherPosition;

public class Teacher extends Person {
    private TeacherPosition position;

    public Teacher(String fullName, String email, TeacherPosition position) {
        super(fullName, email);
        setPosition(position);
    }

    public TeacherPosition getPosition() { return position; }
    public void setPosition(TeacherPosition position) {
        if (position == null) {
            throw new IllegalArgumentException("Посада не може бути null.");
        }
        this.position = position;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | Посада: %s",
                getId(), getFullName(), getEmail(), position.getDisplayName());
    }
}

