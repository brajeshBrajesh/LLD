
class PaymentService {

    public void pay(String paymentType, double amount) {

        if (paymentType.equals("CREDIT_CARD")) {
            System.out.println(
                "Processing credit card payment: " + amount
            );

        } else if (paymentType.equals("UPI")) {
            System.out.println(
                "Processing UPI payment: " + amount
            );

        } else if (paymentType.equals("PAYPAL")) {
            System.out.println(
                "Processing PayPal payment: " + amount
            );

        } else {
            throw new IllegalArgumentException(
                "Invalid payment type"
            );
        }
    }
}

public class StrategyWrong{
    public static void main(String [] args){
        PaymentService paymentService = new PaymentService();
        paymentService.pay("CREDIT_CARD",123);
    }
}