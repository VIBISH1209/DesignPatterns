package org.example.COR;

import java.util.Scanner;

public class BehaviouralInterview extends PlacementProcess{
    Scanner sc=new Scanner(System.in);
    @Override
    public void hire(String candidate) {
        System.out.println("Behavioural Interview starts..");
        int marks=sc.nextInt();
        if(marks>=90)
        {
            System.out.println("Behavioural Interview passed");
            callNext(candidate);
        }
        else {
            System.out.println("Failed at BehaviouralInterview");

        }

    }
}
