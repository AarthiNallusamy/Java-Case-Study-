
package Paymentmain;

import java.util.Scanner;
import payment.*;

public class PaymentTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        Payable payment = null;

        System.out.print("Enter amount to pay: ₹");
        double amount = sc.nextDouble();
        sc.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Card Number: ");
                String cardNumber = sc.nextLine();
                payment = new CreditCardPayment(name, cardNumber);
                break;

            case 2:
                System.out.print("Enter your UPI ID: ");
                String upiId = sc.nextLine();
                payment = new UPIPayment(upiId);
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        payment.makePayment(amount);
        payment.generateReceipt();
    }
}
