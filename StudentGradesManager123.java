import java.util.*;

class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }

    public String getLetterGrade() {
        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }
}

public class StudentGradesManager123{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grades Manager ===");
        System.out.print("Enter number of students: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter grade for " + name + ": ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            students.add(new Student(name, grade));
        }

        // Calculate statistics
        double sum = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (Student s : students) {
            sum += s.getGrade();
            if (s.getGrade() > highest) highest = s.getGrade();
            if (s.getGrade() < lowest) lowest = s.getGrade();
        }

        double average = sum / students.size();

        // Display summary report
        System.out.println("\n=== Summary Report ===");
        for (Student s : students) {
            System.out.println("Student: " + s.getName() + 
                               " | Grade: " + s.getGrade() + 
                               " | Letter: " + s.getLetterGrade());
        }
        System.out.println("-----------------------------");
        System.out.printf("Average Grade: %.2f%n", average);
        System.out.println("Highest Grade: " + highest);
        System.out.println("Lowest Grade: " + lowest);

        scanner.close();
    }
}
