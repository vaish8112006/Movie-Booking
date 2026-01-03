package MovieBooking;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Viewer viewer1 = new Viewer();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter numberOfSeats");
        BigInteger inputNumberOfSeats =new BigInteger(sc.nextLine());
        System.out.println("Enter ScreenType");
        BigInteger inputScreenType = new BigInteger(sc.nextLine());
        System.out.println("Enter wantsSnacks");
        String inputWantsSnacks = sc.nextLine();
        if (inputWantsSnacks == "yes") {
            System.out.println("enter Quantity");
            int inputQuantity = sc.nextInt();
        }
        if (viewer1.getScreenType() == "Gold") {
            GoldScreen goldScreen = new GoldScreen(1234, 150, 150, 1000, viewer1);
            viewer1.setGoldScreen(goldScreen);
            goldScreen.calculateSnackPrice();
            goldScreen.calculateTicketPrice();
            goldScreen.generalBill();
            goldScreen.applyDiscount();
            System.out.println("===== BOOKING SUMMARY =====");
            System.out.println(viewer1.getGoldScreen().getBookingId());
            System.out.println(viewer1.getGoldScreen().getTicketPrice());
            System.out.println(viewer1.getGoldScreen().getSnackPrice());
            System.out.println(viewer1.getGoldScreen().getTotalBill());

        }
        else  {
            SilverScreen silverScreen = new SilverScreen(1234, 150, 150, 1000, viewer1);
            viewer1.setSilverScreen(silverScreen);
            silverScreen.calculateSnackPrice();
            silverScreen.calculateTicketPrice();
            silverScreen.generalBill();
            silverScreen.applyDiscount();
            System.out.println("===== BOOKING SUMMARY =====");
            System.out.println(viewer1.getSilverScreen().getBookingId());
            System.out.println(viewer1.getSilverScreen().getTicketPrice());
            System.out.println(viewer1.getSilverScreen().getSnackPrice());
            System.out.println(viewer1.getSilverScreen().getTotalBill());
        }




        Viewer viewer2=new Viewer();
        Scanner sc2 =new Scanner(System.in);
        System.out.println("Enter numberOfSeats");
        int inputNumberOfSeats2=sc2.nextInt();
        System.out.println("Enter ScreenType");
        int inputScreenType2=sc2.nextInt();
        System.out.println("Enter wantsSnacks");
        String inputWantsSnacks2=sc2.nextLine();
        if(inputWantsSnacks=="yes"){
            System.out.println("enter Quantity");
            int inputQuantity=sc.nextInt();
        }
        if(viewer2.getScreenType() == "Silver") {
            SilverScreen silverScreen = new SilverScreen(1234, 150, 150, 1000, viewer2);
            viewer2.setSilverScreen(silverScreen);
            silverScreen.calculateSnackPrice();
            silverScreen.calculateTicketPrice();
            silverScreen.generalBill();
            silverScreen.applyDiscount();
            System.out.println("===== BOOKING SUMMARY =====");
            System.out.println(viewer2.getSilverScreen().getBookingId());
            System.out.println(viewer2.getSilverScreen().getTicketPrice());
            System.out.println(viewer2.getSilverScreen().getSnackPrice());
            System.out.println(viewer2.getSilverScreen().getTotalBill());
        }

        else {
            GoldScreen goldScreen = new GoldScreen(1234, 150, 150, 1000, viewer2);
            viewer2.setGoldScreen(goldScreen);
            goldScreen.calculateSnackPrice();
            goldScreen.calculateTicketPrice();
            goldScreen.generalBill();
            goldScreen.applyDiscount();
            System.out.println("===== BOOKING SUMMARY =====");
            System.out.println(viewer2.getGoldScreen().getBookingId());
            System.out.println(viewer2.getGoldScreen().getTicketPrice());
            System.out.println(viewer2.getGoldScreen().getSnackPrice());
            System.out.println(viewer2.getGoldScreen().getTotalBill());
        }
        System.out.println("===== COMPARISON =====");
        if (viewer1.getTotalBill() > viewer2.getTotalBill()) {
            System.out.println("Viewer 1 paid more!");
        }
else if (viewer2.getTotalBill() > viewer1.getTotalBill()) {
            System.out.println("Viewer 2 paid more!");
        }
else
            System.out.println("Both paid same amount!");



    }
}
