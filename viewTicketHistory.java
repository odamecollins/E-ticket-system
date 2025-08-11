import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public void viewTicketHistory(int userId) {
    try (Connection conn = DBConnection.getConnection()) {
        String sql = "SELECT t.ticket_code, e.name AS event_name, e.event_date, t.booked_at " +
                "FROM tickets t " +
                "JOIN events e ON t.event_id = e.id " +
                "WHERE t.user_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, userId);
        ResultSet rs = pstmt.executeQuery();

        System.out.println("\n--- Your Ticket History ---");
        boolean hasTickets = false;
        while (rs.next()) {
            hasTickets = true;
            System.out.println("Ticket Code: " + rs.getString("ticket_code"));
            System.out.println("Event: " + rs.getString("event_name"));
            System.out.println("Date: " + rs.getDate("event_date"));
            System.out.println("Booked At: " + rs.getTimestamp("booked_at"));
            System.out.println("---------------------------");
        }

        if (!hasTickets) {
            System.out.println("You haven't booked any tickets yet.");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void main() {
}
