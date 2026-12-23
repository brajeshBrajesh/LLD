interface PaymentStrategy{
    public void pay(double amount);
}

class CreditCardStrategy implements PaymentStrategy{
    public void pay(double amount){
        System.out.println("Paying via Credit Card "+ amount);
    }
}

class UPIStrategy implements PaymentStrategy{
    public void pay(double amount){
        System.out.println("Paying via UPI "+ amount);
    }
}

class PaymentService{
    private PaymentStrategy paymentStrategy;
    public PaymentService(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void makePayment(double amount){
        paymentStrategy.pay(amount);
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy ){
        this.paymentStrategy = paymentStrategy;
    }
}

public class Strategy{
    public static void main(String [] args){
        PaymentStrategy creditPaymentStrategy = new CreditCardStrategy();
        PaymentStrategy upiPaymentStrategy = new UPIStrategy();
        

        PaymentService paymentService = new PaymentService(creditPaymentStrategy);
        paymentService.makePayment(200);
        
        paymentService.setPaymentStrategy(upiPaymentStrategy);
        paymentService.makePayment(2000);
    }
}