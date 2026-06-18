package org.example.COR;

import java.util.Scanner;

public class BarRaiserInterview extends PlacementProcess{
    Scanner sc=new Scanner(System.in);
    BarRaiserInterview()
    {
        this.next=new BehaviouralInterview();
    }
    @Override
    public void hire(String candidate) {
        System.out.println("BarRaiser Interview starts..");
        int marks=sc.nextInt();

        if(marks>=80)
        {
            System.out.println("BarRaiser Interview Passed");
            callNext(candidate);
        }
        else {
            System.out.println("Failed at BarRaiser Interview");

        }
    }
}
