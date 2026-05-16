package I3.Classes;

/**
 *
 * @author Faysal Ahmed
 */
public class Item {

    private int itemId;
    private String itemName;
    private String description;
    private int price;

    public int getItem_id() {
        return itemId;
    }

    public void setItem_id(int itemId) {
        if (itemId < 0) {
            throw new IllegalArgumentException("Item ID cannot be negative.");
        }

        this.itemId = itemId;
    }

    public String getItem_name() {
        return itemName;
    }

    public void setItem_name(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name cannot be empty.");
        }

        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }

        this.description = description;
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
}