package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        Object obj = context.getBean("helloBean");
//        HelloService hs = (HelloService) obj;
//        hs.sayHello();
//          ExpenseTracker es = (ExpenseTracker) context.getBean("expTracker");
//          es.payRent(10000);
//          es.payElectricityBill(2000);
//          es.sendEmail("Bills paid successfully!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Choice 1:UPI 2:Credit Card");
        int choice = sc.nextInt();
        ExpenseTracker es = (ExpenseTracker) context.getBean("expTracker");
        PaymentService ps = null;
        switch(choice){
            case 1:
                ps = (PaymentService) context.getBean("upi");
                break;
            case 2:
                ps = (PaymentService) context.getBean("cc");
                break;
            default:
                System.out.println("Invalid choice!!!");
        }
        es.setPs(ps);
        es.payRent(10000);
        es.payElectricityBill(2000);
    }

}