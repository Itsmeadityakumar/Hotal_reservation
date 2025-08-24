package hotel__reservation.api;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;

import hotel__reservation.model.Customer;
import hotel__reservation.model.Reservation;
import hotel__reservation.model.Room;
import hotel__reservation.service.CustomerService;
import hotel__reservation.service.ReservationService;


public class HotelResource {
	
	private static final HotelResource inst=new HotelResource();
	private final CustomerService cser=CustomerService.getins();
	private final ReservationService bser=ReservationService.getinst();
	private HotelResource() {
		
	}
	public static HotelResource getinst() {
		return inst;
	}
	public Customer getCustomer(String email) { return cser.getCustomer(email); }

    public void createACustomer(String email, String foreName, String familyName) {
    	cser.addCustomer(email, foreName, familyName);
    }

    public Room getRoom(String roomNumber) {
        return bser.featchRoom(roomNumber);
    }

    public Reservation bookARoom(String cEmail, Room room, Date arrivalDate, Date leavingDate) {
        Customer c = getCustomer(cEmail);
        if (c == null) {
            throw new IllegalArgumentException("No customer found for email: " + cEmail);
        }
        if (room == null) {
            throw new IllegalArgumentException("Selected room does not exist");
        }
        if (arrivalDate == null || leavingDate == null || !arrivalDate.before(leavingDate)) {
            throw new IllegalArgumentException("Invalid check-in/check-out dates");
        }
        return bser.bookARoom(c, room, arrivalDate, leavingDate);
    }

    public Collection<Reservation> getCustomersReservations(String email) {
        Customer c = getCustomer(email);
        if (c == null) return Collections.emptyList();
        return bser.getCustomerBook(c);
    }

    public Collection<Room> findARoom(Date checkIn, Date checkOut) {
        return bser.findRooms(checkIn, checkOut);
    }

    public void addRoom(Room room) {
    	bser.addRoom(room);
    }

}
