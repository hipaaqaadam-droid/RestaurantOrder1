package RestaurantOrder;

public class RestaurantOrderSystem {
    public static void main(String[] args) {

        OrderQueue myQueue = new OrderQueue();

        myQueue.addorder(
                new Order(301, "rahma",
                        "pasta", 6));

        myQueue.addorder(
                new Order(302, "omar",
                        "pizza", 8));

        myQueue.addorder(
                new Order(303, "aisha",
                        "rice", 5));

        System.out.println("Welcome to Restaurant System\n");

        System.out.println("Customer Orders List:");
        myQueue.displayOders();

        System.out.println("\nOrder Waiting to be Served:");
        System.out.println(myQueue.firstOrder());

        System.out.println("\nServing Customer:");
        System.out.println(myQueue.processOrder());

        System.out.println("\nCustomers Still Waiting:");
        System.out.println(myQueue.totalOders());

        System.out.println("\nLatest Orders List:");
        myQueue.displayOders();

        System.out.println("\nThank you for using our system!");

    }
}

