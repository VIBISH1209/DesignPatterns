package org.example.COR;

public abstract class PlacementProcess {

    protected  PlacementProcess next;

    public PlacementProcess setNext(PlacementProcess placementProcess)
    {
        this.next=placementProcess;
        return placementProcess;
    }

    public void callNext(String candidate)
    {
        if(next!=null)
        {
            next.hire(candidate);
        }
        else {
            System.out.println("All interviews cleared!!");
        }
    }

    public abstract void hire(String candidate);
}
