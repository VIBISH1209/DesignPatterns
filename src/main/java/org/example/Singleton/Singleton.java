package org.example.Singleton;

public class Singleton {

    static volatile Singleton singleton;

    private Singleton(String msg)
    {
        System.out.print("This is singleton object"+msg);
    }

    public static Singleton getSingleton(String msg)
    {
        if(singleton==null) {
            synchronized (Singleton.class) {
                if (singleton == null) {
                    singleton = new Singleton(msg);
                }
            }
        }
        return singleton;
    }

}
