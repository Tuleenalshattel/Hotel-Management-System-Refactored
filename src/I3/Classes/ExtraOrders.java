package I3.Classes;

/**
 *
 * @author Faysal Ahmed
 */
public class ExtraOrders {

    private int orderId;
    private int customerId;
    private String dateTime;
    private int quantity;
    private Item item;

    public int getOrderId() {
        return orderId;
    }

    public void setOrderd(int orderId) {

        if (orderId < 0) {
            throw new IllegalArgumentException("Order ID cannot be negative.");
        }

        this.orderId = orderId;
    }

    public int getCustomer_id() {
        return customerId;
    }

    public void setCustomer_id(int customerId) {

        if (customerId < 0) {
            throw new IllegalArgumentException("Customer ID cannot be negative.");
        }

        this.customerId = customerId;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {

        if (dateTime == null || dateTime.trim().isEmpty()) {
            throw new IllegalArgumentException("Date and time cannot be empty.");
        }

        this.dateTime = dateTime;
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

    public Item getItem() {
        return item;
    }

    public void setItem(Item item) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        this.item = item;
    }

    public int calculateTotal() {
        return item.getPrice() * quantity;
    }
}