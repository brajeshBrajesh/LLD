// Scenario:

// An order can have the following states:
// - PLACED - Order has been created.
// - CONFIRMED - Payment is successful and order is confirmed.
// - SHIPPED - Order has been shipped.
// - DELIVERED - Order has been delivered.
// - CANCELLED - Order has been cancelled.
// Business rules:
// 1. An order can be confirmed only after being placed.
// 2. An order can be shipped only after being confirmed.
// 3. An order can be delivered only after being shipped.
// 4. An order can be cancelled before it is shipped.
// 5. Invalid transitions should print an appropriate message.

enum OrderStatus {
    PLACED,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}

class Order {
    private String orderId;
    private OrderStatus status;

    public Order(String orderId) {
        this.orderId = orderId;
        this.status = OrderStatus.PLACED;
    }

    public void confirmOrder() {
        if (status == OrderStatus.PLACED) {
            status = OrderStatus.CONFIRMED;
            System.out.println("Order confirmed");
        } else {
            System.out.println("Cannot confirm order");
        }
    }

    public void shipOrder() {
        if (status == OrderStatus.CONFIRMED) {
            status = OrderStatus.SHIPPED;
            System.out.println("Order shipped");
        } else {
            System.out.println("Cannot ship order");
        }
    }

    public void deliverOrder() {
        if (status == OrderStatus.SHIPPED) {
            status = OrderStatus.DELIVERED;
            System.out.println("Order delivered");
        } else {
            System.out.println("Cannot deliver order");
        }
    }

    public void cancelOrder() {
        if (status == OrderStatus.PLACED ||
            status == OrderStatus.CONFIRMED) {

            status = OrderStatus.CANCELLED;
            System.out.println("Order cancelled");
        } else {
            System.out.println("Cannot cancel order");
        }
    }

    public OrderStatus getStatus() {
        return status;
    }
}

public class WrongState {
    public static void main(String[] args) {

        Order order = new Order("ORD-101");

        order.confirmOrder();
        order.shipOrder();
        order.deliverOrder();
        order.cancelOrder();

        System.out.println("Final Status: " + order.getStatus());
    }
}
