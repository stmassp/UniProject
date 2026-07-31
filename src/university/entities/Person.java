package university.entities;

public abstract class Person {
    private static int idCounter = 1;

    private int id;
    private String fullName;
    private String email;

    public Person(String fullName, String email) {
        validateFullName(fullName);
        validateEmail(email);
        this.id = idCounter++;
        this.fullName = fullName;
        this.email = email;
    }

    private void validateFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("ПІБ не може бути порожнім.");
        }
    }

    private void validateEmail(String email) {
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new IllegalArgumentException("Неправильний формат email: " + email);
        }
    }

    public int getId() { return id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) {
        validateFullName(fullName);
        this.fullName = fullName;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        return this.id == ((Person) o).id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}


