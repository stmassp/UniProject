package university.entities;

import university.enums.Grade;
import university.interfaces.Payable;

public class Enrollment implements Payable {
    private static int idCounter = 1;

    private int id;
    private Student student;
    private Course course;
    private String semester;
    private Grade grade;
    private boolean paid;

    public Enrollment(Student student, Course course, String semester) {
        if (student == null) throw new IllegalArgumentException("Студент не може бути null.");
        if (course == null) throw new IllegalArgumentException("Курс не може бути null.");
        if (semester == null || semester.trim().isEmpty()) {
            throw new IllegalArgumentException("Семестр не може бути порожнім.");
        }
        this.id = idCounter++;
        this.student = student;
        this.course = course;
        this.semester = semester;
        this.grade = Grade.NA;
        this.paid = false;
    }

    public int getId() { return id; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public String getSemester() { return semester; }

    public Grade getGrade() { return grade; }
    public void setGrade(Grade grade) {
        if (grade == null) throw new IllegalArgumentException("Оцінка не може бути null.");
        this.grade = grade;
    }

    @Override
    public boolean isPaid() { return paid; }

    @Override
    public void markAsPaid() { this.paid = true; }

    @Override
    public String toString() {
        return String.format("[%d] %s → %s | Семестр: %s | Оцінка: %s | Оплата: %s",
                id, student.getFullName(), course.getName(), semester,
                grade, paid ? "✓" : "✗");
    }
}
