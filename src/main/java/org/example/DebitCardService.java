package org.example;

public class DebitCardService implements PaymentService {
    @Override
    public void makePayment(double amount) {
        System.out.println("Payment of Rs." + amount + " made using Debit Card");
    }
}
