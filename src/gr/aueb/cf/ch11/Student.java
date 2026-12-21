package gr.aueb.cf.ch11;

/**
 * POJO (Plain Old Java Object) που αναπαριστα ενα μαθητη.
 * java bean are data classes that represent a student.
 * Data class με τουλαχιστον ενα default construsctor, getters and setters
 * με συμβαση.
 */
public class Student {
    int id;
    String firstname;
    String lastname;

    public Student() {

    }

    public Student(int id) {
        this.id = id;
    }

    public Student(int id, String firstname, String lastname) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }
}
