import java.util.List;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        fileseverice service = new fileseverice();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Food Orderid");
            System.out.println("2. Update Food Order");
            System.out.println("3. View All Orders");
            System.out.println("4. Delete Order");
            System.out.println("5. Sort by Restaurant Name");
            System.out.println("6. Sort by Status");
            System.out.println("Any other number to Exit");

            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    try {
                        System.out.println("Enter Order ID:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter Restaurant Name:");
                        String restaurant = sc.nextLine();
                        System.out.println("Enter Customer Phone (10 digits):");
                        String phone = sc.nextLine();
                        System.out.println("Enter Status:");
                        String status = sc.nextLine();

                        DeliveryOrder order = new DeliveryOrder(id, restaurant, phone, status);
                        service.addOrder(order);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Enter Order ID to update:");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Enter new Restaurant Name:");
                        String restaurant = sc.nextLine();
                        System.out.println("Enter new Customer Phone (10 digits):");
                        String phone = sc.nextLine();
                        System.out.println("Enter new Status:");
                        String status = sc.nextLine();

                        DeliveryOrder order = new DeliveryOrder(id, restaurant, phone, status);
                        service.update(order);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    List<DeliveryOrder> allOrders = service.getAllOrders();
                    if (allOrders.isEmpty()) {
                        System.out.println("No orders found.");
                    } else {
                        allOrders.forEach(System.out::println);
                    }
                    break;

                case 4:
                    System.out.println("Enter Order ID to delete:");
                    int delId = sc.nextInt();
                    service.deleteOrder(delId);
                    break;

                case 5:
                    service.sortByRestaurant().forEach(System.out::println);
                    break;

                case 6:
                    service.sortByStatus().forEach(System.out::println);
                    break;

                default:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
            }
        }
    }
}
