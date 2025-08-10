package TASK1;
import java.util.*;

public class StudentGradeTracker {
    static class Student {
        String name;
        ArrayList<Integer> grades;

        Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        double getAverage() {
            int sum = 0;
            for (int grade : grades) {
                sum += grade;
            }
            return grades.isEmpty() ? 0 : (double) sum / grades.size();
        }

        int getHighest() {
            return grades.isEmpty() ? 0 : Collections.max(grades);
        }

        int getLowest() {
            return grades.isEmpty() ? 0 : Collections.min(grades);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int studentCount = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < studentCount; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            Student student = new Student(name);

            System.out.print("Enter number of grades for " + name + ": ");
            int gradeCount = Integer.parseInt(scanner.nextLine());

            for (int j = 0; j < gradeCount; j++) {
                System.out.print("Enter grade " + (j + 1) + ": ");
                int grade = Integer.parseInt(scanner.nextLine());
                student.grades.add(grade);
            }

            students.add(student);
        }

        System.out.println("\n--- Grade Summary Report ---");
        for (Student student : students) {
            System.out.println("Name: " + student.name);
            System.out.println("Grades: " + student.grades);
            System.out.printf("Average: %.2f\n", student.getAverage());
            System.out.println("Highest: " + student.getHighest());
            System.out.println("Lowest: " + student.getLowest());
            System.out.println();
        }
    }
}