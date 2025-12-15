public class MainApp {
    public static void main(String[] args) {

        Student[] classList = new Student[3];
        classList[0] = new Student("Max", 169, 85);
        classList[1] = new Student("Tyler", 112, 65);
        classList[2] = new Student("Jake", 145, 72);


        Course javaCourse = new Course("COP2800 - Java Programming", classList);


        javaCourse.printCourseSummary();


        System.out.println("\nClass average before curve: " + javaCourse.calculateAverage());


        if (javaCourse.calculateAverage() < 75) {
            System.out.println("\nAverage below 75 — applying curve of +5 points...");
            javaCourse.curveGrades(5);
        }


        javaCourse.printCourseSummary();
        System.out.println("\nClass average after curve: " + javaCourse.calculateAverage());
    }
}