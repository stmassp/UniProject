package university.entities;

public class Course {
    private static int idCounter = 1;

    private int id;
    private String name;
    private int credits;
    private Teacher teacher;

    public Course(String name, int credits, Teacher teacher) {
        setName(name);
        setCredits(credits);
        this.teacher = teacher;
        this.id = idCounter++;
    }

    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Назва курсу не може бути порожньою.");
        }
        this.name = name;
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits < 1) {
            throw new IllegalArgumentException("Кількість кредитів має бути не менше 1.");
        }
        this.credits = credits;
    }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        return this.id == ((Course) o).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        String teacherName = teacher != null ? teacher.getFullName() : "не призначено";
        return String.format("[%d] %s | Кредити: %d | Викладач: %s",
                id, name, credits, teacherName);
    }
}

