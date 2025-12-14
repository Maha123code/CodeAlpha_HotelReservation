package model;

import java.time.LocalDate;

public class Booking {
    private String customerName;
    private int roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private boolean isPaid;

    public Booking(String customerName, int roomNumber, LocalDate checkIn, LocalDate checkOut, boolean isPaid) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.isPaid = isPaid;
    }

    public String getCustomerName() { return customerName; }
    public int getRoomNumber() { return roomNumber; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public boolean isPaid() { return isPaid; }
    public void setPaid(boolean paid) { this.isPaid = paid; }

    @Override
    public String toString() {
        return customerName + "," + roomNumber + "," + checkIn + "," + checkOut + "," + isPaid;
    }

    public static Booking fromString(String line) {
        String[] parts = line.split(",");
        return new Booking(
            parts[0],
            Integer.parseInt(parts[1]),
            LocalDate.parse(parts[2]),
            LocalDate.parse(parts[3]),
            Boolean.parseBoolean(parts[4])
        );
    }
}
