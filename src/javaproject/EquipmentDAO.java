package javaproject;

import java.sql.*;

public class EquipmentDAO {

    public void addEquipment(String name, String number,
            int quantity) {

        String sql = "INSERT INTO equipment "
                + "(equipment_name, identification_number, "
                + "total_quantity, available_quantity, "
                + "equipment_condition) "
                + "VALUES (?, ?, ?, ?, 'GOOD')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) {
                return;
            }

            ps.setString(1, name);
            ps.setString(2, number);
            ps.setInt(3, quantity);
            ps.setInt(4, quantity);

            ps.executeUpdate();

            System.out.println("Equipment Added Successfully!");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void showEquipment() {

        String sql = "SELECT * FROM equipment";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (con == null) {
                return;
            }

            System.out.println("\n----- EQUIPMENT LIST -----");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("equipment_id")
                        + " | Name: " + rs.getString("equipment_name")
                        + " | Number: " + rs.getString("identification_number")
                        + " | Total: " + rs.getInt("total_quantity")
                        + " | Available: " + rs.getInt("available_quantity")
                        + " | Condition: " + rs.getString("equipment_condition")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
