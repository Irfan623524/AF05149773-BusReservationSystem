package dao;

import config.DBConnection;
import java.sql.*;
import java.util.Scanner;

public class BusDAO {

    public void addBus() {
        try (Connection con = DBConnection.getConnection()) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Bus Name: ");
            String name = sc.nextLine();

            System.out.print("Source: ");
            String source = sc.nextLine();

            System.out.print("Destination: ");
            String dest = sc.nextLine();

            System.out.print("Seats: ");
            int seats = sc.nextInt();

            String sql = "INSERT INTO bus(bus_name, source, destination, seats) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, source);
            ps.setString(3, dest);
            ps.setInt(4, seats);

            ps.executeUpdate();
            System.out.println("✅ Bus added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewBuses() {
        try (Connection con = DBConnection.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM bus");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("bus_id") + " | " +
                    rs.getString("bus_name") + " | " +
                    rs.getString("source") + " -> " +
                    rs.getString("destination") + " | Seats: " +
                    rs.getInt("seats")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getSeats(int busId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT seats FROM bus WHERE bus_id=?");
            ps.setInt(1, busId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt("seats");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void updateSeats(int busId, int seats) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("UPDATE bus SET seats=? WHERE bus_id=?");
            ps.setInt(1, seats);
            ps.setInt(2, busId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}