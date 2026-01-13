public class Student {
    private String name;
    private int age;
    private int grade;

    public Student(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public int getGrade() { return grade; }

    public String getStatus() {
        return grade >= 60 ? "O‘TDI ✅" : "YIQILDI ❌";
    }

    @Override
    public String toString() {
        return "Ism: " + name + ", Yosh: " + age + ", Baho: " + grade + ", Holat: " + getStatus();
    }
}
