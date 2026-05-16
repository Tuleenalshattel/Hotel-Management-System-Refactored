package I3.Classes;

/**
 *
 * @author Faysal Ahmed
 */
public class RoomFare {
    
  
    private String roomType;
    private int pricePerDay;

  
  
    public String getRoom_type() {
        return roomType;
    }

    public void setRoom_type(String roomType) {
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new IllegalArgumentException("Room type cannot be empty.");
        }
        this.roomType = roomType;
    }

    public int getPricePerDay() {
        return pricePerDay;
    }

    public void setPricePerDay(int pricePerDay) {
        if (pricePerDay < 0) {
            throw new IllegalArgumentException("Price per day cannot be negative.");
        }
        this.pricePerDay = pricePerDay;
    }
    
    
    
    
}
