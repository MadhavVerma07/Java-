import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:security_tracker.db";

    static {
        try {
            // Explicitly load SQLite JDBC driver to ensure compatibility across environments
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC Driver not found. Ensure sqlite-jdbc JAR is in your classpath.");
            e.printStackTrace();
        }
    }

    public DatabaseManager() {
        initializeDatabase();
    }

    public Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    private void initializeDatabase() {
        String createCategories = "CREATE TABLE IF NOT EXISTS categories (" +
                "category_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "category_name TEXT NOT NULL UNIQUE);";

        String createIncidents = "CREATE TABLE IF NOT EXISTS incidents (" +
                "incident_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "category_id INTEGER, " +
                "severity TEXT NOT NULL, " +
                "affected_asset TEXT NOT NULL, " +
                "status TEXT NOT NULL, " +
                "FOREIGN KEY (category_id) REFERENCES categories(category_id));";

        String seedCategories = "INSERT OR IGNORE INTO categories (category_name) VALUES " +
                "('Phishing'), ('Malware'), ('DDoS'), ('SQL Injection'), ('Unauthorized Access');";

        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            stmt.execute(createCategories);
            stmt.execute(createIncidents);
            stmt.execute(seedCategories);
            seedSampleIncidents(conn);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void seedSampleIncidents(Connection conn) throws SQLException {
        String countSql = "SELECT COUNT(*) FROM incidents";
        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(countSql)) {
            if (rs.next() && rs.getInt(1) == 0) {
                String insertSample = "INSERT INTO incidents (title, category_id, severity, affected_asset, status) VALUES " +
                        "('Spear Phishing Email Campaign', (SELECT category_id FROM categories WHERE category_name = 'Phishing'), 'High', 'HR-Mail-Gateway', 'Investigating')," +
                        "('Ransomware Payload Blocked', (SELECT category_id FROM categories WHERE category_name = 'Malware'), 'Critical', 'Finance-Workstation-04', 'Resolved')," +
                        "('SYN Flood Traffic Spike', (SELECT category_id FROM categories WHERE category_name = 'DDoS'), 'Medium', 'Public-Web-Proxy', 'Open');";
                stmt.execute(insertSample);
            }
        }
    }

    // CREATE (Insert)
    public boolean insertIncident(Incident inc) {
        String sql = "INSERT INTO incidents (title, category_id, severity, affected_asset, status) " +
                     "VALUES (?, (SELECT category_id FROM categories WHERE category_name = ?), ?, ?, ?)";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, inc.getTitle());
            pstmt.setString(2, inc.getCategoryName());
            pstmt.setString(3, inc.getSeverity());
            pstmt.setString(4, inc.getAffectedAsset());
            pstmt.setString(5, inc.getStatus());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // READ & SEARCH
    public List<Incident> getIncidents(String keyword) {
        List<Incident> list = new ArrayList<>();
        String sql = "SELECT i.incident_id, i.title, c.category_name, i.severity, i.affected_asset, i.status " +
                     "FROM incidents i JOIN categories c ON i.category_id = c.category_id " +
                     "WHERE i.title LIKE ? OR i.affected_asset LIKE ? OR c.category_name LIKE ? " +
                     "ORDER BY i.incident_id ASC";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String query = "%" + keyword + "%";
            pstmt.setString(1, query);
            pstmt.setString(2, query);
            pstmt.setString(3, query);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                list.add(new Incident(
                    rs.getInt("incident_id"),
                    rs.getString("title"),
                    rs.getString("category_name"),
                    rs.getString("severity"),
                    rs.getString("affected_asset"),
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // UPDATE
    public boolean updateIncident(Incident inc) {
        String sql = "UPDATE incidents SET title = ?, " +
                     "category_id = (SELECT category_id FROM categories WHERE category_name = ?), " +
                     "severity = ?, affected_asset = ?, status = ? WHERE incident_id = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, inc.getTitle());
            pstmt.setString(2, inc.getCategoryName());
            pstmt.setString(3, inc.getSeverity());
            pstmt.setString(4, inc.getAffectedAsset());
            pstmt.setString(5, inc.getStatus());
            pstmt.setInt(6, inc.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // DELETE
    public boolean deleteIncident(int id) {
        String sql = "DELETE FROM incidents WHERE incident_id = ?";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
