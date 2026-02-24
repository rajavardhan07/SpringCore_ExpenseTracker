package org.example;

public class CreditCardService implements PaymentService{
    @Override
    public void makePayment(double amount) {
        System.out.println(amount + "of payment is done through credit card");
    }
}
