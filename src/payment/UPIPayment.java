
package payment;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class UPIPayment implements Payable {

    private String upiId;
    private double amount;
    private double balance = 10000.00;
    private String paymentStatus;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void makePayment(double amount) {
        this.amount = amount;
        this.paymentStatus = "SUCCESS";
        System.out.println("Processing UPI payment of ₹" + amount + " using " + upiId + "...");
    }

    @Override
    public void generateReceipt() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("UPI PAYMENT RECEIPT:");
        System.out.println("UPI ID           : " + upiId);
        System.out.println("Amount Paid      : ₹" + amount);
        System.out.println("Payment Status   : " + paymentStatus);
        System.out.println("Remaining Balance: ₹" + (balance+amount));
        System.out.println("Date & Time      : " + now.format(formatter));

    }
}

