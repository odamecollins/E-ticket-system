import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.UUID;

public class SeedTicketData {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        int[] userIds = {1, 2}; // assuming users with ID 1 and 2 exist
        int[] eventIds = {1, 2, 3}; // assuming event IDs 1, 2, 3 exist

        try {
            String sql = "INSERT INTO tickets (user_id, event_id, ticket_code) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int userId : userIds) {
                for (int eventId : eventIds) {
                    String ticketCode = "TCK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
                    stmt.setInt(1, userId);
                    stmt.setInt(2, eventId);
                    stmt.setString(3, ticketCode);
                    stmt.executeUpdate();
                }
            }

            System.out.println("Sample tickets inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
