package university.services;

import university.entities.Enrollment;
import university.entities.Student;
import university.enums.Grade;
import university.util.GPAUtils;

public class EnrollmentService {
    private Enrollment[] enrollments = new Enrollment[500];
    private int count = 0;

    public void add(Enrollment enrollment) {
        if (count >= enrollments.length) throw new IllegalStateException("Масив зарахувань переповнений.");
        enrollments[count++] = enrollment;
    }

    public Enrollment[] getAll() {
        Enrollment[] result = new Enrollment[count];
        for (int i = 0; i < count; i++) result[i] = enrollments[i];
        return result;
    }

    public Enrollment findById(int id) {
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getId() == id) return enrollments[i];
        }
        return null;
    }

    public Enrollment[] getByStudent(int studentId) {
        Enrollment[] temp = new Enrollment[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (enrollments[i].getStudent().getId() == studentId) temp[found++] = enrollments[i];
        }
        Enrollment[] result = new Enrollment[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public Enrollment[] getUnpaid() {
        Enrollment[] temp = new Enrollment[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (!enrollments[i].isPaid()) temp[found++] = enrollments[i];
        }
        Enrollment[] result = new Enrollment[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public void setGrade(int enrollmentId, Grade grade) {
        Enrollment e = findById(enrollmentId);
        if (e == null) throw new IllegalArgumentException("Зарахування з ID " + enrollmentId + " не знайдено.");
        e.setGrade(grade);
    }

    public void markPaid(int enrollmentId) {
        Enrollment e = findById(enrollmentId);
        if (e == null) throw new IllegalArgumentException("Зарахування з ID " + enrollmentId + " не знайдено.");
        e.markAsPaid();
    }

    public double getStudentGPA(Student student) {
        return GPAUtils.calculateGPA(enrollments, student);
    }

    public double getCourseGPA(int courseId) {
        return GPAUtils.calculateCourseGPA(enrollments, courseId);
    }

    public void printTranscript(Student student) {
        System.out.println("════════════════════════════════════════");
        System.out.println("ТРАНСКРИПТ: " + student.getFullName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Статус: " + student.getStatus().getDisplayName());
        System.out.println("────────────────────────────────────────");
        Enrollment[] studentEnrollments = getByStudent(student.getId());
        if (studentEnrollments.length == 0) {
            System.out.println("Немає зарахувань.");
        } else {
            for (Enrollment e : studentEnrollments) {
                System.out.printf("  %-30s | Семестр: %-6s | Оцінка: %-3s | Оплата: %s%n",
                        e.getCourse().getName(), e.getSemester(),
                        e.getGrade(), e.isPaid() ? "✓" : "✗");
            }
            System.out.println("────────────────────────────────────────");
            System.out.printf("GPA: %.2f%n", getStudentGPA(student));
        }
        System.out.println("════════════════════════════════════════");
    }

    public Enrollment[] getAllRaw() { return enrollments; }
    public int getCount() { return count; }
}

