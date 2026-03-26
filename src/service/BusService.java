package service;

import dao.BusDAO;

public class BusService {
    BusDAO dao = new BusDAO();

    public void addBus() {
        dao.addBus();
    }

    public void viewBuses() {
        dao.viewBuses();
    }
}