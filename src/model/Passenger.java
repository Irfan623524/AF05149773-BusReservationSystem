package model;

public class Passenger {
    private int id;
    private String name;
    private int busId;

    public Passenger(int id, String name, int busId) {
        this.id = id;
        this.name = name;
        this.busId = busId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getBusId() { return busId; }
}