package org.example.paymentMethod;

public class Cash extends PaymentMethod{
    @Override
    public boolean initiatePayment(int amount) {
        System.out.println("making a payment by cash Rs: "+ amount);
        return true;
    }
}
