import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < numberOfStudents; i++) {

            System.out.print("\nEnter student name: ");
            String name = scanner.nextLine();

            Student student = new Student(name);

            System.out.print("Enter number of grades: ");
            int numberOfGrades = scanner.nextInt();

            for (int j = 0; j < numberOfGrades; j++) {

    int grade;

    do {
        System.out.print("Enter grade " + (j + 1) + " (0-100): ");
        grade = scanner.nextInt();

        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
        }

    } while (grade < 0 || grade > 100);

    student.grades.add(grade);
}

            scanner.nextLine();
            students.add(student);
        }

        System.out.println("\n===== STUDENT SUMMARY =====");

        for (Student student : students) {

            int total = 0;
            int highest = student.grades.get(0);
            int lowest = student.grades.get(0);

            for (int grade : student.grades) {
                total += grade;

                if (grade > highest) {
                    highest = grade;
                }

                if (grade < lowest) {
                    lowest = grade;
                }
            }

            double average = (double) total / student.grades.size();

            System.out.println("\nStudent Name: " + student.name);
            System.out.println("Grades: " + student.grades);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);
        }

        scanner.close();
    }
}