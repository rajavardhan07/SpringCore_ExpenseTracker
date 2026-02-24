package org.example;

public class UpiPaymentService implements PaymentService{
    @Override
    public void makePayment(double amount) {
        System.out.println(amount + " of payment is done through upi");
    }
}
