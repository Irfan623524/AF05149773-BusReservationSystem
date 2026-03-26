package service;

import dao.BusDAO;
import dao.PassengerDAO;

public class ReservationService {

    BusDAO busDAO = new BusDAO();
    PassengerDAO passengerDAO = new PassengerDAO();

    public void bookTicket(String name, int busId) {
        int seats = busDAO.getSeats(busId);

        if (seats > 0) {
            passengerDAO.addPassenger(name, busId);
            busDAO.updateSeats(busId, seats - 1);
            System.out.println("✅ Ticket Booked!");
        } else {
            System.out.println("❌ No seats available!");
        }
    }

    public void cancelTicket(int passengerId) {
        int busId = passengerDAO.getBusId(passengerId);

        if (busId != -1) {
            passengerDAO.deletePassenger(passengerId);
            int seats = busDAO.getSeats(busId);
            busDAO.updateSeats(busId, seats + 1);
            System.out.println("✅ Ticket Cancelled!");
        } else {
            System.out.println("❌ Passenger not found!");
        }
    }
}