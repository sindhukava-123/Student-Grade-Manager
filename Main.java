
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int rollNumber;
    int[] marks = new int[5];

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }

    double calculatePercentage() {
        return calculateTotal() / 5.0;
    }

    String calculateGrade() {
        double percentage = calculatePercentage();

        if (percentage >= 90)
            return "A";
        else if (percentage >= 75)
            return "B";
        else if (percentage >= 60)
            return "C";
        else if (percentage >= 40)
            return "D";
        else
            return "F";
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    static int readInteger(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int roll = readInteger("Enter roll number: ");

        for (Student s : students) {
            if (s.rollNumber == roll) {
                System.out.println("Duplicate roll number!");
                return;
            }
        }

        int[] marks = new int[5];

        for (int i = 0; i < 5; i++) {
            while (true) {
                marks[i] = readInteger(
                    "Enter subject " + (i + 1) + " marks: ");

                if (marks[i] >= 0 && marks[i] <= 100)
                    break;

                System.out.println(
                    "Marks must be between 0 and 100!");
            }
        }

        students.add(new Student(name, roll, marks));
        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        System.out.println("\nROLL\tNAME\tTOTAL\tPERCENTAGE\tGRADE");

        for (Student s : students) {
            System.out.println(
                s.rollNumber + "\t" +
                s.name + "\t" +
                s.calculateTotal() + "\t" +
                s.calculatePercentage() + "%\t\t" +
                s.calculateGrade()
            );
        }
    }

    static void findTopper() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        Student topper = students.get(0);

        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) {
                topper = s;
            }
        }

        System.out.println("Class Topper: " + topper.name);
        System.out.println("Total Marks: " + topper.calculateTotal());
        System.out.println("Percentage: " + topper.calculatePercentage());
    }

    static void searchStudent() {
        int roll = readInteger("Enter roll number to search: ");

        for (Student s : students) {
            if (s.rollNumber == roll) {
                System.out.println("Name: " + s.name);
                System.out.println("Roll Number: " + s.rollNumber);
                System.out.println("Total: " + s.calculateTotal());
                System.out.println("Percentage: " + s.calculatePercentage());
                System.out.println("Grade: " + s.calculateGrade());
                return;
            }
        }

        System.out.println("Student not found!");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT GRADE MANAGER =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Find Class Topper");
            System.out.println("4. Search Student");
            System.out.println("5. Exit");

            int choice = readInteger("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    findTopper();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
