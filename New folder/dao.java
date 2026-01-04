import java.util.List;

public interface dao {
    void addOrder(DeliveryOrder order);
    void update(DeliveryOrder order);
    List<DeliveryOrder> getAllOrders();
    void deleteOrder(int orderId);
}
