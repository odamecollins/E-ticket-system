import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ViewTicket {

    private Connection conn;

    public ViewTicket(Connection conn) {
        this.conn = conn;
    }
    public void displayTicket(String ticketId) {
        String sql = "SELECT t.ticket_id, e.event_name, e.event_date, e.location, t.seat_number, t.price " +
                "FROM tickets t " +
                "JOIN events e ON t.event_id = e.event_id " +
                "WHERE t.ticket_id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, ticketId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                System.out.println("==== Ticket Details ====");
                System.out.println("Ticket ID: " + rs.getString("ticket_id"));
                System.out.println("Event: " + rs.getString("event_name"));
                System.out.println("Date: " + rs.getString("event_date"));
                System.out.println("Location: " + rs.getString("location"));
                System.out.println("Seat: " + rs.getString("seat_number"));
                System.out.println("Price: $" + rs.getDouble("price"));
            } else {
                System.out.println("No ticket found with ID: " + ticketId);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
