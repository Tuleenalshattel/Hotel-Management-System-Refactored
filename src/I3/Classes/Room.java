package I3.Classes;

/**
 *
 * @author Faysal Ahmed
 */
public class Room {

    private int roomId;
    private String roomNo;
    private int bedNumber;

    private boolean hasTV;
    private boolean hasWifi;
    private boolean hasGeyser;
    private boolean hasPhone;

    private RoomFare roomClass;

    public Room(String roomNo) {
        if (roomNo == null || roomNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty.");
        }
        this.roomNo = roomNo;
    }

    public int getRoom_id() {
        return roomId;
    }

    public void setRoom_id(int roomId) {
        if (roomId < 0) {
            throw new IllegalArgumentException("Room ID cannot be negative.");
        }
        this.roomId = roomId;
    }

    public String getRoom_no() {
        return roomNo;
    }

    public void setRoom_no(String roomNo) {
        if (roomNo == null || roomNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty.");
        }
        this.roomNo = roomNo;
    }

    public int getBed_number() {
        return bedNumber;
    }

    public void setBed_number(int bedNumber) {
        if (bedNumber <= 0) {
            throw new IllegalArgumentException("Bed number must be greater than zero.");
        }
        this.bedNumber = bedNumber;
    }

    public boolean isHasTV() {
        return hasTV;
    }

    public void setHasTV(boolean hasTV) {
        this.hasTV = hasTV;
    }

    public boolean isHasWIFI() {
        return hasWifi;
    }

    public void setHasWIFI(boolean hasWifi) {
        this.hasWifi = hasWifi;
    }

    public boolean isHasGizer() {
        return hasGeyser;
    }

    public void setHasGizer(boolean hasGeyser) {
        this.hasGeyser = hasGeyser;
    }

    public boolean isHasPhone() {
        return hasPhone;
    }

    public void setHasPhone(boolean hasPhone) {
        this.hasPhone = hasPhone;
    }

    public RoomFare getRoom_class() {
        return roomClass;
    }

    public void setRoom_class(RoomFare roomClass) {
        if (roomClass == null) {
            throw new IllegalArgumentException("Room class cannot be null.");
        }
        this.roomClass = roomClass;
    }
}