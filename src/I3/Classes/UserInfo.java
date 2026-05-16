package I3.Classes;

/**
 * Represents customer information in the hotel management system.
 *
 * @author Faysal Ahmed
 */
public class UserInfo {

    private int customerId;
    private String name;
    private String address;
    private String phoneNo;
    private String type;

    public int getCustomer_id() {
        return customerId;
    }

    public void setCustomer_id(int customerId) {
        if (customerId < 0) {
            throw new IllegalArgumentException("Customer ID cannot be negative.");
        }
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be empty.");
        }
        this.address = address;
    }

    public String getPhone_no() {
        return phoneNo;
    }

    public void setPhone_no(String phoneNo) {
        if (phoneNo == null || phoneNo.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phoneNo = phoneNo;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Customer type cannot be empty.");
        }
        this.type = type;
    }
}