import java.util.Scanner;

public class Cinema {

    public static void fillSeats(char[][] seats) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                seats[i][j] = 'O';
            }
        }
    }

    public static boolean isValidSeat(char[][] seats, int row, int col) {
        return row >= 1 && row <= seats.length && col >= 1 && col <= seats[0].length;
    }

    public static int countBooked(char[][] seats) {
        int booked = 0;
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == 'X') {
                    booked++;
                }
            }
        }
        return booked;
    }

    public static void checkAlmostFull(char[][] seats) {
        int total = seats.length * seats[0].length;
        int booked = countBooked(seats);
        double percent = (booked * 100.0) / total;
        if (percent > 80) {
            System.out.println("Almost Full");
        }
    }

    public static void displaySeats(char[][] seats) {
        System.out.print("  ");
        for (int j = 1; j <= seats[0].length; j++) {
            System.out.print(j + " ");
        }
        System.out.println();

        for (int i = 0; i < seats.length; i++) {
            System.out.print((i + 1) + " ");
            for (int j = 0; j < seats[i].length; j++) {
                System.out.print(seats[i][j] + " ");
            }
            System.out.println();
        }
        checkAlmostFull(seats);
    }

    public static void bookSeat(char[][] seats, int seatNumber) {
        int row = seatNumber / 10;
        int col = seatNumber % 10;

        if (!isValidSeat(seats, row, col)) {
            System.out.println("Invalid Seat");
            return;
        }

        if (seats[row - 1][col - 1] == 'X') {
            System.out.println("Seat is already booked");
        } else {
            seats[row - 1][col - 1] = 'X';
            System.out.println("Seat " + seatNumber + " booked successfully");
            checkAlmostFull(seats);
        }
    }

    public static void cancelBooking(char[][] seats, int seatNumber) {
        int row = seatNumber / 10;
        int col = seatNumber % 10;

        if (!isValidSeat(seats, row, col)) {
            System.out.println("Invalid Seat");
            return;
        }

        if (seats[row - 1][col - 1] == 'O') {
            System.out.println("Seat is already available");
        } else {
            seats[row - 1][col - 1] = 'O';
            System.out.println("Booking for seat " + seatNumber + " cancelled");
        }
    }

    public static void showMovies(String[] movieNames) {
        System.out.println("Movies:");
        for (int i = 0; i < movieNames.length; i++) {
            System.out.println((i + 1) + ". " + movieNames[i]);
        }
    }

    public static void showSeatStats(char[][] seats) {
        int total = seats.length * seats[0].length;
        int booked = countBooked(seats);
        int available = total - booked;

        System.out.println("Available seats: " + available);
        System.out.println("Booked seats: " + booked);
        checkAlmostFull(seats);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char[][] seats = new char[5][6];
        String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};

        System.out.println("1. Default Cinema (5x6)");
        System.out.println("2. Custom Cinema");
        System.out.print("Choose setup: ");
        int setup = input.nextInt();

        if (setup == 2) {
            System.out.print("Enter number of rows: ");
            int rows = input.nextInt();
            System.out.print("Enter number of columns: ");
            int cols = input.nextInt();
            seats = new char[rows][cols];

            System.out.print("Enter number of movies: ");
            int movieCount = input.nextInt();
            input.nextLine();

            movieNames = new String[movieCount];
            for (int i = 0; i < movieCount; i++) {
                System.out.print("Enter movie " + (i + 1) + " name: ");
                movieNames[i] = input.nextLine();
            }
        }

        fillSeats(seats);

        int choice;
        do {
            System.out.println("\nMain Menu");
            System.out.println("1. Display Seats");
            System.out.println("2. Book Seat");
            System.out.println("3. Cancel Booking");
            System.out.println("4. Show all movies");
            System.out.println("5. Show number of available and booked seats");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    displaySeats(seats);
                    break;
                case 2:
                    System.out.print("Enter seat number (ex: 12): ");
                    int seatToBook = input.nextInt();
                    bookSeat(seats, seatToBook);
                    break;
                case 3:
                    System.out.print("Enter seat number to cancel (ex: 12): ");
                    int seatToCancel = input.nextInt();
                    cancelBooking(seats, seatToCancel);
                    break;
                case 4:
                    showMovies(movieNames);
                    break;
                case 5:
                    showSeatStats(seats);
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

        input.close();
    }
}
