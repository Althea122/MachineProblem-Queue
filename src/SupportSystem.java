import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class SupportSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Ticket> ticketQueue = new LinkedList<>();

        System.out.println("Welcome to the IT Support Ticketing System!");
        System.out.println("\n--- Enter Ticket Details ---");

        for (int i = 1; i <= 3; i++) {
            System.out.println("\nPlease enter details for ticket " + i + " of 3.");
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            System.out.print("Describe your issue: ");
            String issue = scanner.nextLine();

            Ticket newTicket = new Ticket(name, issue);
            ticketQueue.offer(newTicket);
        }

        System.out.println("-------------------------------------------");
        System.out.println("All tickets have been logged.");
        System.out.println("There are " + ticketQueue.size() + " tickets waiting in the queue.");
        System.out.println("-------------------------------------------");

        System.out.println("\n--- Processing Tickets ---");
        for (int i = 0; i < 2 && !ticketQueue.isEmpty(); i++) {
            Ticket currentTicket = ticketQueue.peek();
            System.out.println("Resolving: " + currentTicket);
            ticketQueue.poll();
        }

        System.out.println("-------------------------------------------");
        System.out.println("\nAll done for now.");
        System.out.println("Remaining tickets in queue: " + ticketQueue);

        scanner.close();
    }
}
