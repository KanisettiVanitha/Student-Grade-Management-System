public class Student {
    //encapsulation
    private String name;
    private String id;
    private double[] marks;
    private double average;
    private char grade;

    //constructor to create student info everytime it is calleds
    public Student(String name, String id, double[] marks) {
        this.name = name;
        this.id = id;
        this.marks = marks;
        calculateAverage();
        assignGrade();
    }

    private void calculateAverage() {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        this.average = sum / marks.length;
    }

    private void assignGrade() {
        if (average >= 90) grade = 'A';
        else if (average >= 80) grade = 'B';
        else if (average >= 70) grade = 'C';
        else if (average >= 60) grade = 'D';
        else grade = 'F';
    }

    //setter method
    public void setMarks(double[] newMarks) {
        this.marks = newMarks;
        calculateAverage();
        assignGrade();
    }

    public void displayInfo() {
        System.out.println("Name   : " + name);
        System.out.println("ID     : " + id);
        System.out.println("Average: " + average);
        System.out.println("Grade  : " + grade);
    }

    //getter method
    public String getId() {
        return id;
    }
}
