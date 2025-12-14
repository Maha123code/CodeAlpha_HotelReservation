package service;

import model.Room;
import model.Booking;

import java.io.*;
import java.util.*;
import java.time.LocalDate;

public class Hotel {
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();
    private final String roomFile = "data/rooms.txt";
    private final String bookingFile = "data/bookings.txt";

    public Hotel() {
        loadRooms();
        loadBookings();
    }

    // Load rooms from file
    private void loadRooms() {
        try (BufferedReader br = new BufferedReader(new FileReader(roomFile))) {
            String line;
            while((line = br.readLine()) != null) {
                rooms.add(Room.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("Rooms file not found, creating sample rooms.");
            // create sample rooms
            rooms.add(new Room(101, "Standard", 1000, true));
            rooms.add(new Room(102, "Deluxe", 2000, true));
            rooms.add(new Room(201, "Suite", 3000, true));
            saveRooms();
        }
    }

    // Load bookings from file
    private void loadBookings() {
        try (BufferedReader br = new BufferedReader(new FileReader(bookingFile))) {
            String line;
            while((line = br.readLine()) != null) {
                bookings.add(Booking.fromString(line));
            }
        } catch (IOException e) {
            System.out.println("No existing bookings.");
        }
    }

    // Save rooms to file
    private void saveRooms() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(roomFile))) {
            for(Room r : rooms) {
                bw.write(r.toString());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    // Save bookings to file
    private void saveBookings() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookingFile))) {
            for(Booking b : bookings) {
                bw.write(b.toString());
                bw.newLine();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    // Search available rooms
    public List<Room> searchAvailableRooms(String type) {
        List<Room> available = new ArrayList<>();
        for(Room r : rooms) {
            if(r.getType().equalsIgnoreCase(type) && r.isAvailable()) available.add(r);
        }
        return available;
    }

    // Book room
    public void bookRoom(Booking booking) {
        for(Room r : rooms) {
            if(r.getRoomNumber() == booking.getRoomNumber() && r.isAvailable()) {
                r.setAvailable(false);
                bookings.add(booking);
                saveRooms();
                saveBookings();
                System.out.println("Booking successful!");
                return;
            }
        }
        System.out.println("Room not available!");
    }

    // Cancel booking
    public void cancelBooking(int roomNumber) {
        Iterator<Booking> it = bookings.iterator();
        while(it.hasNext()) {
            Booking b = it.next();
            if(b.getRoomNumber() == roomNumber) {
                it.remove();
                for(Room r : rooms) {
                    if(r.getRoomNumber() == roomNumber) r.setAvailable(true);
                }
                saveRooms();
                saveBookings();
                System.out.println("Booking canceled!");
                return;
            }
        }
        System.out.println("Booking not found!");
    }

    // View bookings
    public void viewBookings() {
        if(bookings.isEmpty()) { System.out.println("No bookings."); return; }
        for(Booking b : bookings) {
            System.out.println(b.getCustomerName() + " booked room " + b.getRoomNumber() + 
                               " from " + b.getCheckIn() + " to " + b.getCheckOut() +
                               " Paid: " + b.isPaid());
        }
    }
}
