package org.example.Adapter;

public class JsonPrinter implements Printer{
    @Override
    public void printData() {
        System.out.println("{\"name\":\"vibish\"}");
    }


}
