package org.example;

import org.example.Adapter.JsonPrinter;
import org.example.Adapter.Printer;
import org.example.Adapter.XmlLegacyAdapter;
import org.example.Adapter.XmlLegacyPrinter;
import org.example.COR.PlacementProcessChain;
import org.example.COR.TechnicalInterview;
import org.example.Facade.BankFacade;
import org.example.Factory.Archer;
import org.example.Factory.Troop;
import org.example.Factory.TroopFactory;
import org.example.Factory.Wizard;
import org.example.Proxy.*;
import org.example.Singleton.Singleton;
import org.example.Strategy.*;
import org.example.builder.Email;
import org.example.builder.EmailBuilder;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        Thread t1=new Thread(()->
//        {
//            Singleton obj1=Singleton.getSingleton("1");
//        });
//        Thread t2=new Thread(()->
//        {
//            Singleton obj2=Singleton.getSingleton("2");
//        });
//
//        t1.start();
//        t2.start();
//
//        Scanner sc=new Scanner(System.in);
//        String in=sc.nextLine();
//        Troop troop=TroopFactory.getTroop(in);
//        System.out.println(troop.attack());
//        System.out.println(troop.move());
//        EmailBuilder builder=new EmailBuilder();
//        Email email=builder.setAge(12).build();
//        System.out.print(email.getAge());
//            System.out.print("1.Debit card \n 2.Coupon \n 3.UPI");
//           Scanner sc=new Scanner(System.in);
//        PaymentStrategy strategy=null;
//           int n=sc.nextInt();
//           switch (n)
//        {
//            case 1:
//              strategy=new DebitCard();
//                break;
//            case 2:
//             strategy=new Coupon();
//                break;
//            case 3:
//             strategy=new UPI();
//                break;
//            default:
//                break;
//
//        }
//        PaymentProcessor processor=new PaymentProcessor(strategy);
//        processor.makePayment();

//        XmlLegacyPrinter printer=new XmlLegacyPrinter();
//        XmlLegacyAdapter adapter=new XmlLegacyAdapter(printer);
//        adapter.printData();
//
//        Printer printer1=new JsonPrinter();
//        printer1.printData();

//        TechnicalInterview interview=new TechnicalInterview();
//   interview.hire("vibish");

//        User user=new User(1,"vibish",22,Role.USER);
//        User admin=new User(2,"viyash",17,Role.ADMIN);
//        User target=new User(3,"bot",90,Role.USER);
//
//        UserService service=new UserImpl();
//        UserService proxy=new UserServiceProxy(service);
//
//        proxy.view(user,target);
//        proxy.delete(user,target);
//
//        proxy.view(admin,target);
//        proxy.delete(admin,target);
//
//        BankFacade bankFacade=new BankFacade("123",1000,000);
//        bankFacade.getAmount(1000);
    }
}