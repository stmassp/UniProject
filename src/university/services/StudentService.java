package university.services;

import university.entities.Student;
import university.enums.StudentStatus;
import university.util.GPAUtils;

public class StudentService {
    private Student[] students = new Student[100];
    private int count = 0;

    public void add(Student student) {
        if (count >= students.length) throw new IllegalStateException("Масив студентів переповнений.");
        students[count++] = student;
    }

    public Student[] getAll() {
        Student[] result = new Student[count];
        for (int i = 0; i < count; i++) result[i] = students[i];
        return result;
    }

    public Student findById(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) return students[i];
        }
        return null;
    }

    public Student[] searchByNameOrEmail(String query) {
        String q = query.toLowerCase();
        Student[] temp = new Student[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getFullName().toLowerCase().contains(q)
                    || students[i].getEmail().toLowerCase().contains(q)) {
                temp[found++] = students[i];
            }
        }
        Student[] result = new Student[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public Student[] filterByStatus(StudentStatus status) {
        Student[] temp = new Student[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getStatus() == status) temp[found++] = students[i];
        }
        Student[] result = new Student[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public Student[] filterByYear(int year) {
        Student[] temp = new Student[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (students[i].getYear() == year) temp[found++] = students[i];
        }
        Student[] result = new Student[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public Student[] getAllSortedByName() {
        return GPAUtils.sortByName(students);
    }

    public boolean delete(int id) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                for (int j = i; j < count - 1; j++) students[j] = students[j + 1];
                students[--count] = null;
                return true;
            }
        }
        return false;
    }

    public int getCount() { return count; }
}

