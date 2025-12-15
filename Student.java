public class Student {
    private String name;
    private int id;
    private double grade;

    public Student(String name, int id, double grade) {
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getStatus() {
        if (grade >= 70) {
            return "Passing";
        } else {
            return "Failing";
        }
    }

    public void printInfo() {
        System.out.println("Student: " + name + " (ID: " + id + ") - Grade: " + grade + " - Status: " + getStatus());
    }
}