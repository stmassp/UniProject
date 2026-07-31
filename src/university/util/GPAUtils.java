package university.util;

import university.entities.Enrollment;
import university.entities.Student;

public class GPAUtils {

    public static double calculateGPA(Enrollment[] enrollments, Student student) {
        double total = 0;
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e != null && e.getStudent().equals(student) && e.getGrade().isGraded()) {
                total += e.getGrade().getPoints();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total / count) * 100.0) / 100.0;
    }

    public static double calculateCourseGPA(Enrollment[] enrollments, int courseId) {
        double total = 0;
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e != null && e.getCourse().getId() == courseId && e.getGrade().isGraded()) {
                total += e.getGrade().getPoints();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((total / count) * 100.0) / 100.0;
    }

    // Bubble sort студентів за GPA (спадання)
    public static Student[] topStudentsByGPA(Student[] students, Enrollment[] enrollments, int topN) {
        int size = 0;
        for (Student s : students) { if (s != null) size++; }

        Student[] sorted = new Student[size];
        double[] gpas = new double[size];
        int idx = 0;
        for (Student s : students) {
            if (s != null) {
                sorted[idx] = s;
                gpas[idx] = calculateGPA(enrollments, s);
                idx++;
            }
        }

        // Bubble sort за спаданням GPA
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (gpas[j] < gpas[j + 1]) {
                    double tmpGpa = gpas[j]; gpas[j] = gpas[j + 1]; gpas[j + 1] = tmpGpa;
                    Student tmpS = sorted[j]; sorted[j] = sorted[j + 1]; sorted[j + 1] = tmpS;
                }
            }
        }

        int resultSize = Math.min(topN, size);
        Student[] result = new Student[resultSize];
        for (int i = 0; i < resultSize; i++) result[i] = sorted[i];
        return result;
    }

    // Bubble sort студентів за ПІБ (A→Z)
    public static Student[] sortByName(Student[] students) {
        int size = 0;
        for (Student s : students) { if (s != null) size++; }

        Student[] sorted = new Student[size];
        int idx = 0;
        for (Student s : students) { if (s != null) sorted[idx++] = s; }

        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (sorted[j].getFullName().compareTo(sorted[j + 1].getFullName()) > 0) {
                    Student tmp = sorted[j]; sorted[j] = sorted[j + 1]; sorted[j + 1] = tmp;
                }
            }
        }
        return sorted;
    }
}
