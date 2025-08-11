import org.w3c.dom.events.DocumentEvent;

import java.util.Scanner;

public class Main {
    public static void main(String[] args)
    throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Register\n2. Login");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        int userId = -1;

        if (choice == 1) {
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            boolean registered = UserService.register(name, email, password);
            System.out.println(registered ? "Registered successfully!" : "Registration failed.");
        } else if (choice == 2) {
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            userId = UserService.login(email, password);
            if (userId != -1) {
                System.out.println("Login successful.");

                while (true) {
                    System.out.println("\n--- MENU ---");
                    System.out.println("1. View Events");
                    System.out.println("2. Book Ticket");
                    System.out.println("3. View My Tickets");
                    System.out.println("4. Exit");
                    System.out.print("Choose: ");
                    int opt = scanner.nextInt();

                    if (opt == 1) {
                        EventService.listEvents();
                    } else if (opt == 2) {
                        EventService.listEvents();
                        System.out.print("Enter Event ID: ");
                        int eventId = scanner.nextInt();
                        EventService.bookTicket(userId, eventId);
                    } else if (opt == 3) {
                        EventService.viewMyTickets(userId);
                    } else if (opt == 4) {
                        break;
                    }
                }

            } else {
                System.out.println("Login failed.");
            }
        }
    }
}