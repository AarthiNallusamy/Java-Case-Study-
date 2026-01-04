
package payment;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CreditCardPayment implements Payable {

    private String Name;
    private String cardNumber;
    private double amount;
    private double balance = 10000.00;
    private String paymentStatus;

    public CreditCardPayment(String Name, String cardNumber) {
        this.Name = Name;
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(double amount) {
        this.amount = amount;
        this.paymentStatus = "SUCCESS";
        System.out.println("Processing Credit Card payment of ₹" + amount + " for " + Name + "...");
    }

    @Override
    public void generateReceipt() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");


        String CardNumber = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);

        System.out.println("\n CREDIT CARD PAYMENT RECEIPT:");
        System.out.println("Card Holder Name : " + Name);
        System.out.println("Card Number      : " + CardNumber);
        System.out.println("Amount Paid      : ₹" + amount);
        System.out.println("Remaining Balance: ₹" + (balance+amount));
        System.out.println("Payment Status   : " + paymentStatus);
        System.out.println("Date & Time      : " + now.format(formatter));

    }
}
