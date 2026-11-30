package javaproject;

import java.sql.*;
import java.time.LocalDate;

public class TransactionDAO {

    public void issueEquipment(int studentId, int equipmentId,
            int days) throws InvalidRequestException {

        if (days <= 0) {
            throw new InvalidRequestException(
                    "Invalid number of days!");
        }

        String updateSQL =
                "UPDATE equipment SET available_quantity = "
                + "available_quantity - 1 "
                + "WHERE equipment_id = ? "
                + "AND available_quantity > 0 "
                + "AND equipment_condition = 'GOOD'";

        String insertSQL =
                "INSERT INTO transactions "
                + "(student_id, equipment_id, issue_date, "
                + "due_date, status) VALUES (?, ?, ?, ?, 'ISSUED')";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            con.setAutoCommit(false);

            try (PreparedStatement update =
                         con.prepareStatement(updateSQL);
                 PreparedStatement insert =
                         con.prepareStatement(insertSQL)) {

                update.setInt(1, equipmentId);

                int result = update.executeUpdate();

                if (result == 0) {
                    throw new InvalidRequestException(
                            "Equipment unavailable or damaged!");
                }

                LocalDate issueDate = LocalDate.now();
                LocalDate dueDate = issueDate.plusDays(days);

                insert.setInt(1, studentId);
                insert.setInt(2, equipmentId);
                insert.setDate(3, Date.valueOf(issueDate));
                insert.setDate(4, Date.valueOf(dueDate));

                insert.executeUpdate();

                con.commit();

                System.out.println("Equipment Issued Successfully!");
                System.out.println("Due Date: " + dueDate);

            } catch (Exception e) {

                con.rollback();

                if (e instanceof InvalidRequestException) {
                    throw (InvalidRequestException) e;
                }

                throw new InvalidRequestException(e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            throw new InvalidRequestException(e.getMessage());
        }
    }

    public void returnEquipment(int transactionId,
            String condition) {

        if (!condition.equalsIgnoreCase("GOOD")
                && !condition.equalsIgnoreCase("DAMAGED")) {

            System.out.println("Invalid equipment condition!");
            return;
        }

        String selectSQL =
                "SELECT equipment_id FROM transactions "
                + "WHERE transaction_id = ? AND status = 'ISSUED'";

        String returnSQL =
                "UPDATE transactions SET return_date = ?, "
                + "status = ? WHERE transaction_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            con.setAutoCommit(false);

            try {

                int equipmentId;

                try (PreparedStatement ps =
                             con.prepareStatement(selectSQL)) {

                    ps.setInt(1, transactionId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            throw new SQLException(
                                    "Invalid transaction ID!");
                        }

                        equipmentId = rs.getInt("equipment_id");
                    }
                }

                String status = condition.equalsIgnoreCase("GOOD")
                        ? "RETURNED" : "RETURNED_DAMAGED";

                try (PreparedStatement ps =
                             con.prepareStatement(returnSQL)) {

                    ps.setDate(1, Date.valueOf(LocalDate.now()));
                    ps.setString(2, status);
                    ps.setInt(3, transactionId);

                    ps.executeUpdate();
                }

                String equipmentSQL;

                if (condition.equalsIgnoreCase("GOOD")) {

                    equipmentSQL =
                            "UPDATE equipment SET "
                            + "available_quantity = available_quantity + 1 "
                            + "WHERE equipment_id = ?";

                } else {

                    equipmentSQL =
                            "UPDATE equipment SET "
                            + "equipment_condition = 'DAMAGED' "
                            + "WHERE equipment_id = ?";
                }

                try (PreparedStatement ps =
                             con.prepareStatement(equipmentSQL)) {

                    ps.setInt(1, equipmentId);
                    ps.executeUpdate();
                }

                con.commit();

                System.out.println("Equipment Returned Successfully!");

            } catch (SQLException e) {

                con.rollback();
                System.out.println(e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void showOverdueEquipment() {

        String sql =
                "SELECT * FROM transactions "
                + "WHERE due_date < CURDATE() "
                + "AND status = 'ISSUED'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (con == null) {
                return;
            }

            System.out.println("\n----- OVERDUE EQUIPMENT -----");

            while (rs.next()) {

                System.out.println(
                        "Transaction ID: "
                        + rs.getInt("transaction_id")
                        + " | Student ID: "
                        + rs.getInt("student_id")
                        + " | Equipment ID: "
                        + rs.getInt("equipment_id")
                        + " | Due Date: "
                        + rs.getDate("due_date")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void showMaintenanceReport() {

        String sql =
                "SELECT * FROM equipment "
                + "WHERE equipment_condition = 'DAMAGED'";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (con == null) {
                return;
            }

            System.out.println("\n----- MAINTENANCE REPORT -----");

            while (rs.next()) {

                System.out.println(
                        "Equipment: "
                        + rs.getString("equipment_name")
                        + " | ID: "
                        + rs.getInt("equipment_id")
                        + " | Condition: "
                        + rs.getString("equipment_condition")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}