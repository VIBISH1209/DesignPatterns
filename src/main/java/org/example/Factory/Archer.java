package org.example.Factory;

public class Archer extends Troop{

    public Archer(int d,int h)

    {
        super(h,d);
    }

    @Override
   public  String move() {
        return "archer move";
    }

    @Override
   public String attack() {
        return "archer attacks";
    }

}
