package org.example.Adapter;

public class XmlLegacyAdapter implements Printer {
XmlLegacyPrinter xmlLegacyPrinter;

   public XmlLegacyAdapter(XmlLegacyPrinter xmlLegacyPrinter)
    {
        this.xmlLegacyPrinter=xmlLegacyPrinter;
    }

    public void printData()
    {
        String str=xmlLegacyPrinter.getStr();
        System.out.println("Before:"+str);
        //xml-json logic
        System.out.println("After:"+"{\"name\":\"vibish\"}");
    }


}
