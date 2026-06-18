package org.example.Strategy;

public class UPI implements PaymentStrategy{

    @Override
    public void pay() {
        System.out.print("Paying through UPI");
    }
}
