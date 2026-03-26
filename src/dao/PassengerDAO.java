package dao;

import config.DBConnection;
import java.sql.*;

public class PassengerDAO {

    public void addPassenger(String name, int busId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO passenger(name, bus_id) VALUES (?, ?)"
            );
            ps.setString(1, name);
            ps.setInt(2, busId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getBusId(int passengerId) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT bus_id FROM passenger WHERE passenger_id=?"
            );
            ps.setInt(1, passengerId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt("bus_id");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void deletePassenger(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM passenger WHERE passenger_id=?"
            );
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}