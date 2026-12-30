import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Show summary report");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter marks: ");
                    double marks = sc.nextDouble();
                    students.add(new Student(name, marks));
                    System.out.println("Student added!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s.getName() + " - " + s.getMarks());
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students yet.");
                    } else {
                        double total = 0;
                        Student highest = students.get(0);
                        Student lowest = students.get(0);

                        for (Student s : students) {
                            total += s.getMarks();
                            if (s.getMarks() > highest.getMarks()) {
                                highest = s;
                            }
                            if (s.getMarks() < lowest.getMarks()) {
                                lowest = s;
                            }
                        }

                        System.out.println("\n--- Summary Report ---");
                        System.out.println("Total students: " + students.size());
                        System.out.println("Average marks: " + (total / students.size()));
                        System.out.println("Highest: " + highest.getName() + " (" + highest.getMarks() + ")");
                        System.out.println("Lowest: " + lowest.getName() + " (" + lowest.getMarks() + ")");
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}