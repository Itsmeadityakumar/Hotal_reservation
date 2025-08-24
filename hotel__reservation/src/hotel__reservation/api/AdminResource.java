package hotel__reservation.api;

import java.util.Collection;
import java.util.List;

import hotel__reservation.model.Customer;
import hotel__reservation.model.Room;
import hotel__reservation.service.CustomerService;
import hotel__reservation.service.ReservationService;

public class AdminResource {

	private static final AdminResource ins=new AdminResource();
	private final CustomerService custser=CustomerService.getins();
	private final ReservationService bokser=ReservationService.getinst();
	private AdminResource() {
	}

	public static AdminResource getinst() {
		return ins ;
	}
	public Collection<Customer> fetchallcust(){
		return custser.getAllCustomers();
	}
	
	public void addRoom(List<Room> rooms) {
        if (rooms == null) return;
        for (Room r : rooms) bokser.addRoom(r);
    }
	 public Collection<Room> getAllRooms() {
	        return bokser.featchAllRooms();
	    }

	    public void displayAllReservations() {
	    	bokser.printAllReservation();
	    }
}
