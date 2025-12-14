import java.time.LocalDate;
import java.util.Scanner;
import model.Booking;
import service.Hotel;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while(true) {
            System.out.println("\n1. Search Rooms\n2. Book Room\n3. Cancel Booking\n4. View Bookings\n5. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    System.out.println("Enter room type (Standard, Deluxe, Suite):");
                    String type = sc.nextLine();
                    var available = hotel.searchAvailableRooms(type);
                    if(available.isEmpty()) System.out.println("No rooms available.");
                    else available.forEach(r -> System.out.println("Room " + r.getRoomNumber() + " Price: " + r.getPrice()));
                    break;
                case 2:
                    System.out.println("Enter your name:");
                    String name = sc.nextLine();
                    System.out.println("Enter room number:");
                    int roomNo = sc.nextInt();
                    System.out.println("Enter check-in date (YYYY-MM-DD):");
                    LocalDate in = LocalDate.parse(sc.next());
                    System.out.println("Enter check-out date (YYYY-MM-DD):");
                    LocalDate out = LocalDate.parse(sc.next());
                    hotel.bookRoom(new Booking(name, roomNo, in, out, true));
                    break;
                case 3:
                    System.out.println("Enter room number to cancel:");
                    hotel.cancelBooking(sc.nextInt());
                    break;
                case 4:
                    hotel.viewBookings();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
