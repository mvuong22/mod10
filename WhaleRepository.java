import java.sql.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Repository to store and manage whales using SQLite
public class WhaleRepository {
    private final Database db;

    public WhaleRepository(Database db) {
        this.db = db;
        db.init(); // make sure table exists
    }

    // Helper to convert comma-separated string to List
    private List<String> stringToList(String str) {
        return Arrays.asList(str.split("\\|"));
    }

    private String listToString(List<String> list) {
        return String.join("|", list);
    }

    public boolean addWhale(Whale whale) {
        String sql = "INSERT INTO whales(id, scientific_name, common_names, length, weight, status, habitats) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = db.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, whale.getSpeciesId());
            pstmt.setString(2, whale.getScientificName());
            pstmt.setString(3, listToString(whale.getCommonNames()));
            pstmt.setDouble(4, whale.getAvgLengthMeters());
            pstmt.setDouble(5, whale.getAvgWeightTons());
            pstmt.setString(6, whale.getConservationStatus().name());
            pstmt.setString(7, listToString(whale.getHabitatRegions()));

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Failed to add whale: " + e.getMessage());
            return false;
        }
    }

    public boolean removeWhale(String id) {
        String sql = "DELETE FROM whales WHERE id = ?";
        try (Connection conn = db.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Failed to remove whale: " + e.getMessage());
            return false;
        }
    }

    public boolean updateWhale(String id, Whale whale) {
        String sql = "UPDATE whales SET scientific_name=?, common_names=?, length=?, weight=?, status=?, habitats=? WHERE id=?";
        try (Connection conn = db.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, whale.getScientificName());
            pstmt.setString(2, listToString(whale.getCommonNames()));
            pstmt.setDouble(3, whale.getAvgLengthMeters());
            pstmt.setDouble(4, whale.getAvgWeightTons());
            pstmt.setString(5, whale.getConservationStatus().name());
            pstmt.setString(6, listToString(whale.getHabitatRegions()));
            pstmt.setString(7, id);

            int rows = pstmt.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Failed to update whale: " + e.getMessage());
            return false;
        }
    }

    public List<Whale> getAllWhales() {
        List<Whale> whales = new ArrayList<>();
        String sql = "SELECT * FROM whales";
        try (Connection conn = db.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String id = rs.getString("id");
                String sciName = rs.getString("scientific_name");
                List<String> commonNames = stringToList(rs.getString("common_names"));
                double length = rs.getDouble("length");
                double weight = rs.getDouble("weight");
                ConservationStatus status = ConservationStatus.valueOf(rs.getString("status"));
                List<String> habitats = stringToList(rs.getString("habitats"));

                whales.add(new Whale(id, sciName, commonNames, length, weight, status, habitats));
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch whales: " + e.getMessage());
        }
        return whales;
    }

    public Whale getWhaleById(String id) {
        String sql = "SELECT * FROM whales WHERE id=?";
        try (Connection conn = db.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                String sciName = rs.getString("scientific_name");
                List<String> commonNames = stringToList(rs.getString("common_names"));
                double length = rs.getDouble("length");
                double weight = rs.getDouble("weight");
                ConservationStatus status = ConservationStatus.valueOf(rs.getString("status"));
                List<String> habitats = stringToList(rs.getString("habitats"));

                return new Whale(id, sciName, commonNames, length, weight, status, habitats);
            }
        } catch (SQLException e) {
            System.out.println("Failed to fetch whale: " + e.getMessage());
        }
        return null;
    }
}
