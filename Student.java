
public class Student {
    private int studentId;
    private String name;
    private String email;
    private String department;
    private int age;
    private String phone;

    public Student(int studentId, String name, String email,
                   String department, int age, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.age = age;
        this.phone = phone;
    }

    public Student(String name, String email, String department,
                   int age, String phone) {
        this(0, name, email, department, age, phone);
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }
}
