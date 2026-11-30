package javaproject;

import java.sql.*;

public class StudentDAO {

    public void addStudent(String name, String rollNumber) {

        String sql = "INSERT INTO students "
                + "(student_name, roll_number) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) {
                return;
            }

            ps.setString(1, name);
            ps.setString(2, rollNumber);

            ps.executeUpdate();

            System.out.println("Student Added Successfully!");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void showStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (con == null) {
                return;
            }

            System.out.println("\n----- STUDENT LIST -----");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("student_id")
                        + " | Name: " + rs.getString("student_name")
                        + " | Roll Number: " + rs.getString("roll_number")
                );
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
