package org.example.Factory;

public class Wizard extends Troop{

    public Wizard(int h,int d)
    {
        super(h,d);
    }

    @Override
    public String move() {
        return "wizard move";
    }

    @Override
   public String attack() {
        return "wizard attack";
    }
}
