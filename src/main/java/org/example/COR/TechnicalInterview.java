package org.example.COR;

import java.util.Scanner;

public class TechnicalInterview extends PlacementProcess{
    Scanner sc=new Scanner(System.in);


       public  TechnicalInterview()
        {
            this.next=new BarRaiserInterview();
        }


    @Override
    public void hire(String candidate) {
        System.out.println("Technical Interview starts..");
        int marks=sc.nextInt();
        if(marks>=70)
        {
            System.out.println("Technical Interview Passed");
            callNext(candidate);

        }
        else {
            System.out.println("Failed at TechnicalInterview");


        }
    }
}
