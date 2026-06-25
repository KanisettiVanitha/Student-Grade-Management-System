import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//encapsulation
public class StudentManager {
    //to store list safe not to change by anyone
    private List<Student> studentList;

    //constructor
    //create empty list when ever it is called
    //to access private list<>
    public StudentManager() {
        studentList = new ArrayList<>();
    }

    //method to add a student
    public void addStudent(Scanner sc) {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter ID: ");
        String id = sc.nextLine();

        double[] marks = new double[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Enter mark for subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
        }
        sc.nextLine(); // clear buffer

        //call the student constuctor of Student class
        Student s = new Student(name, id, marks);
        studentList.add(s);
        System.out.println("Student added successfully.\n");
    }

    //method to display all students present in list
    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records available.\n");
            return;
        }

        for (Student s : studentList) {
            //call the method of Student class to display info
            s.displayInfo();
            System.out.println("--------------------------");
        }
    }

    //method to search student by id
    public void searchById(String id) {
        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                s.displayInfo();
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    //method to update student marks
    public void updateStudentMarks(Scanner sc) {
        System.out.print("Enter Student ID to update: ");
        String id = sc.nextLine();

        for (Student s : studentList) {
            if (s.getId().equals(id)) {
                double[] newMarks = new double[3];
                for (int i = 0; i < 3; i++) {
                    System.out.print("Enter new mark for subject " + (i + 1) + ": ");
                    newMarks[i] = sc.nextDouble();
                }
                sc.nextLine(); // clear buffer

                s.setMarks(newMarks);
                System.out.println("Marks updated successfully.\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }
}
