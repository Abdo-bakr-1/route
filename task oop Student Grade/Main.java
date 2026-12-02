import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("Enter number of students: ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Number must be positive, try again.");
            }
        } while (n <= 0);

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent #" + (i + 1));

            int id;
            while (true) {
                System.out.print("Enter ID: ");
                id = sc.nextInt();
                if (isIdUsed(students, i, id)) {
                    System.out.println("ID already exists, enter another ID.");
                } else {
                    break;
                }
            }
            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            double math = readGrade(sc, "Math");
            double science = readGrade(sc, "Science");

            students[i] = new Student(id, name, math, science);
        }

        runMenu(students, sc);
        sc.close();
    }

    public static void runMenu(Student[] students, Scanner sc) {
        int choice;
        do {
            showMenu();
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    searchById(students, sc);
                    break;
                case 3:
                    updateGrades(students, sc);
                    break;
                case 4:
                    showHighestAverage(students);
                    break;
                case 5:
                    showPassedStudents(students);
                    break;
                case 6:
                    showPassFailTotals(students);
                    break;
                case 7:
                    displaySortedByAverage(students);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);
    }

    public static void showMenu() {
        System.out.println("\n--- Student Grade Manager ---");
        System.out.println("1. Display all");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("7. Sort by average (high to low)");
        System.out.println("0. Exit");
    }

    public static void displayAll(Student[] students) {
        System.out.println("Total students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void searchById(Student[] students, Scanner sc) {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        Student s = findStudent(students, id);
        if (s != null) {
            s.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    public static void updateGrades(Student[] students, Scanner sc) {
        System.out.print("Enter ID to update: ");
        int id = sc.nextInt();

        Student s = findStudent(students, id);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }

        double math = readGrade(sc, "Math");
        double science = readGrade(sc, "Science");
        s.setMathGrade(math);
        s.setScienceGrade(science);

        System.out.println("Grades updated.");
    }

    public static void showHighestAverage(Student[] students) {
        double maxAvg = students[0].getAverage();
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > maxAvg) {
                maxAvg = students[i].getAverage();
            }
        }

        Student[] topStudents = new Student[students.length];
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() == maxAvg) {
                topStudents[count] = students[i];
                count++;
            }
        }

        System.out.println("Highest average student(s):");
        for (int i = 0; i < count; i++) {
            topStudents[i].displayInfo();
        }
    }

    public static void showPassedStudents(Student[] students) {
        boolean found = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students passed");
        }
    }

    public static void showPassFailTotals(Student[] students) {
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    public static void displaySortedByAverage(Student[] students) {
        Student[] copy = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            copy[i] = students[i];
        }

        for (int i = 0; i < copy.length - 1; i++) {
            for (int j = 0; j < copy.length - 1 - i; j++) {
                if (copy[j].getAverage() < copy[j + 1].getAverage()) {
                    Student temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < copy.length; i++) {
            copy[i].displayInfo();
        }
    }

    public static Student findStudent(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    public static boolean isIdUsed(Student[] students, int currentCount, int id) {
        for (int i = 0; i < currentCount; i++) {
            if (students[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    public static double readGrade(Scanner sc, String subject) {
        double grade;
        do {
            System.out.print("Enter " + subject + " grade (0-100): ");
            grade = sc.nextDouble();
            if (grade < 0 || grade > 100) {
                System.out.println("Grade must be from 0 to 100.");
            }
        } while (grade < 0 || grade > 100);
        return grade;
    }
}
