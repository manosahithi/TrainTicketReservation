import java.util.Scanner;
public class TrainTicketReservation {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        String trainName = "Express Train";
        int availableSeats = 50;

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println(" TRAIN TICKET RESERVATION SYSTEM");
            System.out.println("================================");
            System.out.println("1. View Train Details");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Check Available Seats");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nTrain Name: " + trainName);
                    System.out.println("Available Seats: " + availableSeats);
                    break;

                case 2:
                    System.out.print("Enter number of tickets to book: ");
                    int bookSeats = sc.nextInt();

                    if (bookSeats <= availableSeats) {
                        availableSeats -= bookSeats;
                        System.out.println(bookSeats + " ticket(s) booked successfully.");
                    } else {
                        System.out.println("Not enough seats available.");
                    }
                    break;

                case 3:
                    System.out.print("Enter number of tickets to cancel: ");
                    int cancelSeats = sc.nextInt();

                    availableSeats += cancelSeats;
                    System.out.println(cancelSeats + " ticket(s) cancelled successfully.");
                    break;

                case 4:
                    System.out.println("Available Seats: " + availableSeats);
                    break;

                case 5:
                    System.out.println("Thank you for using the system.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}