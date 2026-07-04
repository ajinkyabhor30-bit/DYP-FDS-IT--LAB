// Practical 1: Student Database Management System
// Operations: Bubble Sort, Insertion Sort, Quick Sort, SGPA Search, Binary Search

import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    double sgpa;

    public Student(int rollNo, String name, double sgpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.sgpa = sgpa;
    }

    public void display() {
        System.out.printf("%-10d %-20s %.2f%n", rollNo, name, sgpa);
    }
}

public class Practical1_StudentDatabase {

    // Bubble Sort by Roll Number
    public static void bubbleSortByRollNo(Student[] students, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students[j].rollNo > students[j + 1].rollNo) {
                    Student temp = students[j];
                    students[j] = students[j + 1];
                    students[j + 1] = temp;
                }
            }
        }
    }

    // Insertion Sort by Name (Alphabetically)
    public static void insertionSortByName(Student[] students, int n) {
        for (int i = 1; i < n; i++) {
            Student key = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].name.compareToIgnoreCase(key.name) > 0) {
                students[j + 1] = students[j];
                j--;
            }
            students[j + 1] = key;
        }
    }

    // Quick Sort by SGPA (Descending)
    public static void quickSortBySGPA(Student[] students, int low, int high) {
        if (low < high) {
            int pi = partition(students, low, high);
            quickSortBySGPA(students, low, pi - 1);
            quickSortBySGPA(students, pi + 1, high);
        }
    }

    private static int partition(Student[] students, int low, int high) {
        double pivot = students[high].sgpa;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (students[j].sgpa > pivot) {
                i++;
                Student temp = students[i];
                students[i] = students[j];
                students[j] = temp;
            }
        }

        Student temp = students[i + 1];
        students[i + 1] = students[high];
        students[high] = temp;

        return i + 1;
    }

    // Search by SGPA
    public static void searchBySGPA(Student[] students, int n, double sgpa) {
        boolean found = false;
        System.out.println("\nStudents with SGPA " + sgpa + ":");
        System.out.println("Roll No    Name                 SGPA");
        System.out.println("------------------------------------------");

        for (int i = 0; i < n; i++) {
            if (Math.abs(students[i].sgpa - sgpa) < 0.01) {
                students[i].display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found with SGPA " + sgpa);
        }
    }

    // Binary Search by Name (Array must be sorted)
    public static void binarySearchByName(Student[] students, int n, String searchName) {
        int left = 0, right = n - 1;
        boolean found = false;

        System.out.println("\nSearch Results for '" + searchName + "':");
        System.out.println("Roll No    Name                 SGPA");
        System.out.println("------------------------------------------");

        // Find first occurrence
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int cmp = students[mid].name.compareToIgnoreCase(searchName);

            if (cmp == 0) {
                // Found match, display all occurrences
                int start = mid;
                while (start >= 0 && students[start].name.equalsIgnoreCase(searchName)) {
                    start--;
                }
                start++;

                while (start < n && students[start].name.equalsIgnoreCase(searchName)) {
                    students[start].display();
                    found = true;
                    start++;
                }
                break;
            } else if (cmp > 0) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        if (!found) {
            System.out.println("Student '" + searchName + "' not found.");
        }
    }

    // Display Students
    public static void displayStudents(Student[] students, int n, String message) {
        System.out.println("\n" + message);
        System.out.println("Roll No    Name                 SGPA");
        System.out.println("------------------------------------------");
        for (int i = 0; i < n; i++) {
            students[i].display();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample data (15 records)
        Student[] students = {
            new Student(101, "Amit Sharma", 8.5),
            new Student(115, "Priya Patel", 9.2),
            new Student(103, "Rahul Kumar", 7.8),
            new Student(110, "Sneha Desai", 9.5),
            new Student(105, "Vikram Singh", 8.9),
            new Student(112, "Anita Verma", 9.2),
            new Student(108, "Karan Mehta", 7.5),
            new Student(102, "Neha Gupta", 8.7),
            new Student(120, "Rohan Joshi", 9.0),
            new Student(107, "Pooja Reddy", 8.3),
            new Student(118, "Arjun Nair", 9.5),
            new Student(104, "Divya Iyer", 8.1),
            new Student(113, "Sanjay Pillai", 7.9),
            new Student(109, "Kavya Menon", 8.8),
            new Student(116, "Aditya Shah", 9.2)
        };

        int n = students.length;

        while (true) {
            System.out.println("\n===== STUDENT DATABASE MANAGEMENT =====");
            System.out.println("1. Sort by Roll Number (Bubble Sort)");
            System.out.println("2. Sort Alphabetically by Name (Insertion Sort)");
            System.out.println("3. Display Top 10 Students by SGPA (Quick Sort)");
            System.out.println("4. Search by SGPA");
            System.out.println("5. Search by Name (Binary Search)");
            System.out.println("6. Display All Students");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bubbleSortByRollNo(students, n);
                    displayStudents(students, n, "Students Sorted by Roll Number:");
                    break;

                case 2:
                    insertionSortByName(students, n);
                    displayStudents(students, n, "Students Sorted Alphabetically:");
                    break;

                case 3:
                    quickSortBySGPA(students, 0, n - 1);
                    int topCount = Math.min(10, n);
                    System.out.println("\nTop " + topCount + " Students by SGPA:");
                    System.out.println("Roll No    Name                 SGPA");
                    System.out.println("------------------------------------------");
                    for (int i = 0; i < topCount; i++) {
                        students[i].display();
                    }
                    break;

                case 4:
                    System.out.print("Enter SGPA to search: ");
                    double searchSGPA = sc.nextDouble();
                    searchBySGPA(students, n, searchSGPA);
                    break;

                case 5:
                    insertionSortByName(students, n); // Sort before binary search
                    sc.nextLine(); // Consume newline
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    binarySearchByName(students, n, searchName);
                    break;

                case 6:
                    displayStudents(students, n, "All Students:");
                    break;

                case 7:
                    System.out.println("Exiting program. Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
