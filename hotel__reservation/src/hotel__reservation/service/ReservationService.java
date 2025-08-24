package hotel__reservation.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import hotel__reservation.model.Customer;
import hotel__reservation.model.Reservation;
import hotel__reservation.model.Room;


public class ReservationService {
	private static final ReservationService single=new ReservationService();
	private final Map< String, Room> roomsbyid=new LinkedHashMap<>();
	private final Set<Reservation> book=new LinkedHashSet<>();
	
	private ReservationService() {
		
	}

	public static ReservationService getinst() {
		return single;
	}
	
	public void addRoom(Room room) {
        if (room == null || room.getRoomNumber() == null) return;
        roomsbyid.put(room.getRoomNumber(), room);
    }
	
	public Room featchRoom(String roomNumber) {
        if (roomNumber == null) return null;
        return roomsbyid.get(roomNumber);
    }
	
	public Reservation bookARoom(Customer cust, Room room, Date arrivalDate, Date leavingDate) {
		Reservation r = new Reservation(cust, room, arrivalDate, leavingDate);
		book.add(r);
        return r;
    }
	
	public Collection<Room> findRooms(Date checkIn, Date checkOut) {
        if (checkIn == null || checkOut == null) return Collections.emptyList();
        if (!checkIn.before(checkOut)) return Collections.emptyList();

        Set<String> bookedRoomIds = new HashSet<>();
        for (Reservation res : book) {
            if (overlap(checkIn, checkOut, res.getArrivalDate(), res.getLeavingDate())) {
                Room r = res.getRoom();
                if (r != null && r.getRoomNumber() != null) {
                	bookedRoomIds.add(r.getRoomNumber());
                }
            }
        }
        List<Room> available = new ArrayList<>();
        for (Room room : roomsbyid.values()) {
            if (room == null) continue;
            if (!bookedRoomIds.contains(room.getRoomNumber())) {
                available.add(room);
            }
        }
        return available;
	}
	
	
	public Collection<Reservation> getCustomerBook(Customer customer) {
        if (customer == null) return Collections.emptyList();
        List<Reservation> list = new ArrayList<>();
        String email = customer.getEmail();
        if (email == null) return list;
        for (Reservation r : book) {
            if (r != null && r.getCustomer() != null && email.equals(r.getCustomer().getEmail())) {
                list.add(r);
            }
        }
        return list;
    }
	public Collection<Room> featchAllRooms() {
        return new ArrayList<>(roomsbyid.values());
    }
	public void printAllReservation() {
        if (book.isEmpty()) {
            System.out.println("No reservations found");
            return;
        }
        for (Reservation r : book) {
            System.out.println(r);
            System.out.println();
        }
    }
	 private static boolean overlap(Date newStart, Date newEnd, Date existingStart, Date existingEnd) {
	        if (newStart == null || newEnd == null || existingStart == null || existingEnd == null) {
	            return false;
	        }
	        if (newEnd.compareTo(existingStart) <= 0) return false;
	        if (newStart.compareTo(existingEnd) >= 0) return false;
	        return true;
	    }

}
