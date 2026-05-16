package I3.Classes;

/**
 * Represents a food order linked to a hotel booking.
 *
 * @author Faysal
 */
public class Order {

    private int orderId;
    private int bookingId;
    private String foodItem;
    private int price;
    private int quantity;
    private int total;

    // Refactored constructor
    public Order(int bookingId, String foodItem, int price, int quantity) {

        setBookingId(bookingId);
        setFoodItem(foodItem);
        setPrice(price);
        setQuantity(quantity);

        calculateTotal();
    }

    // Old constructor kept for compatibility
    public Order(int bookingId, String foodItem, int price, int quantity, int total) {

        setBookingId(bookingId);
        setFoodItem(foodItem);
        setPrice(price);
        setQuantity(quantity);

        this.total = total;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {

        if (orderId < 0) {
            throw new IllegalArgumentException("Order ID cannot be negative.");
        }

        this.orderId = orderId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {

        if (bookingId < 0) {
            throw new IllegalArgumentException("Booking ID cannot be negative.");
        }

        this.bookingId = bookingId;
    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {

        if (foodItem == null || foodItem.trim().isEmpty()) {
            throw new IllegalArgumentException("Food item cannot be empty.");
        }

        this.foodItem = foodItem;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {

        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }

        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.quantity = quantity;
    }

    public int getTotal() {
        return total;
    }

    private void calculateTotal() {
        total = price * quantity;
    }
}