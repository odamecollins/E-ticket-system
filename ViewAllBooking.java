import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public void viewAllBookings() {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT t.ticket_code, u.name AS user_name, e.name AS event_name, t.booked_at " +
                "FROM tickets t " +
                "JOIN users u ON t.user_id = u.id " +
                "JOIN events e ON t.event_id = e.id";
        Statement stmt = ((java.sql.Connection) conn).createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        System.out.println("\n--- All Bookings ---");
        while (rs.next()) {
            System.out.println("Ticket: " + rs.getString("ticket_code"));
            System.out.println("User: " + rs.getString("user_name"));
            System.out.println("Event: " + rs.getString("event_name"));
            System.out.println("Booked At: " + rs.getTimestamp("booked_at"));
            System.out.println("---------------------------");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void main() {
}
