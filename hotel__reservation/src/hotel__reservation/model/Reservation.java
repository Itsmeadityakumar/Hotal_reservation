package hotel__reservation.model;

import java.text.SimpleDateFormat;
import java.util.Date;


public class Reservation {
	private final Customer customer;
	private final Room room;
	private final Date arrivalDate;
	private final Date leavingDate;
	
	public Reservation(Customer customer, Room room, Date arrivalDate, Date leavingDate) {
        if (customer == null || room == null || arrivalDate == null || leavingDate == null) {
            throw new IllegalArgumentException("Reservation fields cannot be null");
        }
        if (!leavingDate.after(arrivalDate)) {
            throw new IllegalArgumentException("Checkout must be after check-in");
        }
        this.customer = customer;
        this.room = room;
        this.arrivalDate = arrivalDate;
        this.leavingDate = leavingDate;
    }

	public Customer getCustomer() {
		return customer;
	}

	public Room getRoom() {
		return room;
	}

	public Date getArrivalDate() {
		return arrivalDate;
	}

	public Date getLeavingDate() {
		return leavingDate;
	}
	
	public String toString() {
        SimpleDateFormat fmt = new SimpleDateFormat("EEE MMM dd  yyyy");
        return customer.getForeName() + " " + customer.getFamilyName() + "\n" +
               room.toString() + "\n" +
               "Checkin Date: " + fmt.format(arrivalDate) + "\n" +
               "Checkout Date: " + fmt.format(leavingDate);
    }

}
