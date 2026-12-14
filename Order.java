package RestaurantOrder;

public class Order {
        int orderID;
        String customerName;
        String foodName;
        int price;

        public Order(int orderID, String customerName,
                     String foodName, int price) {

            this.orderID = orderID;
            this.customerName = customerName;
            this.foodName = foodName;
            this.price = price;
        }

        @Override
        public String toString() {

            return "Order ID: " + orderID +
                    "\nCustomer Name: " + customerName +
                    "\nFood Name: " + foodName +
                    "\nPrice: $" + price;
        }
    }

