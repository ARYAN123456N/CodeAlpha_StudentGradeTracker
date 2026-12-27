import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private final String name;
    private final String rollNumber;
    private final double[] marks;

    public Student(String name, String rollNumber, double[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }

    public double getAverage() {
        double total = 0;
        for (double mark : marks) total += mark;
        return total / marks.length;
    }

    public double getHighest() {
        double highest = marks[0];
        for (double mark : marks) if (mark > highest) highest = mark;
        return highest;
    }

    public double getLowest() {
        double lowest = marks[0];
        for (double mark : marks) if (mark < lowest) lowest = mark;
        return lowest;
    }

    public String getGrade() {
        double average = getAverage();
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    public void display() {
        System.out.printf("%-15s %-12s %-10.2f %-10.2f %-10.2f %-8s%n",
                name, rollNumber, getAverage(), getHighest(), getLowest(), getGrade());
    }
}

public class StudentGradeTracker {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Student> students = new ArrayList<>();

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Input cannot be empty. Try again.");
        }
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Enter a whole number between " + min + " and " + max + ".");
        }
    }

    private static double readMark(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= 0 && value <= 100) return value;
            } catch (NumberFormatException ignored) { }
            System.out.println("Marks must be a number from 0 to 100.");
        }
    }

    private static void addStudent() {
        String name = readText("Enter student name: ");
        String roll = readText("Enter roll number: ");
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(roll)) {
                System.out.println("A student with this roll number already exists.");
                return;
            }
        }

        int count = readInt("How many subjects? ", 1, 20);
        double[] marks = new double[count];
        for (int i = 0; i < count; i++) {
            marks[i] = readMark("Enter marks for subject " + (i + 1) + " (0-100): ");
        }
        students.add(new Student(name, roll, marks));
        System.out.println("Student record added successfully.");
    }

    private static void showReport() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        System.out.println("\n---------------- STUDENT REPORT ----------------");
        System.out.printf("%-15s %-12s %-10s %-10s %-10s %-8s%n",
                "Name", "Roll No.", "Average", "Highest", "Lowest", "Grade");
        System.out.println("---------------------------------------------------------------------");
        for (Student student : students) student.display();
    }

    private static void searchStudent() {
        String roll = readText("Enter roll number to search: ");
        for (Student student : students) {
            if (student.getRollNumber().equalsIgnoreCase(roll)) {
                System.out.println("\nStudent found:");
                System.out.printf("%-15s %-12s %-10s %-10s %-10s %-8s%n",
                        "Name", "Roll No.", "Average", "Highest", "Lowest", "Grade");
                student.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========== STUDENT GRADE TRACKER ==========");
            System.out.println("1. Add student and marks");
            System.out.println("2. Display all student reports");
            System.out.println("3. Search student by roll number");
            System.out.println("4. Exit");
            int choice = readInt("Choose an option: ", 1, 4);

            switch (choice) {
                case 1: addStudent(); break;
                case 2: showReport(); break;
                case 3: searchStudent(); break;
                case 4:
                    System.out.println("Thank you for using Student Grade Tracker.");
                    sc.close();
                    return;
            }
        }
    }
}
