/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ciitinda;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Allen
 */

public class ListingStore {
    
    public static void addListing(Listing l) {
        String sql = "INSERT INTO listings (title, description, price, category, quantity, "
                   + "available, building, spot, photo, owner_username) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            setCommonFields(ps, l);
            ps.setString(10, l.getOwnerUsername());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Listing> getAll() {
        ArrayList<Listing> result = new ArrayList<>();
        String sql = "SELECT * FROM listings ORDER BY id DESC";   // newest first
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(readListing(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static ArrayList<Listing> getByOwner(String username) {
        ArrayList<Listing> result = new ArrayList<>();
        String sql = "SELECT * FROM listings WHERE owner_username = ? ORDER BY id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(readListing(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static void updateListing(Listing l) {
        String sql = "UPDATE listings SET title = ?, description = ?, price = ?, category = ?, "
                   + "quantity = ?, available = ?, building = ?, spot = ?, photo = ? "
                   + "WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            setCommonFields(ps, l);
            ps.setInt(10, l.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteListing(int id) {
        String sql = "DELETE FROM listings WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Listing> search(String keyword, String category, boolean onlyAvailable) {
        ArrayList<Listing> result = new ArrayList<>();
        String sql = "SELECT * FROM listings "
                   + "WHERE (title LIKE ? OR description LIKE ? OR owner_username LIKE ?) "
                   + "AND (? = 'All Categories' OR category = ?) "
                   + "AND (available = TRUE OR ? = FALSE) "
                   + "ORDER BY id DESC";
        String like = "%" + keyword.trim() + "%";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            ps.setString(4, category);
            ps.setString(5, category);
            ps.setBoolean(6, onlyAvailable);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    result.add(readListing(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    // ----- helpers used by the methods above -----

    // Fills parameters 1-8, which are the same for INSERT and UPDATE
    private static void setCommonFields(PreparedStatement ps, Listing l) throws SQLException {
        ps.setString(1, l.getTitle());
        ps.setString(2, l.getDescription());
        ps.setDouble(3, l.getPrice());
        ps.setString(4, l.getCategory());
        ps.setInt(5, l.getQuantity());
        ps.setBoolean(6, l.isAvailable());
        ps.setString(7, l.getBuilding());
        ps.setString(8, l.getSpot());
        if (l.getPhoto() == null) {
            ps.setNull(9, java.sql.Types.BLOB);
        } else {
            ps.setBytes(9, l.getPhoto());
        }
    }

    // Turns the current database row into a Listing object
    private static Listing readListing(ResultSet rs) throws SQLException {
        Listing l = new Listing(
                rs.getString("title"),
                orEmpty(rs.getString("description")),
                rs.getDouble("price"),
                rs.getString("category"),
                rs.getInt("quantity"),
                rs.getBoolean("available"),
                rs.getString("building"),
                orEmpty(rs.getString("spot")),
                rs.getString("owner_username"));
        l.setId(rs.getInt("id"));
        l.setPhoto(rs.getBytes("photo"));   // null if the listing has no photo
        return l;
    }

    private static String orEmpty(String value) {
        return value == null ? "" : value;
    }
}