package model;

public class Bus {
    private int id;
    private String name, source, destination;
    private int seats;

    public Bus(int id, String name, String source, String destination, int seats) {
        this.id = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.seats = seats;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public int getSeats() { return seats; }
}