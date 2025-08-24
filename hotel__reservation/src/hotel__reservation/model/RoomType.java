package hotel__reservation.model;


public enum RoomType {

	 SINGLE, DOUBLE;
	
		public static RoomType type(int code) {
	        return code == 2 ? DOUBLE : SINGLE;
	    }
}
