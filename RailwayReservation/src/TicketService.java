import java.util.*;

public class TicketService {
    TicketRepository repo = new TicketRepository();

    void bookTicket(String name, int age, String gender, String pref, boolean hasChild) {
        if (age < 5) {
            repo.children.add(new Passenger(name, age, gender, "No Ticket"));
            System.out.println("Child stored. No ticket allocated");
            return;
        }

        if (repo.confirmed.size() < TicketRepository.CONFIRMED_LIMIT) {
            String berth;

            if (age >= 60) {
                berth = "Lower Berth";
            }

            else if (gender.equalsIgnoreCase("F") && hasChild) {
                berth = "Lower Berth";
            }

            else {
                berth = pref;
            }

            Passenger p = new Passenger(name, age, gender, berth);
            repo.confirmed.add(p);
            System.out.println("Confirmed ticket booked. ID - " + p.id);
            return;
        }

        if (repo.rac.size() < TicketRepository.RAC_LIMIT) {
            Passenger p = new Passenger(name, age, gender, "RAC - Side lower");
            repo.rac.add(p);
            System.out.println("RAC ticket booked. ID- " + p.id);
            return;
        }

        if (repo.waiting.size() < TicketRepository.WAITING_LIMIT) {
            Passenger p = new Passenger(name, age, gender, "Waiting List");
            repo.waiting.add(p);
            System.out.println("Added to waiting list. ID- " + p.id);
            return;
        }

        System.out.println("No tickets available");
    }

    void cancelTicket(int id) {

        Passenger removed = null;

        for (Passenger p : repo.confirmed) {
            if (p.id == id) {
                removed = p;
                break;
            }
        }
        if (removed == null) {
            System.out.println("Invalid Passenger ID");
            return;
        }

        repo.confirmed.remove(removed);
        System.out.println("Ticket cancelled for ID: " + id);

        if (!repo.rac.isEmpty()) {
            Passenger racPassenger = repo.rac.poll();
            racPassenger.berth = "Confirmed";
            repo.confirmed.add(racPassenger);
        }

        if (!repo.waiting.isEmpty()) {
            Passenger waitingPassenger = repo.waiting.poll();
            waitingPassenger.berth = "RAC - Side Lower";
            repo.rac.add(waitingPassenger);
        }
    }

    void printBookedTickets() {

        System.out.println("\n--- Confirmed Tickets ---");

        for (Passenger p : repo.confirmed) {
            print(p);
        }

        System.out.println("\n--- RAC Tickets ---");

        for (Passenger p : repo.rac) {
            print(p);
        }

        System.out.println("\n--- Waiting List ---");

        for (Passenger p : repo.waiting) {
            print(p);
        }

        int confirmedCount = repo.confirmed.size();
        int racCount = repo.rac.size();
        int waitingCount = repo.waiting.size();

        int total = confirmedCount + racCount + waitingCount;

        System.out.println("\nTotal Booked Tickets: " + total);
    }

    void printAvailableTickets() {

        int c = TicketRepository.CONFIRMED_LIMIT - repo.confirmed.size();
        int r = TicketRepository.RAC_LIMIT - repo.rac.size();
        int w = TicketRepository.WAITING_LIMIT - repo.waiting.size();

        System.out.println("AVAILABLE TICKETS");
        System.out.println("Available Confirmed: " + c);
        System.out.println("Available RAC: " + r);
        System.out.println("Available Waiting: " + w);
        System.out.println("Total Available Tickets: " + (c + r + w));
    }

    private void print(Passenger p) {
        System.out.println(
                "ID: " + p.id +
                        ", Name: " + p.name +
                        ", Age: " + p.age +
                        ", Gender: " + p.gender +
                        ", Berth: " + p.berth);

    }
}
