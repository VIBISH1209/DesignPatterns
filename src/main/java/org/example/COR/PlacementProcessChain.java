package org.example.COR;

public class PlacementProcessChain {
    TechnicalInterview chain;

    public PlacementProcessChain()
    {
        this.chain=new TechnicalInterview();

    }


    public void start(String candidate)
    {
        chain.hire(candidate);
    }

}
