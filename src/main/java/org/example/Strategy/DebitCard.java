package org.example.Strategy;

public class DebitCard implements PaymentStrategy{

    @Override
    public void pay() {
        System.out.print("Paying through debit card");
    }
}
