import java.io.Serializable;

public class DeliveryOrder implements Serializable, Comparable<DeliveryOrder> {
    private int orderId;
    private String restaurantName;
    private String customerPhone;
    private String status;

    public DeliveryOrder(int orderId, String restaurantName, String customerPhone, String status) {
        this.orderId = orderId;
        this.restaurantName = restaurantName;
        setCustomerPhone(customerPhone); // Validate phone
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        // Validate 10-digit phone number
        if (!customerPhone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number! Must be 10 digits.");
        }
        this.customerPhone = customerPhone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Comparable to sort by orderId
    @Override
    public int compareTo(DeliveryOrder o) {
        return Integer.compare(this.orderId, o.orderId);
    }

    @Override
    public String toString() {
        return "DeliveryOrder [orderId=" + orderId + ", restaurantName=" + restaurantName +
                ", customerPhone=" + customerPhone + ", status=" + status + "]";
    }
}
