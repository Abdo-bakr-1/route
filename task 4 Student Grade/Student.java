import java.util.Scanner;

public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] names = new String[5];
        double[][] grades = new double[5][3];

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            names[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                while (true) {
                    System.out.print("Enter grade for subject " + (j + 1) + ": ");
                    double g = sc.nextDouble();

                    if (g >= 0 && g <= 100) {
                        grades[i][j] = g;
                        break;
                    } else {
                        System.out.println("Invalid grade.");
                    }
                }
            }
            sc.nextLine();
            System.out.println();
        }

        int choice;
        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Show All Students names.");
            System.out.println("2. Show all Students grades in each subject.");
            System.out.println("3. Search Student by name.");
            System.out.println("4. Count Passed Students");
            System.out.println("5. Show average for each subject.");
            System.out.println("6. Show highest grade in each subject.");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\nStudents:");
                    for (int i = 0; i < 5; i++) {
                        System.out.println((i + 1) + ". " + names[i]);
                    }
                    break;

                case 2:
                    System.out.println("\nStudents Grades:");
                    for (int i = 0; i < 5; i++) {
                        System.out.println(names[i] + ":");
                        for (int j = 0; j < 3; j++) {
                            double g = grades[i][j];
                            System.out.println("  Subject " + (j + 1) + ": " + g + " (" + getLetterGrade(g) + ")");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter student name to search: ");
                    String searchName = sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < 5; i++) {
                        if (names[i].equalsIgnoreCase(searchName)) {
                            found = true;
                            System.out.println("Student found: " + names[i]);
                            for (int j = 0; j < 3; j++) {
                                double g = grades[i][j];
                                System.out.println("  Subject " + (j + 1) + ": " + g + " (" + getLetterGrade(g) + ")");
                            }
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    int passed = 0;
                    for (int i = 0; i < 5; i++) {
                        boolean isPassed = true;
                        for (int j = 0; j < 3; j++) {
                            if (grades[i][j] < 50) {
                                isPassed = false;
                                break;
                            }
                        }
                        if (isPassed) {
                            passed++;
                        }
                    }
                    System.out.println("Passed students count: " + passed);
                    break;

                case 5:
                    System.out.println("\nAverage for each subject:");
                    for (int j = 0; j < 3; j++) {
                        double sum = 0;
                        for (int i = 0; i < 5; i++) {
                            sum += grades[i][j];
                        }
                        double avg = sum / 5;
                        System.out.println("Subject " + (j + 1) + " average: " + avg + " (" + getLetterGrade(avg) + ")");
                    }
                    break;

                case 6:
                    System.out.println("\nHighest grade in each subject:");
                    for (int j = 0; j < 3; j++) {
                        double max = grades[0][j];
                        for (int i = 1; i < 5; i++) {
                            if (grades[i][j] > max) {
                                max = grades[i][j];
                            }
                        }
                        System.out.println("Subject " + (j + 1) + " highest grade: " + max + " (" + getLetterGrade(max) + ")");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        sc.close();
    }

    static char getLetterGrade(double grade) {
        if (grade >= 85) {
            return 'A';
        } else if (grade >= 75) {
            return 'B';
        } else if (grade >= 65) {
            return 'C';
        } else if (grade >= 50) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
