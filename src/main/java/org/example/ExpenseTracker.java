package org.example;

public class ExpenseTracker {
    private PaymentService ps;
    public ExpenseTracker(){};
    public ExpenseTracker(PaymentService ps){
        this.ps = ps;
    }
    public PaymentService getPs() {
        return ps;
    }
    public void setPs(PaymentService ps) {
        this.ps = ps;
    }
    public void payRent(double amount){
        System.out.println("Rent of Rs." + amount + " is being paid...");
        ps.makePayment(amount);
    }
    public void payElectricityBill(double amount){
        System.out.println("Electricity bill of Rs." + amount + " is being paid...");
        ps.makePayment(amount);
    }
}
