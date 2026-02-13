package com.tap;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementJDBC {

    private static final String URL = "jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Gpcet@123";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void addPatient(int id, String name, String disease, String doctor) {
        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?)";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, disease);
            ps.setString(4, doctor);

            ps.executeUpdate();
            System.out.println("✅ Patient Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void viewPatients() {
        String sql = "SELECT * FROM patients";

        try (Connection con = getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID | Name | Disease | Doctor");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(rs.getInt("pid") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("disease") + " | " +
                        rs.getString("doctor"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void updateDisease(int id, String disease) {
        String sql = "UPDATE patients SET disease=? WHERE pid=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, disease);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Patient Disease Updated Successfully");
            } else {
                System.out.println("⚠ Patient ID Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE pid=?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Patient Deleted Successfully");
            } else {
                System.out.println("⚠ Patient ID Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n---- Hospital Management System ----");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Disease");
            System.out.println("4. Delete Patient");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();

                    addPatient(id, name, disease, doctor);
                    break;

                case 2:
                    viewPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Disease: ");
                    String newDisease = sc.nextLine();

                    updateDisease(uid, newDisease);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int did = sc.nextInt();

                    deletePatient(did);
                    break;

                case 5:
                    System.out.println("✅ Application Closed");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid Choice");
            }
        }
    }
}
