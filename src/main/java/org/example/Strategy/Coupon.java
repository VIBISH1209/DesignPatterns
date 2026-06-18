package org.example.Strategy;

public class Coupon implements PaymentStrategy{
    @Override
    public void pay() {
        System.out.print("Paying through Coupon");
    }
}
