
interface OrderState {
    void confirmOrder(Order order);
    void shipOrder(Order order);
    void deliverOrder(Order order);
    void cancelOrder(Order order);
}

// 1. PLACED State (Initial State)
class PlacedState implements OrderState {

    @Override
    public void confirmOrder(Order order) {
        System.out.println(order.getOrderId() + " - Order confirmed");
        order.setCurrentState(new ConfirmedState());
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Cannot ship order. First confirm order.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Cannot deliver order. First ship order.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println(order.getOrderId() + " - Order cancelled");
        order.setCurrentState(new CancelledState());
    }
}

// 2. CONFIRMED State
class ConfirmedState implements OrderState {

    @Override
    public void confirmOrder(Order order) {
        System.out.println("Order is already confirmed.");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println(order.getOrderId() + " - Order shipped");
        order.setCurrentState(new ShippedState());
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Cannot deliver order. First ship order.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println(order.getOrderId() + " - Order cancelled");
        order.setCurrentState(new CancelledState());
    }
}

// 3. SHIPPED State
class ShippedState implements OrderState {

    @Override
    public void confirmOrder(Order order) {
        System.out.println("Order is already shipped.");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Order is already shipped.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println(order.getOrderId() + " - Order delivered");
        order.setCurrentState(new DeliveredState());
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Cannot cancel order after shipping.");
    }
}

// 4. DELIVERED State (Terminal State)
class DeliveredState implements OrderState {

    @Override
    public void confirmOrder(Order order) {
        System.out.println("Cannot confirm. Order already delivered.");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Cannot ship. Order already delivered.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Order is already delivered.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Cannot cancel delivered order.");
    }
}

// 5. CANCELLED State (Terminal State)
class CancelledState implements OrderState {

    @Override
    public void confirmOrder(Order order) {
        System.out.println("Cannot confirm cancelled order.");
    }

    @Override
    public void shipOrder(Order order) {
        System.out.println("Cannot ship cancelled order.");
    }

    @Override
    public void deliverOrder(Order order) {
        System.out.println("Cannot deliver cancelled order.");
    }

    @Override
    public void cancelOrder(Order order) {
        System.out.println("Order is already cancelled.");
    }
}

// Context Class
class Order {

    private String orderId;
    private OrderState currentState;

    public Order(String orderId) {
        this.orderId = orderId;
        this.currentState = new PlacedState();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setCurrentState(OrderState currentState) {
        this.currentState = currentState;
    }

    public void confirmOrder() {
        currentState.confirmOrder(this);
    }

    public void shipOrder() {
        currentState.shipOrder(this);
    }

    public void deliverOrder() {
        currentState.deliverOrder(this);
    }

    public void cancelOrder() {
        currentState.cancelOrder(this);
    }
}

// Main Class
public class State {

    public static void main(String[] args) {

        Order order = new Order("ORD-101");

        order.deliverOrder();
        order.confirmOrder();
        order.confirmOrder();
        order.shipOrder();
        order.cancelOrder();
        order.deliverOrder();
    }
}
