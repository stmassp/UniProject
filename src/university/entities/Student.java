package university.entities;

import university.enums.StudentStatus;

public class Student extends Person {
    private int year;
    private StudentStatus status;

    public Student(String fullName, String email, int year) {
        super(fullName, email);
        setYear(year);
        this.status = StudentStatus.ACTIVE;
    }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (year < 1 || year > 6) {
            throw new IllegalArgumentException("Рік навчання має бути від 1 до 6.");
        }
        this.year = year;
    }

    public StudentStatus getStatus() { return status; }
    public void setStatus(StudentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Статус не може бути null.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("[%d] %s | %s | Рік: %d | Статус: %s",
                getId(), getFullName(), getEmail(), year, status.getDisplayName());
    }
}

