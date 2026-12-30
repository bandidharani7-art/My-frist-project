import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class StudentAttendanceSystem {

    // Student details
    static class Student {
        String rollNo;
        String name;
        int present;
        int total;

        Student(String rollNo, String name) {
            this.rollNo = rollNo;
            this.name = name;
        }

        double percentage() {
            return total == 0 ? 0 : present * 100.0 / total;
        }
    }

    // Java Collection Framework
    static ArrayList<Student> students = new ArrayList<Student>();

    // Roll number -> Student details
    static HashMap<String, Student> studentMap = new HashMap<String, Student>();

    // Dates on which attendance is already marked
    static HashSet<String> markedDates = new HashSet<String>();

    static Scanner sc = new Scanner(System.in);

    // Add a new student
    static void addStudent() {
        System.out.println("\n--- ADD STUDENT ---");
        System.out.print("Enter Roll Number: ");
        String rollNo = sc.nextLine().trim().toUpperCase();
        if (rollNo.isEmpty()) {
            System.out.println("Roll Number cannot be empty.");
            return;
        }
        if (studentMap.containsKey(rollNo)) {
            System.out.println("This Roll Number already exists.");
            return;
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        Student student = new Student(rollNo, name);
        students.add(student);
        studentMap.put(rollNo, student);
        System.out.println("Student added successfully!");
    }

    // Display all students
    static void displayStudents() {
        System.out.println("\n--- STUDENT LIST ---");
        if (students.isEmpty()) {
            System.out.println("No students added.");
            return;
        }
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            System.out.println("Roll No: " + s.rollNo + " | Name: " + s.name);
        }
    }

    // Mark attendance for one date
    static void markAttendance() {
        if (students.isEmpty()) {
            System.out.println("\nNo students added. Please add a student first.");
            return;
        }
        System.out.print("\nEnter date (DD-MM-YYYY): ");
        String date = sc.nextLine().trim();
        if (!date.matches("[0-9]{2}-[0-9]{2}-[0-9]{4}")) {
            System.out.println("Invalid date format.");
            return;
        }
        if (markedDates.contains(date)) {
            System.out.println("Attendance already marked for this date.");
            return;
        }
        for (Student s : students) {
            String status;
            while (true) {
                System.out.print(s.rollNo + " " + s.name + " (P/A): ");
                status = sc.nextLine().trim().toUpperCase();
                if (status.equals("P") || status.equals("A")) {
                    break;
                }
                System.out.println("Please enter P or A.");
            }
            s.total++;
            if (status.equals("P")) {
                s.present++;
            }
        }
        markedDates.add(date);
        System.out.println("Attendance saved successfully!");
    }

    // Search attendance of one student
    static void searchStudent() {
        System.out.print("\nEnter Roll Number: ");
        String rollNo = sc.nextLine().trim().toUpperCase();
        Student s = studentMap.get(rollNo);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("Name       : " + s.name);
        System.out.println("Present    : " + s.present + " / " + s.total);
        System.out.printf("Percentage : %.2f%%%n", s.percentage());
    }

    // Display attendance report
    static void displayReport() {
        System.out.println("\n=========== ATTENDANCE REPORT ===========");
        if (students.isEmpty()) {
            System.out.println("No students added.");
            return;
        }
        for (Student s : students) {
            String remark;
            if (s.total == 0) {
                remark = "No classes yet";
            } else {
                remark = s.percentage() >= 75 ? "OK" : "SHORTAGE";
            }
            System.out.printf("%s | %s | %d/%d | %.2f%% | %s%n",
                    s.rollNo, s.name, s.present, s.total, s.percentage(), remark);
        }
        System.out.println("Total working days: " + markedDates.size());
    }

    // Main method
    public static void main(String[] args) {
        int choice;
        System.out.println("========================================");
        System.out.println("      STUDENT ATTENDANCE SYSTEM");
        System.out.println("    USING JAVA COLLECTION FRAMEWORK");
        System.out.println("========================================");
        do {
            System.out.println("\n------------- MENU ----------------");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. Search Student Attendance");
            System.out.println("5. Display Attendance Report");
            System.out.println("6. Exit");
            System.out.println("-----------------------------------");
            System.out.print("Enter your choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = 0;
            }
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    markAttendance();
                    break;
                case 4:
                    searchStudent();
                    break;
                case 5:
                    displayReport();
                    break;
                case 6:
                    System.out.println("\nThank you for using the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);
        sc.close();
    }
}