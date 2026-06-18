package org.example.Factory;

public abstract class Troop {

    private int health;
    private int damage;
    public Troop(int h,int d)
    {
        this.health=h;
        this.damage=d;
    }

    public abstract String move();
   public   abstract String attack();
}
