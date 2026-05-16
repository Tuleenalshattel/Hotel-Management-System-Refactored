package I3.Classes;

import java.util.ArrayList;

/**
 * Represents a hotel booking.
 *
 * @author Faysal Ahmed
 */
public class Booking {

    private static final int DEFAULT_BOOKING_ID = -1;
    private static final String DEFAULT_BOOKING_TYPE = "Reserved";

    private UserInfo customer;
    private ArrayList<Room> rooms;

    private int bookingId;
    private long checkInDateTime;
    private long checkOutDateTime;
    private String bookingType;
    private int numberOfPersons;

    public Booking() {
        initializeBooking();
    }

    private void initializeBooking() {
        customer = new UserInfo();
        rooms = new ArrayList<>();
        bookingId = DEFAULT_BOOKING_ID;
        bookingType = DEFAULT_BOOKING_TYPE;
    }

    public int getBooking_id() {
        return bookingId;
    }

    public void setBooking_id(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingType() {
        return bookingType;
    }

    public void setBookingType(String bookingType) {
        if (bookingType == null || bookingType.trim().isEmpty()) {
            throw new IllegalArgumentException("Booking type cannot be empty.");
        }

        this.bookingType = bookingType;
    }

    public void addRoom(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Room number cannot be empty.");
        }

        rooms.add(new Room(roomNumber));
    }

    public void removeRoom(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            return;
        }

        rooms.removeIf(room -> room.getRoom_no().equals(roomNumber));
    }

    public int getPerson() {
        return numberOfPersons;
    }

    public void setPerson(int numberOfPersons) {
        if (numberOfPersons < 0) {
            throw new IllegalArgumentException("Number of persons cannot be negative.");
        }

        this.numberOfPersons = numberOfPersons;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public int getRoomsFare() {
        int totalFare = 0;

        for (Room room : rooms) {
            totalFare += getRoomPricePerDay(room);
        }

        return totalFare;
    }

    private int getRoomPricePerDay(Room room) {
        return room.getRoom_class().getPricePerDay();
    }

    public UserInfo getCustomer() {
        return customer;
    }

    public void setCustomer(UserInfo customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }

        this.customer = customer;
    }

    public long getCheckInDateTime() {
        return checkInDateTime;
    }

    public void setCheckInDateTime(long checkInDateTime) {
        this.checkInDateTime = checkInDateTime;
    }

    public long getCheckOutDateTime() {
        return checkOutDateTime;
    }

    public void setCheckOutDateTime(long checkOutDateTime) {
        this.checkOutDateTime = checkOutDateTime;
    }
}