package university;

import university.entities.*;
import university.enums.*;
import university.services.*;
import university.util.GPAUtils;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final TeacherService teacherService = new TeacherService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {
        seedData();
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Ваш вибір: ");
            switch (choice) {
                case 1 -> studentsMenu();
                case 2 -> teachersMenu();
                case 3 -> coursesMenu();
                case 4 -> enrollmentsMenu();
                case 5 -> reportsMenu();
                case 0 -> { System.out.println("До побачення!"); running = false; }
                default -> System.out.println("Невідомий пункт меню.");
            }
        }
    }

    // ─── ГОЛОВНЕ МЕНЮ ────────────────────────────────────────────────────────
    private static void printMainMenu() {
        System.out.println("\n╔══════════════════════════════╗");
        System.out.println("║   УНІВЕРСИТЕТ - ГОЛОВНЕ МЕНЮ ║");
        System.out.println("╠══════════════════════════════╣");
        System.out.println("║  1. Студенти                 ║");
        System.out.println("║  2. Викладачі                ║");
        System.out.println("║  3. Курси                    ║");
        System.out.println("║  4. Зарахування              ║");
        System.out.println("║  5. Звіти / Пошук            ║");
        System.out.println("║  0. Вихід                    ║");
        System.out.println("╚══════════════════════════════╝");
    }

    // ─── СТУДЕНТИ ────────────────────────────────────────────────────────────
    private static void studentsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── СТУДЕНТИ ──────────────────────");
            System.out.println("1. Додати студента");
            System.out.println("2. Показати всіх");
            System.out.println("3. Оновити студента");
            System.out.println("4. Видалити студента");
            System.out.println("5. Змінити статус");
            System.out.println("6. Фільтр за статусом");
            System.out.println("7. Фільтр за роком навчання");
            System.out.println("8. Список за алфавітом (bubble sort)");
            System.out.println("0. Назад");
            int choice = readInt("Вибір: ");
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> listStudents(studentService.getAll());
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> changeStudentStatus();
                case 6 -> filterStudentsByStatus();
                case 7 -> filterStudentsByYear();
                case 8 -> listStudents(studentService.getAllSortedByName());
                case 0 -> back = true;
                default -> System.out.println("Невідомий пункт.");
            }
        }
    }

    private static void addStudent() {
        try {
            String name = readString("ПІБ: ");
            String email = readString("Email: ");
            int year = readInt("Рік навчання (1-6): ");
            studentService.add(new Student(name, email, year));
            System.out.println("✓ Студента додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        listStudents(studentService.getAll());
        int id = readInt("ID студента для оновлення: ");
        Student s = studentService.findById(id);
        if (s == null) { System.out.println("Студента не знайдено."); return; }
        try {
            System.out.println("Поточні дані: " + s);
            String name = readString("Новий ПІБ (Enter — пропустити): ");
            if (!name.isEmpty()) s.setFullName(name);
            String email = readString("Новий email (Enter — пропустити): ");
            if (!email.isEmpty()) s.setEmail(email);
            String yearStr = readString("Новий рік навчання (Enter — пропустити): ");
            if (!yearStr.isEmpty()) s.setYear(Integer.parseInt(yearStr));
            System.out.println("✓ Оновлено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        listStudents(studentService.getAll());
        int id = readInt("ID студента для видалення: ");
        System.out.println(studentService.delete(id) ? "✓ Видалено." : "Студента не знайдено.");
    }

    private static void changeStudentStatus() {
        listStudents(studentService.getAll());
        int id = readInt("ID студента: ");
        Student s = studentService.findById(id);
        if (s == null) { System.out.println("Студента не знайдено."); return; }
        System.out.println("Статуси: 1-ACTIVE  2-ON_LEAVE  3-EXPELLED  4-GRADUATED");
        int choice = readInt("Вибір: ");
        try {
            StudentStatus[] statuses = StudentStatus.values();
            if (choice < 1 || choice > statuses.length) throw new IllegalArgumentException("Невірний вибір статусу.");
            s.setStatus(statuses[choice - 1]);
            System.out.println("✓ Статус змінено на " + s.getStatus().getDisplayName());
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void filterStudentsByStatus() {
        System.out.println("Статуси: 1-ACTIVE  2-ON_LEAVE  3-EXPELLED  4-GRADUATED");
        int choice = readInt("Вибір: ");
        StudentStatus[] statuses = StudentStatus.values();
        if (choice < 1 || choice > statuses.length) { System.out.println("Невірний вибір."); return; }
        listStudents(studentService.filterByStatus(statuses[choice - 1]));
    }

    private static void filterStudentsByYear() {
        int year = readInt("Рік навчання: ");
        listStudents(studentService.filterByYear(year));
    }

    private static void listStudents(Student[] students) {
        if (students.length == 0) { System.out.println("Немає студентів."); return; }
        System.out.println("── Список студентів ──────────────────────────────────");
        for (Student s : students) System.out.println(s);
    }

    // ─── ВИКЛАДАЧІ ───────────────────────────────────────────────────────────
    private static void teachersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── ВИКЛАДАЧІ ─────────────────────");
            System.out.println("1. Додати викладача");
            System.out.println("2. Показати всіх");
            System.out.println("3. Оновити викладача");
            System.out.println("4. Видалити викладача");
            System.out.println("0. Назад");
            int choice = readInt("Вибір: ");
            switch (choice) {
                case 1 -> addTeacher();
                case 2 -> listTeachers(teacherService.getAll());
                case 3 -> updateTeacher();
                case 4 -> deleteTeacher();
                case 0 -> back = true;
                default -> System.out.println("Невідомий пункт.");
            }
        }
    }

    private static void addTeacher() {
        try {
            String name = readString("ПІБ: ");
            String email = readString("Email: ");
            System.out.println("Посада: 1-ASSISTANT  2-LECTURER  3-PROFESSOR");
            int pos = readInt("Вибір: ");
            TeacherPosition[] positions = TeacherPosition.values();
            if (pos < 1 || pos > positions.length) throw new IllegalArgumentException("Невірний вибір посади.");
            teacherService.add(new Teacher(name, email, positions[pos - 1]));
            System.out.println("✓ Викладача додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void updateTeacher() {
        listTeachers(teacherService.getAll());
        int id = readInt("ID викладача для оновлення: ");
        Teacher t = teacherService.findById(id);
        if (t == null) { System.out.println("Викладача не знайдено."); return; }
        try {
            String name = readString("Новий ПІБ (Enter — пропустити): ");
            if (!name.isEmpty()) t.setFullName(name);
            String email = readString("Новий email (Enter — пропустити): ");
            if (!email.isEmpty()) t.setEmail(email);
            System.out.println("Посада: 1-ASSISTANT  2-LECTURER  3-PROFESSOR  (Enter — пропустити)");
            String posStr = readString("Вибір: ");
            if (!posStr.isEmpty()) {
                int pos = Integer.parseInt(posStr);
                TeacherPosition[] positions = TeacherPosition.values();
                if (pos < 1 || pos > positions.length) throw new IllegalArgumentException("Невірний вибір посади.");
                t.setPosition(positions[pos - 1]);
            }
            System.out.println("✓ Оновлено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void deleteTeacher() {
        listTeachers(teacherService.getAll());
        int id = readInt("ID викладача для видалення: ");
        System.out.println(teacherService.delete(id) ? "✓ Видалено." : "Викладача не знайдено.");
    }

    private static void listTeachers(Teacher[] teachers) {
        if (teachers.length == 0) { System.out.println("Немає викладачів."); return; }
        System.out.println("── Список викладачів ─────────────────────────────────");
        for (Teacher t : teachers) System.out.println(t);
    }

    // ─── КУРСИ ───────────────────────────────────────────────────────────────
    private static void coursesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── КУРСИ ─────────────────────────");
            System.out.println("1. Додати курс");
            System.out.println("2. Показати всі");
            System.out.println("3. Оновити курс");
            System.out.println("4. Видалити курс");
            System.out.println("5. Фільтр за викладачем");
            System.out.println("6. Фільтр за мін. кредитами");
            System.out.println("0. Назад");
            int choice = readInt("Вибір: ");
            switch (choice) {
                case 1 -> addCourse();
                case 2 -> listCourses(courseService.getAll());
                case 3 -> updateCourse();
                case 4 -> deleteCourse();
                case 5 -> filterCoursesByTeacher();
                case 6 -> filterCoursesByCredits();
                case 0 -> back = true;
                default -> System.out.println("Невідомий пункт.");
            }
        }
    }

    private static void addCourse() {
        try {
            String name = readString("Назва курсу: ");
            int credits = readInt("Кількість кредитів: ");
            listTeachers(teacherService.getAll());
            int teacherId = readInt("ID викладача (0 — без викладача): ");
            Teacher teacher = teacherId == 0 ? null : teacherService.findById(teacherId);
            courseService.add(new Course(name, credits, teacher));
            System.out.println("✓ Курс додано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void updateCourse() {
        listCourses(courseService.getAll());
        int id = readInt("ID курсу для оновлення: ");
        Course c = courseService.findById(id);
        if (c == null) { System.out.println("Курс не знайдено."); return; }
        try {
            String name = readString("Нова назва (Enter — пропустити): ");
            if (!name.isEmpty()) c.setName(name);
            String credStr = readString("Нова к-сть кредитів (Enter — пропустити): ");
            if (!credStr.isEmpty()) c.setCredits(Integer.parseInt(credStr));
            System.out.println("✓ Оновлено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void deleteCourse() {
        listCourses(courseService.getAll());
        int id = readInt("ID курсу для видалення: ");
        System.out.println(courseService.delete(id) ? "✓ Видалено." : "Курс не знайдено.");
    }

    private static void filterCoursesByTeacher() {
        listTeachers(teacherService.getAll());
        int id = readInt("ID викладача: ");
        listCourses(courseService.filterByTeacher(id));
    }

    private static void filterCoursesByCredits() {
        int min = readInt("Мінімальна кількість кредитів: ");
        listCourses(courseService.filterByMinCredits(min));
    }

    private static void listCourses(Course[] courses) {
        if (courses.length == 0) { System.out.println("Немає курсів."); return; }
        System.out.println("── Список курсів ─────────────────────────────────────");
        for (Course c : courses) System.out.println(c);
    }

    // ─── ЗАРАХУВАННЯ ─────────────────────────────────────────────────────────
    private static void enrollmentsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── ЗАРАХУВАННЯ ───────────────────");
            System.out.println("1. Зарахувати студента на курс");
            System.out.println("2. Показати всі зарахування");
            System.out.println("3. Зарахування студента + GPA");
            System.out.println("4. Виставити оцінку");
            System.out.println("5. Позначити оплату");
            System.out.println("6. Транскрипт студента");
            System.out.println("0. Назад");
            int choice = readInt("Вибір: ");
            switch (choice) {
                case 1 -> addEnrollment();
                case 2 -> listEnrollments(enrollmentService.getAll());
                case 3 -> showStudentEnrollments();
                case 4 -> setGrade();
                case 5 -> markPaid();
                case 6 -> printTranscript();
                case 0 -> back = true;
                default -> System.out.println("Невідомий пункт.");
            }
        }
    }

    private static void addEnrollment() {
        try {
            listStudents(studentService.getAll());
            int studentId = readInt("ID студента: ");
            Student student = studentService.findById(studentId);
            if (student == null) throw new IllegalArgumentException("Студента не знайдено.");

            listCourses(courseService.getAll());
            int courseId = readInt("ID курсу: ");
            Course course = courseService.findById(courseId);
            if (course == null) throw new IllegalArgumentException("Курс не знайдено.");

            String semester = readString("Семестр (наприклад 2024-1): ");
            enrollmentService.add(new Enrollment(student, course, semester));
            System.out.println("✓ Зараховано.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void showStudentEnrollments() {
        listStudents(studentService.getAll());
        int id = readInt("ID студента: ");
        Student s = studentService.findById(id);
        if (s == null) { System.out.println("Студента не знайдено."); return; }
        Enrollment[] list = enrollmentService.getByStudent(id);
        listEnrollments(list);
        System.out.printf("GPA студента: %.2f%n", enrollmentService.getStudentGPA(s));
    }

    private static void setGrade() {
        listEnrollments(enrollmentService.getAll());
        int id = readInt("ID зарахування: ");
        System.out.println("Оцінки: 1-A  2-B  3-C  4-D  5-F  6-NA");
        int choice = readInt("Вибір: ");
        try {
            Grade[] grades = Grade.values();
            if (choice < 1 || choice > grades.length) throw new IllegalArgumentException("Невірний вибір оцінки.");
            enrollmentService.setGrade(id, grades[choice - 1]);
            System.out.println("✓ Оцінку встановлено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void markPaid() {
        listEnrollments(enrollmentService.getAll());
        int id = readInt("ID зарахування: ");
        try {
            enrollmentService.markPaid(id);
            System.out.println("✓ Оплату позначено.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    private static void printTranscript() {
        listStudents(studentService.getAll());
        int id = readInt("ID студента: ");
        Student s = studentService.findById(id);
        if (s == null) { System.out.println("Студента не знайдено."); return; }
        enrollmentService.printTranscript(s);
    }

    private static void listEnrollments(Enrollment[] list) {
        if (list.length == 0) { System.out.println("Немає зарахувань."); return; }
        System.out.println("── Список зарахувань ─────────────────────────────────");
        for (Enrollment e : list) System.out.println(e);
    }

    // ─── ЗВІТИ / ПОШУК ───────────────────────────────────────────────────────
    private static void reportsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n── ЗВІТИ / ПОШУК ─────────────────");
            System.out.println("1. Пошук студента за ПІБ або email");
            System.out.println("2. Студенти з неоплаченими курсами");
            System.out.println("3. Середній GPA по курсу");
            System.out.println("4. Топ-N студентів за GPA");
            System.out.println("0. Назад");
            int choice = readInt("Вибір: ");
            switch (choice) {
                case 1 -> searchStudents();
                case 2 -> showUnpaid();
                case 3 -> showCourseGPA();
                case 4 -> showTopStudents();
                case 0 -> back = true;
                default -> System.out.println("Невідомий пункт.");
            }
        }
    }

    private static void searchStudents() {
        String query = readString("Введіть частину ПІБ або email: ");
        listStudents(studentService.searchByNameOrEmail(query));
    }

    private static void showUnpaid() {
        Enrollment[] unpaid = enrollmentService.getUnpaid();
        if (unpaid.length == 0) { System.out.println("Всі курси оплачено."); return; }
        System.out.println("── Неоплачені зарахування ────────────────────────────");
        for (Enrollment e : unpaid) System.out.println(e);
    }

    private static void showCourseGPA() {
        listCourses(courseService.getAll());
        int id = readInt("ID курсу: ");
        Course c = courseService.findById(id);
        if (c == null) { System.out.println("Курс не знайдено."); return; }
        System.out.printf("Середній GPA по курсу \"%s\": %.2f%n", c.getName(), enrollmentService.getCourseGPA(id));
    }

    private static void showTopStudents() {
        int n = readInt("Кількість топ-студентів N: ");
        Student[] top = GPAUtils.topStudentsByGPA(studentService.getAll(), enrollmentService.getAllRaw(), n);
        if (top.length == 0) { System.out.println("Немає студентів."); return; }
        System.out.println("── Топ-" + n + " студентів за GPA ──────────────────────────");
        for (int i = 0; i < top.length; i++) {
            double gpa = enrollmentService.getStudentGPA(top[i]);
            System.out.printf("%d. %s — GPA: %.2f%n", i + 1, top[i].getFullName(), gpa);
        }
    }

    // ─── ДОПОМІЖНІ МЕТОДИ ────────────────────────────────────────────────────
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть ціле число.");
            }
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    // ─── ТЕСТОВІ ДАНІ ─────────────────────────────────────────────────────────
    private static void seedData() {
        Teacher t1 = new Teacher("Іваненко Олег Петрович", "ivanenko@uni.ua", TeacherPosition.PROFESSOR);
        Teacher t2 = new Teacher("Коваль Марина Сергіївна", "koval@uni.ua", TeacherPosition.LECTURER);
        teacherService.add(t1);
        teacherService.add(t2);

        Course c1 = new Course("Програмування на Java", 4, t1);
        Course c2 = new Course("Бази даних", 3, t2);
        Course c3 = new Course("Алгоритми та структури даних", 5, t1);
        courseService.add(c1);
        courseService.add(c2);
        courseService.add(c3);

        Student s1 = new Student("Бондаренко Анна Іванівна", "anna@student.ua", 2);
        Student s2 = new Student("Мельник Дмитро Олексійович", "dmytro@student.ua", 3);
        Student s3 = new Student("Шевченко Олена Василівна", "olena@student.ua", 1);
        studentService.add(s1);
        studentService.add(s2);
        studentService.add(s3);

        Enrollment e1 = new Enrollment(s1, c1, "2024-1");
        Enrollment e2 = new Enrollment(s1, c2, "2024-1");
        Enrollment e3 = new Enrollment(s2, c1, "2024-1");
        Enrollment e4 = new Enrollment(s2, c3, "2024-1");
        Enrollment e5 = new Enrollment(s3, c2, "2024-1");
        enrollmentService.add(e1);
        enrollmentService.add(e2);
        enrollmentService.add(e3);
        enrollmentService.add(e4);
        enrollmentService.add(e5);

        e1.setGrade(Grade.A); e1.markAsPaid();
        e2.setGrade(Grade.B); e2.markAsPaid();
        e3.setGrade(Grade.B);
        e4.setGrade(Grade.C); e4.markAsPaid();
        // e5 — без оцінки і без оплати
    }
}

