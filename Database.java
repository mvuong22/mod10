import java.sql.*;

public class Database {
    private final String dbUrl;  // never hardcoded

    // User chooses file path, GUI passes it into this constructor
    public Database(String dbFilePath) {
        this.dbUrl = "jdbc:sqlite:" + dbFilePath;
    }

    // Connection using the dynamic file path
    public Connection connect() throws SQLException {
        return DriverManager.getConnection(dbUrl);
    }

    // Create table if not exists
    public void init() {
        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {

            String createTable = """
                CREATE TABLE IF NOT EXISTS whales (
                    id TEXT PRIMARY KEY,
                    scientific_name TEXT NOT NULL,
                    common_names TEXT NOT NULL,
                    length REAL NOT NULL,
                    weight REAL NOT NULL,
                    status TEXT NOT NULL,
                    habitats TEXT NOT NULL
                );
            """;

            stmt.execute(createTable);
            System.out.println("Database initialized!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

