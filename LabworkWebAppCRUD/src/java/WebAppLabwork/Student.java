package WebAppLabwork;

public class Student {
    private int id;
    private String name;
    private String email;
    private String gender;
    private String course;

    public Student() {}

    public Student(String name, String email, String gender, String course) {
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.course = course;
    }

    public Student(int id, String name, String email, String gender, String course) {
        this(name, email, gender, course);
        this.id = id;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
