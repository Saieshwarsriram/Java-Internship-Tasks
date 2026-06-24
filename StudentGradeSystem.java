import java.util.Scanner;

class Student {
    String name;
    int m1, m2, m3;

    void displayReport() {
        double average = (m1 + m2 + m3) / 3.0;

        String grade;

        if (average >= 80)
            grade = "A";
        else if (average >= 60)
            grade = "B";
        else if (average >= 40)
            grade = "C";
        else
            grade = "Fail";

        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + name);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class StudentGradeSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter Subject 1 Marks: ");
        s.m1 = sc.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        s.m2 = sc.nextInt();

        System.out.print("Enter Subject 3 Marks: ");
        s.m3 = sc.nextInt();

        s.displayReport();

        sc.close();
    }
}