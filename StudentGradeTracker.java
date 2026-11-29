import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

class Student {
    String name;
    int total;
    double percentage;
    String grade;
    String result;
    int[] marks;
    int highest;
    int lowest;

    Student(String name, int total, int[] marks) {
        this.marks = marks;
        highest = marks[0];
lowest = marks[0];

for (int i = 1; i < 5; i++) {
    if (marks[i] > highest) {
        highest = marks[i];
    }

    if (marks[i] < lowest) {
        lowest = marks[i];
    }
}
        this.name = name;
        this.total = total;
        this.percentage = total / 5.0;
        if (percentage >=33)
            result = "PASS";
        else
            result = "FAIL";

        if (percentage >= 90)
            grade = "A+";
        else if (percentage >= 80)
            grade = "A";
        else if (percentage >= 70)
            grade = "B";
        else if (percentage >= 60)
            grade = "C";
        else
            grade = "D";
    }

    void display() {
        System.out.println("\nName: " + name);
        for (int i = 0; i < 5; i++) {
    System.out.println("Subject " + (i + 1) + " Marks: " + marks[i]);
}
        System.out.println("Total: " + total + "/500");
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + percentage);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);
        try {
    FileWriter fw = new FileWriter(name + "_Marksheet.txt");

    fw.write("Student Name: " + name + "\n");
    fw.write("Total Marks: " + total + "/500\n");
    fw.write("Percentage: " + percentage + "%\n");
    fw.write("Grade: " + grade + "\n");
    fw.write("Result: " + result + "\n");

    fw.close();

    System.out.println("Marksheet Saved Successfully!");

} catch (IOException e) {
    System.out.println("File Saving Error!");
}
    }
}

public class StudentGradeTracker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("How many students? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter Student Name: ");
            String name = sc.nextLine();

            int total = 0;
            int[] subjectMarks = new int[5];

            for (int j = 1; j <= 5; j++) {
                System.out.print("Enter Subject " + j + " Marks: ");
                int marks = sc.nextInt();
                while (marks < 0 || marks > 100) {
    System.out.println("Invalid Marks! Enter marks between 0 and 100:");
    marks = sc.nextInt();
}
                total += marks;
                subjectMarks[j - 1] = marks;
            }
            sc.nextLine();

            students.add(new Student(name, total, subjectMarks));
        }
    

        System.out.println("\n===== ALL STUDENT RECORDS =====");
        System.out.println("===== STUDENT SUMMARY REPORT =====");
        System.out.println("Total Students: " + students.size());
        System.out.println("==================================");
        for (Student s : students) {
    System.out.println("----------------------");
    System.out.println("Student Name: " + s.name);
    System.out.println("Total Marks: " + s.total);
    System.out.println("Average: " + s.percentage);
    System.out.println("Highest Marks: " + s.highest);
    System.out.println("Lowest Marks: " + s.lowest);
    System.out.println("Grade: " + s.grade);
    System.out.println("Result: " + s.result);
}
        for (Student s : students) {
            s.display();
        }
        System.out.print("Enter name to search: ");
String search = sc.nextLine();

boolean found = false;

for (Student s : students) {
    if (s.name.equalsIgnoreCase(search)) {
        s.display();
        found = true;
    }
}

if (!found) {
    System.out.println("Student Not Found!");
}

        sc.close();
    }
}
