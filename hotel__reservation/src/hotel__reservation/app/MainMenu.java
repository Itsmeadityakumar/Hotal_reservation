package hotel__reservation.app;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Scanner;

import hotel__reservation.api.HotelResource;
import hotel__reservation.model.Customer;
import hotel__reservation.model.FreeRoom;
import hotel__reservation.model.Reservation;
import hotel__reservation.model.Room;
import hotel__reservation.model.RoomType;

public class MainMenu {
	private static final Scanner sc = new Scanner(System.in);
	private static final HotelResource ho = HotelResource.getinst();
	 private final static SimpleDateFormat dateF = new SimpleDateFormat("MM/dd/yyyy");

	public static void main(String[] args) {
		testRoom();
		run();
	}

	public static void run() {
		while (true) {
            System.out.println("Welcome to the Hotel Reservation Application");
            System.out.println();
            System.out.println("--------------------------------------------------");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an Account");
            System.out.println("4. Admin");
            System.out.println("5. Exit");
            System.out.println("--------------------------------------------------");
            System.out.println("Please select a number for the menu option");

            String selection = sc.nextLine().trim();
            switch (selection) {
                case "1":
                    findAndReserve();
                    break;
                case "2":
                    seeMyReservations();
                    break;
                case "3":
                    createAccount();
                    break;
                case "4":
                    AdminMenu.start();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Error: Invalid Input");
            }
        }
		
	}

	private static void createAccount() {
		System.out.print("Enter Email format: name@domain.com");
        String email = sc.nextLine().trim();

        System.out.print("First Name: ");
        String foreName = sc.nextLine().trim();

        System.out.print("Last Name: ");
        String familyName = sc.nextLine().trim();

        try {
            ho.createACustomer(email, foreName, familyName);
            System.out.println("Account created successfully.");
        } catch (IllegalArgumentException e) {
            System.out.println("Failed to create account: " + e.getMessage());
        }
    }
		

	private static void seeMyReservations() {
		 System.out.println("Enter Email format: name@domain.com");
	        String email = sc.nextLine().trim();
	        Collection<Reservation> li = ho.getCustomersReservations(email);
	        if (li == null || li.isEmpty()) {
	            System.out.println("No reservations");
	        } else {
	            for (var r : li) {
	                System.out.println(r);
	                System.out.println();
	            }
	        }
		
	}

	private static void findAndReserve() {
		
		 try {
	            System.out.print("Enter Check-In Date (MM/dd/yyyy): ");
	            Date in = dateF.parse(sc.nextLine());

	            System.out.print("Enter Check-Out Date (MM/dd/yyyy): ");
	            Date out = dateF.parse(sc.nextLine());
	            
	            if (in == null || out == null || !in.before(out)) {
	                System.out.println("Check-in must be before check-out. Try again.");
	                return;
	            }

	            Collection<Room> r = ho.findARoom(in, out);

	            if (r.isEmpty() || r==null) {
	                System.out.println("No rooms available for the given dates.");
	                return;
	            }

	            System.out.println("Available rooms:");
	            r.forEach(System.out::println);

	            System.out.print("Would you like to book a room? y/n: ");
	            String bookChoice = sc.nextLine().trim();
	            if (!bookChoice.equalsIgnoreCase("y")) return;
	            
	            System.out.println("Do you have an account with us? y/n");
	            if (!sc.nextLine().trim().equalsIgnoreCase("y")) {
	                createAccount();
	            }

	            System.out.println("Enter Email format: name@domain.com");
	            String email = sc.nextLine().trim();
	            Customer c = ho.getCustomer(email);
	            if (c == null) {
	                System.out.println("No account found with this email. Please create an account first.");
	                return;
	            }

	            System.out.print("What room number would you like to reserve ");
	            String roomNumber = sc.nextLine().trim();
	            Room room = ho.getRoom(roomNumber);

	            if (room == null) {
	                System.out.println("Invalid room number.");
	                return;
	            }

	            Reservation bok = ho.bookARoom(email, room, in, out);
	            System.out.println("Reservation successful: \n" + bok);

	        } catch (ParseException e) {
	            System.out.println("Invalid date format. Please use MM/dd/yyyy.");
	        }
		
	}

	public static void testRoom() {
		if (ho.getRoom("101") == null) ho.addRoom(new hotel__reservation.model.Room("101", 99.0, RoomType.SINGLE));
        if (ho.getRoom("102") == null) ho.addRoom(new Room("102", 149.0, RoomType.DOUBLE));
        if (ho.getRoom("103") == null) ho.addRoom(new FreeRoom("103", RoomType.SINGLE));		
	}

}
