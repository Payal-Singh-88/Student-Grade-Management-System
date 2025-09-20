// import java.util.Scanner;

// class Student {
//     String name;
//     int[] marks;
//     double average;
//     char grade;

//     Student(String name, int numSubjects) {
//         this.name = name;
//         marks = new int[numSubjects];
//     }

//     void calculateGrade() {
//         int total = 0;
//         for (int mark : marks)
//             total += mark;
//         average = total / (double) marks.length;

//         if (average >= 90)
//             grade = 'A';
//         else if (average >= 75)
//             grade = 'B';
//         else if (average >= 50)
//             grade = 'C';
//         else
//             grade = 'F';
//     }

//     void displayReport() {
//         System.out.println("\n=== Student Report ===");
//         System.out.println("Name    : " + name);
//         System.out.printf("Average : %.2f\n", average);
//         System.out.println("Grade   : " + grade);
//         System.out.println("==================");
//     }
// }

// public class GradeSystem {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         System.out.println("Welcome to Student Grade Management System");

//         System.out.print("Enter number of students: ");
//         int numStudents = sc.nextInt();
//         sc.nextLine();

//         Student[] students = new Student[numStudents];
//         double highestAvg = 0;
//         String topStudent = "";

//         for (int i = 0; i < numStudents; i++) {
//             System.out.print("\nEnter name of Student " + (i + 1) + ": ");
//             String name = sc.nextLine();

//             System.out.print("Enter number of subjects: ");
//             int numSubjects = sc.nextInt();
//             sc.nextLine();

//             Student s = new Student(name, numSubjects);

//             for (int j = 0; j < numSubjects; j++) {
//                 while (true) {
//                     System.out.print("Enter marks for Subject " + (j + 1) + ": ");
//                     int mark = sc.nextInt();
//                     if (mark >= 0 && mark <= 100) {
//                         s.marks[j] = mark;
//                         break;
//                     } else {
//                         System.out.println("Invalid marks! Enter 0-100.");
//                     }
//                 }
//             }

//             s.calculateGrade();
//             s.displayReport();
//             students[i] = s;

//             if (s.average > highestAvg) {
//                 highestAvg = s.average;
//                 topStudent = s.name;
//             }
//             sc.nextLine();
//         }

//         System.out.println("\n*** Top Scorer: " + topStudent + " with Average " + highestAvg + " ***");
//         sc.close();
//     }
// }

import java.util.Scanner;

class Student {
    String name;
    int[] marks = new int[3];
    double average;
    char grade;

    // Calculate average and grade
    void calculateGrade() {
        int total = 0;
        for (int mark : marks)
            total += mark;
        average = total / 3.0;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 50)
            grade = 'C';
        else
            grade = 'F';
    }

    // Display student report
    void displayReport() {
        System.out.println("\n----- Student Report -----");
        System.out.println("Name: " + name);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
    }
}

public class GradeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        System.out.println("=== Student Grade Management System ===");
        System.out.print("Enter Student Name: ");
        s.name = sc.nextLine();

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + ": ");
            s.marks[i] = sc.nextInt();
        }

        s.calculateGrade();
        s.displayReport();
        sc.close();
    }
}
