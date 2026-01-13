import java.util.Scanner;

public class RailwayApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TicketService service = new TicketService();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("     RAILWAY RESERVATION SYSTEM  ");
            System.out.println("=================================");
            System.out.println("1. Book Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Print Booked Tickets");
            System.out.println("4. Print Available Tickets");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.println("\n--- Passenger Details ---");

                    System.out.print("Enter Passenger Name              : ");
                    String name = sc.next();

                    System.out.print("Enter Passenger Age               : ");
                    int age = sc.nextInt();

                    System.out.print("Enter Passenger Gender (M/F)       : ");
                    String gender = sc.next().toUpperCase();

                    boolean hasChild = false;
                    if (gender.equalsIgnoreCase("F")) {
                        System.out.print("Travelling with child under 5? (Y/N): ");
                        hasChild = sc.next().toUpperCase().equalsIgnoreCase("Y");
                    }

                    System.out.print("Enter Berth Preference (LB/MB/UB)  : ");
                    String pref = sc.next().toUpperCase();

                    service.bookTicket(name, age, gender, pref, hasChild);
                }

                case 2 -> {
                    System.out.print("\nEnter Passenger ID to Cancel: ");
                    int id = sc.nextInt();
                    service.cancelTicket(id);
                }

                case 3 -> service.printBookedTickets();

                case 4 -> service.printAvailableTickets();

                case 5 -> {
                    System.out.println("\nThank you for using Railway Reservation System.");
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
