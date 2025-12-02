package com.pluralsight.data;

import com.pluralsight.models.Shipper;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShippersDataManager {

    private final DataSource dataSource;

    public ShippersDataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // ------------------------------------------------
    // INSERT NEW SHIPPER
    // ------------------------------------------------
    public int insertShipper(String name, String phone) {
        String sql = "INSERT INTO shippers (CompanyName, Phone) VALUES (?, ?)";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setString(2, phone);

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return -1;
    }

    // ------------------------------------------------
    // GET ALL SHIPPERS
    // ------------------------------------------------
    public List<Shipper> getAllShippers() {
        List<Shipper> list = new ArrayList<>();
        String sql = "SELECT ShipperID, CompanyName, Phone FROM shippers ORDER BY ShipperID";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Shipper(
                        rs.getInt("ShipperID"),
                        rs.getString("CompanyName"),
                        rs.getString("Phone")
                ));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return list;
    }

    // ------------------------------------------------
    // UPDATE PHONE NUMBER
    // ------------------------------------------------
    public void updatePhone(int id, String newPhone) {
        String sql = "UPDATE shippers SET Phone = ? WHERE ShipperID = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newPhone);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    // ------------------------------------------------
    // DELETE SHIPPER
    // ------------------------------------------------
    public void deleteShipper(int id) {
        String sql = "DELETE FROM shippers WHERE ShipperID = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
