package I3.Classes;

import java.util.ArrayList;

/**
 *
 * @author Faysal Ahmed
 */
public class Payment {
    
    private static final float MIN_DISCOUNT = 0.0f;
    private static final float MAX_DISCOUNT = 100.0f;
    
    private Booking booking;
    private ArrayList<ExtraOrders> orders;
    
    private int totalRentPrice;
    private int daysStayed;
    private String paymentDate;
    private String paymentMethod;
    
    private boolean hasDiscount;
    private float discount;
    
    private int totalBill;
    
    public Payment(Booking booking) {
        setBooking(booking);
        orders = new ArrayList<>();
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        if (booking == null) {
            throw new IllegalArgumentException("Booking cannot be null.");
        }
        this.booking = booking;
    }

    public ArrayList<ExtraOrders> getOrders() {
        return orders;
    }

    public void addOrder(ExtraOrders order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }
        orders.add(order);
    }

    public int getTotalRentPrice() {
        return totalRentPrice;
    }

    public void setTotalRentPrice(int totalRentPrice) {
        if (totalRentPrice < 0) {
            throw new IllegalArgumentException("Total rent price cannot be negative.");
        }
        this.totalRentPrice = totalRentPrice;
    }

    public int getDaysStayed() {
        return daysStayed;
    }

    public void setDaysStayed(int daysStayed) {
        if (daysStayed < 0) {
            throw new IllegalArgumentException("Days stayed cannot be negative.");
        }
        this.daysStayed = daysStayed;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        if (paymentDate == null || paymentDate.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment date cannot be empty.");
        }
        this.paymentDate = paymentDate;
    }

    public String getPayment_date() {
        return paymentDate;
    }

    public void setPayment_date(String paymentDate) {
        setPaymentDate(paymentDate);
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment method cannot be empty.");
        }
        this.paymentMethod = paymentMethod;
    }

    public String getPayment_method() {
        return paymentMethod;
    }

    public void setPayment_method(String paymentMethod) {
        setPaymentMethod(paymentMethod);
    }

    public boolean isHasDiscount() {
        return hasDiscount;
    }

    public void setHasDiscount(boolean hasDiscount) {
        this.hasDiscount = hasDiscount;
    }

    public float getDiscount() {
        return discount;
    }

    public void setDiscount(float discount) {
        if (discount < MIN_DISCOUNT || discount > MAX_DISCOUNT) {
            throw new IllegalArgumentException("Discount must be between 0 and 100.");
        }
        this.discount = discount;
    }

    public int calculateTotalBill() {
        int orderTotal = calculateOrdersTotal();
        totalBill = orderTotal + totalRentPrice;

        if (hasDiscount) {
            totalBill = applyDiscount(totalBill);
        }

        return totalBill;
    }

    private int calculateOrdersTotal() {
        int orderTotal = 0;

        for (ExtraOrders order : orders) {
            orderTotal += order.calculateTotal();
        }

        return orderTotal;
    }

    private int applyDiscount(int bill) {
        return (int) (bill - (bill * discount / 100));
    }
}