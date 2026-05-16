package I3.Classes;

/**
 *
 * @author Faysal Ahmed
 */
public class Food {

    private int foodId;
    private String name;
    private int price;

    public int getFood_id() {
        return foodId;
    }

    public void setFood_id(int foodId) {
        if (foodId < 0) {
            throw new IllegalArgumentException("Food ID cannot be negative.");
        }

        this.foodId = foodId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Food name cannot be empty.");
        }

        this.name = name;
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