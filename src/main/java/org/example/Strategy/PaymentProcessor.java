package org.example.Strategy;

public class PaymentProcessor {
   private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy)
    {
        this.strategy=strategy;
    }

    public void makePayment()
    {
        strategy.pay();
    }


}
