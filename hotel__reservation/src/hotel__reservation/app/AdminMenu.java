package hotel__reservation.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import hotel__reservation.api.AdminResource;
import hotel__reservation.model.FreeRoom;
import hotel__reservation.model.Room;
import hotel__reservation.model.RoomType;


public class AdminMenu {
	private static final Scanner sc = new Scanner(System.in);
	private static final AdminResource own = AdminResource.getinst();
	public static void start() {
		while (true) {
            System.out.println();
            System.out.println("Admin Menu");
            System.out.println("--------------------------------------------------");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
//            System.out.println("5. Add Test Data");
            System.out.println("5. Back to Main Menu");
            System.out.println("--------------------------------------------------");
            System.out.println("Please select a number for the menu option");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                	own.fetchallcust().forEach(System.out::println);
                    break;
                case "2":
                	own.getAllRooms().forEach(System.out::println);
                    break;
                case "3":
                	own.displayAllReservations();
                    break;
                case "4":
                    addRoomFlow();
                    break;
//                case "5":
//                    seed();
//                    break;
                case "5":
                    return;
                default:
                    System.out.println("Error: Invalid Input");
            }
        }
		
	}
	private static void addRoomFlow() {
		List<Room> rooms = new ArrayList<>();
        String again;
        do {
            System.out.println("Enter room number");
            String number = sc.nextLine().trim();
            System.out.println("Enter price per night");
            double price = readDouble();
            System.out.println("Enter room type: 1 for single bed, 2 for double bed");
            int type = readInt();
            RoomType rt = RoomType.type(type);

            Room r = price == 0.0 ? new FreeRoom(number, rt) : new Room(number, price, rt);
            rooms.add(r);

            System.out.println("Would you like to add another room y/n");
            again = sc.nextLine().trim();
            while (!again.equalsIgnoreCase("y") && !again.equalsIgnoreCase("n")) {
                System.out.println("Please enter Y (Yes) or N (No)");
                again = sc.nextLine().trim();
            }
        } while (again.equalsIgnoreCase("y"));

        own.addRoom(rooms);
		
	}
	private static int readInt() {
		 while (true) {
	            try {
	                return Integer.parseInt(sc.nextLine().trim());
	            } catch (Exception e) {
	                System.out.println("Please enter a valid integer");
	            }
	        }
	}
	private static double readDouble() {
		 while (true) {
	            try {
	                return Double.parseDouble(sc.nextLine().trim());
	            } catch (Exception e) {
	                System.out.println("Please enter a valid number");
	            }
	        }
	}

}
