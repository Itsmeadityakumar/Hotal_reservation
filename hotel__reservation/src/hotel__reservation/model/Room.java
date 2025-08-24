package hotel__reservation.model;

import java.util.Objects;


public class Room implements IRoom {
	private String roomNumber;
	private Double cost;
	private RoomType rType;
	private  boolean free;
	public Room(String roomNumber, Double cost, RoomType roomType, boolean free) {
        if (roomNumber == null || cost == null || roomType == null) {
            throw new IllegalArgumentException("Room fields cannot be null");
        }
        if (cost < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.roomNumber = roomNumber.trim();
        this.cost = cost;
        this.rType = roomType;
        this.free = free;
    }
	public Room(String roomNumber, Double price, RoomType roomType) {
        this(roomNumber, price, roomType, false);
    }
	public String getRoomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}
	public Double getCost() {
		return cost;
	}
	public void setCost(Double cost) {
		this.cost = cost;
	}
	public RoomType getrType() {
		return rType;
	}
	public void setrType(RoomType rType) {
		this.rType = rType;
	}
	public boolean isFree() {
		return free;
	}
	public void setFree(boolean free) {
		this.free = free;
	}
	@Override
	 public String toString() {
        String kind = rType == RoomType.SINGLE ? "Single bed" : "Double bed";
        String priceInfo = free ? "ComplimentaryRoom" : String.format("$%.2f per night", cost);
        return String.format("Room %s - %s\nPrice: %s", roomNumber, kind, priceInfo);
    }
	@Override
	public int hashCode() {
		return Objects.hash(cost, free, rType, roomNumber);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Room other = (Room) obj;
		return Objects.equals(cost, other.cost) && free == other.free && rType == other.rType
				&& Objects.equals(roomNumber, other.roomNumber);
	}
	
}
