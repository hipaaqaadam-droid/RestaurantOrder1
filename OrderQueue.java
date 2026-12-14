package RestaurantOrder;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
        Queue<Order> orderList = new LinkedList<>();

        public void addorder(Order order) {
            orderList.add(order);
        }

        public void displayOders() {

            for (Order order : orderList) {
                System.out.println(order);
                System.out.println("-------------------");
            }
        }

        public Order firstOrder() {
            return orderList.peek();
        }

        public Order processOrder() {
            return orderList.poll();
        }

        public int totalOders() {
            return orderList.size();
        }
    }
