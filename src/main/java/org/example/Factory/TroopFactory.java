package org.example.Factory;

public class TroopFactory {

    public static Troop getTroop(String in)
    {
        if(in.equalsIgnoreCase("Wizard"))
        {
            return new Wizard(9,10);
        }
        else {
            return new Archer(9,10);
        }
    }


}
