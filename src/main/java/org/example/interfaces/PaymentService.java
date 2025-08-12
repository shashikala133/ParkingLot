package org.example.interfaces;

public interface PaymentService {
    void acceptCash(int amount);
    void acceptCredit(int amount, String cardNumber, int cvv);
}
