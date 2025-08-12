package org.example.paymentMethod;

public class CreditCard extends PaymentMethod{

    private String cardNumber;
    private int cvv;

    public CreditCard(String cardNumber, int cvv) {
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean initiatePayment(int amount) {
        System.out.println("making payment via crdit card");
        return true;
    }
}
