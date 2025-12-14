package model;

public class Room {
    private int roomNumber;
    private String type;
    private double price;
    private boolean isAvailable;

    public Room(int roomNumber, String type, double price, boolean isAvailable) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
        this.isAvailable = isAvailable;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getType() { return type; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { this.isAvailable = available; }

    @Override
    public String toString() {
        return roomNumber + "," + type + "," + price + "," + isAvailable;
    }

    public static Room fromString(String line) {
        String[] parts = line.split(",");
        return new Room(
            Integer.parseInt(parts[0]),
            parts[1],
            Double.parseDouble(parts[2]),
            Boolean.parseBoolean(parts[3])
        );
    }
}
