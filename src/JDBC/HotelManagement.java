package JDBC;

import java.sql.*;
import java.util.*;

import static java.lang.System.exit;

public class HotelManagement {

    private static final String url = "jdbc:mysql://localhost:3306/practice";
    private static final String username = "root";
    private static final String password = "Ketan@1317";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found");
            return;
        }

        try (Connection connection = DriverManager.getConnection(url, username, password);
             Scanner scanner = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n********** HOTEL MANAGEMENT SYSTEM **********");
                System.out.println("1. Reserve a Room");
                System.out.println("2. View Reservations");
                System.out.println("3. Get Room Number");
                System.out.println("4. Update Reservation");
                System.out.println("5. Delete Reservation");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        reserveRoom(connection, scanner);
                        break;
                    case 2:
                        viewReservations(connection);
                        break;
                    case 3:
                        getRoomNumber(connection, scanner);
                        break;
                    case 4:
                        updateReservation(connection, scanner);
                        break;
                    case 5:
                        deleteReservation(connection, scanner);
                        break;
                    case 0:
                        exitSystem();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

        } catch (SQLException | InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }

    // Reserve Room
    private static void reserveRoom(Connection connection, Scanner sc) throws SQLException {
        System.out.print("Enter Guest Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        System.out.print("Enter Contact Number: ");
        String contact = sc.next();

        String query = "INSERT INTO hotelManagement (guest_name, room_number, contact_number) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setInt(2, roomNo);
            ps.setString(3, contact);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Reservation Successful!" : "Reservation Failed!");
        }
    }

    // View Reservations
    private static void viewReservations(Connection connection) {
        String query = "SELECT * FROM hotelManagement";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            System.out.println("\n------ Current Reservations ------");
            System.out.printf("%-5s %-15s %-10s %-15s %-20s%n",
                    "ID", "Guest", "Room", "Contact", "Date");

            while (rs.next()) {
                System.out.printf("%-5d %-15s %-10d %-15s %-20s%n",
                        rs.getInt("reservation_id"),
                        rs.getString("guest_name"),
                        rs.getInt("room_number"),
                        rs.getString("contact_number"),
                        rs.getTimestamp("reservation_date"));
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // Get Room Number
    private static void getRoomNumber(Connection connection, Scanner sc) throws SQLException {
        System.out.print("Enter Guest Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        String query = "SELECT room_number FROM hotelManagement WHERE guest_name = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Room Number: " + rs.getInt("room_number"));
            } else {
                System.out.println("No reservation found.");
            }
        }
    }

    //  Update Reservation
    private static void updateReservation(Connection connection, Scanner sc) throws SQLException {
        System.out.print("Enter Reservation ID: ");
        int id = sc.nextInt();

        System.out.print("Enter New Room Number: ");
        int room = sc.nextInt();

        if(!reservationExists(connection,id)){
            System.out.println("Reservation Not found!");
        }

        String query = "UPDATE hotelManagement SET room_number = ? WHERE reservation_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, room);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Reservation Updated!" : "Update Failed!");
        }
    }

    //  Delete Reservation
    private static void deleteReservation(Connection connection, Scanner sc) throws SQLException {
        System.out.print("Enter Reservation ID: ");
        int id = sc.nextInt();

        if(!reservationExists(connection,id)){
            System.out.println("Reservation Not found!");
        }

        String query = "DELETE FROM hotelManagement WHERE reservation_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Reservation Deleted!" : "Deletion Failed!");
        }
    }

    // Exit Animation
    private static void exitSystem() throws InterruptedException {
        System.out.print("Exiting");
        for (int i = 0; i < 5; i++) {
            System.out.print(".");
            Thread.sleep(400);
        }
        System.out.println("\nThank you for using Hotel Management System");
        exit(0);
    }

    private static boolean reservationExists(Connection connection, int reservationId) {
        String query = "SELECT 1 FROM hotelManagement WHERE reservation_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, reservationId);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // if row exists
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

}
