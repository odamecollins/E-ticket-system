import java.sql.Connection;
import java.sql.PreparedStatement;

public class SeedEventData {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();

        String[] eventNames = {"Football Match", "Music Concert", "Tech Conference", "Movie Premiere"};
        String[] descriptions = {
                "Local league final match",
                "Live concert with top artists",
                "Technology and innovation expo",
                "Exclusive movie premiere night"
        };
        String[] dates = {"2025-08-15", "2025-08-22", "2025-09-01", "2025-09-10"};
        int[] availableTickets = {100, 150, 80, 120};

        try {
            String sql = "INSERT INTO events (name, description, event_date, available_tickets) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);

            for (int i = 0; i < eventNames.length; i++) {
                stmt.setString(1, eventNames[i]);
                stmt.setString(2, descriptions[i]);
                stmt.setString(3, dates[i]);
                stmt.setInt(4, availableTickets[i]);
                stmt.executeUpdate();
            }

            System.out.println("Sample events inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
