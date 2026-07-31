package university.services;

import university.entities.Course;

public class CourseService {
    private Course[] courses = new Course[100];
    private int count = 0;

    public void add(Course course) {
        if (count >= courses.length) throw new IllegalStateException("Масив курсів переповнений.");
        courses[count++] = course;
    }

    public Course[] getAll() {
        Course[] result = new Course[count];
        for (int i = 0; i < count; i++) result[i] = courses[i];
        return result;
    }

    public Course findById(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) return courses[i];
        }
        return null;
    }

    public Course[] filterByTeacher(int teacherId) {
        Course[] temp = new Course[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getTeacher() != null && courses[i].getTeacher().getId() == teacherId) {
                temp[found++] = courses[i];
            }
        }
        Course[] result = new Course[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public Course[] filterByMinCredits(int minCredits) {
        Course[] temp = new Course[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (courses[i].getCredits() >= minCredits) temp[found++] = courses[i];
        }
        Course[] result = new Course[found];
        for (int i = 0; i < found; i++) result[i] = temp[i];
        return result;
    }

    public boolean delete(int id) {
        for (int i = 0; i < count; i++) {
            if (courses[i].getId() == id) {
                for (int j = i; j < count - 1; j++) courses[j] = courses[j + 1];
                courses[--count] = null;
                return true;
            }
        }
        return false;
    }

    public int getCount() { return count; }
}

