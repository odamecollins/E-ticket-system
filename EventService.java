import java.sql.*;
import java.util.UUID;

public class EventService {

    public static void listEvents() {
        String sql = "SELECT * FROM events";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Available Events:");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " +
                        rs.getString("name") + " - " +
                        rs.getString("event_date") + " (" +
                        rs.getInt("available_tickets") + " tickets left)");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean bookTicket(int userId, int eventId) {
        String check = "SELECT available_tickets FROM events WHERE id = ?";
        String update = "UPDATE events SET available_tickets = available_tickets - 1 WHERE id = ?";
        String insert = "INSERT INTO tickets (user_id, event_id, ticket_code) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement checkStmt = conn.prepareStatement(check)) {
                checkStmt.setInt(1, eventId);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    int available = rs.getInt("available_tickets");
                    if (available <= 0) {
                        System.out.println("No more tickets available.");
                        return false;
                    }
                }
            }

            String ticketCode = UUID.randomUUID().toString();

            try (PreparedStatement updateStmt = conn.prepareStatement(update);
                 PreparedStatement insertStmt = conn.prepareStatement(insert)) {

                updateStmt.setInt(1, eventId);
                updateStmt.executeUpdate();

                insertStmt.setInt(1, userId);
                insertStmt.setInt(2, eventId);
                insertStmt.setString(3, ticketCode);
                insertStmt.executeUpdate();

                conn.commit();
                System.out.println("Ticket booked successfully.");
                System.out.println("Your ticket code is: " + ticketCode);
                return true;

            } catch (Exception ex) {
                conn.rollback();
                throw ex;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static void viewMyTickets(int userId) {
        String sql = "SELECT t.ticket_code, e.name, e.event_date " +
                "FROM tickets t JOIN events e ON t.event_id = e.id " +
                "WHERE t.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Your Tickets:");
            while (rs.next()) {
                System.out.println("Ticket Code: " + rs.getString("ticket_code"));
                System.out.println("Event: " + rs.getString("name"));
                System.out.println("Date: " + rs.getString("event_date"));
                System.out.println("---------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}