public class Course {
    private String courseName;
    private Student[] students;

    public Course(String courseName, Student[] students) {
        this.courseName = courseName;
        this.students = students;
    }

    public void printCourseSummary() {
        System.out.println("\nCourse: " + courseName);
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        for (Student s : students) {
            s.printInfo();
        }
    }

    public double calculateAverage() {
        double total = 0;
        for (Student s : students) {
            total += s.getGrade();
        }
        return total / students.length;
    }

    public void curveGrades(double amount) {
        for (Student s : students) {
            s.setGrade(s.getGrade() + amount);
        }
    }
}