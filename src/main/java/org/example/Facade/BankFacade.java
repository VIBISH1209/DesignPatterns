package org.example.Facade;

public class BankFacade {
    String Pin;
    int Funds;
    int cardNumber;

    public BankFacade(String pin, int funds, int cardNumber) {
        Pin = pin;
        Funds = funds;
        this.cardNumber = cardNumber;
    }

    public void getAmount(int amt)
    {
        if(new PinService().checkPin(Pin) && new CardService().checkCardExpiry(cardNumber) && new FundService().checkFunds(Funds))
        {
            System.out.print("Cash Withdrawn");
            return;
        }
        System.out.print("Cant withdraw");
    }

}
