package payment;
public interface Payable {
    void makePayment(double amount);
    void generateReceipt();
}
