import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class fileseverice implements dao {
    private File data;
    private List<DeliveryOrder> orders;

    public fileseverice() {
        data = new File("orders.dat");
        orders = new ArrayList<>();

        try {
            if (!data.exists()) {
                data.createNewFile();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readFile() {
        if (data.length() == 0) {
            orders = new ArrayList<>();
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(data))) {
            orders = (List<DeliveryOrder>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private void writeData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(data))) {
            oos.writeObject(orders);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void addOrder(DeliveryOrder order) {
        readFile();
        orders.add(order);
        writeData();
        System.out.println("Order added successfully.");
    }

    @Override
    public void update(DeliveryOrder order) {
        readFile();
        boolean found = false;
        for (int i = 0; i < orders.size(); i++) {
            if (orders.get(i).getOrderId() == order.getOrderId()) {
                orders.set(i, order);
                found = true;
                break;
            }
        }
        if (found) {
            writeData();
            System.out.println("Order updated successfully.");
        } else {
            System.out.println("Order ID not found. Cannot update.");
        }
    }

    @Override
    public List<DeliveryOrder> getAllOrders() {
        readFile();
        return orders;
    }

    @Override
    public void deleteOrder(int orderId) {
        readFile();
        boolean removed = orders.removeIf(o -> o.getOrderId() == orderId);
        if (removed) {
            writeData();
            System.out.println("Order deleted successfully.");
        } else {
            System.out.println("Order ID not found.");
        }
    }


    public List<DeliveryOrder> sortByRestaurant() {
        readFile();
        orders.sort((o1, o2) -> o1.getRestaurantName().compareToIgnoreCase(o2.getRestaurantName()));
        return orders;
    }

    public List<DeliveryOrder> sortByStatus() {
        readFile();
        orders.sort((o1, o2) -> o1.getStatus().compareToIgnoreCase(o2.getStatus()));
        return orders;
    }
}
