
// 19th
import java.util.*;

public class Day2 {
    // first question
    // public String evaluateLoan(int creditScore, int income, int debtRatio) {
    // if (creditScore < 600) {
    // return "Rejected";
    // }
    // if (creditScore >= 750 && debtRatio <= 40) {
    // return "Approved (Prime 9.0%)";
    // }
    // if (creditScore >= 600 && creditScore <= 749 && debtRatio <= 35 && income >=
    // 400000) {
    // return "Approved (Standard 11.5%)";
    // }
    // return "Manual Review";
    // }

    // public static void main(String args[]){
    // Scanner sc = new scanner(System.in);
    // System.out.print("Enter creditScore:");
    // int creditScore = sc.nextInt();
    // System.out.println("enter debt:");
    // int debt = sc.nextInt();
    // System.out.println("enter income");
    // int income = sc.nextInt();

    // String ans = evaluateLoan(creditScore,income,debt);
    // System.out.println("ans");
    // }

    // 2nd problem
    // public static void main(String args[]){

    // private string QuadraticEquation(int a,int b,int c){
    // int Discriminant = b*b-(4*a*c);

    // }

    // Scanner sc = new scanner(System.in);
    // System.out.println("enter the value of a, b,c");
    // int a= sc.nextInt();
    // int b = sc.nextInt();
    // int c = sc.nextInt();

    // String ans = QuadraticEquation(a,b,c);

    // }

    // 3rd problem
    // private int calculateExpanse(String roomType, int night, boolean peakSeason, boolean weekend, boolean breakfast) {
    //     int baseRate;

    //     switch (roomType.trim().toUpperCase()) {
    //         case "S":
    //             baseRate = 2500;
    //             break;
    //         case "D":
    //             baseRate = 4000;
    //             break;
    //         case "U":
    //             baseRate = 7000;
    //             break;
    //         default:
    //             throw new IllegalArgumentException("Invalid room type: " + roomType + " (Use S, D, or U)");
    //     }

    //     double nightlyRoomRate = baseRate;
    //     if (peakSeason) {
    //         nightlyRoomRate = baseRate * 1.25;
    //     }

    //     int extrasPerNight = 0;
    //     if (weekend) {
    //         extrasPerNight += 500;
    //     }
    //     if (breakfast) {
    //         extrasPerNight += 350;
    //     }

    //     double totalBill = (nightlyRoomRate + extrasPerNight) * night;
    //     return (int) Math.round(totalBill);
    // }

    // public static void main(String args[]){
    //     Scanner sc = new Scanner(System.in);
    //     System.out.println("enter the room type");
    //     String roomType = sc.next();
    //     System.out.println("Enter the number of Night you want to stay");
    //     int night = sc.nextInt();
    //     System.out.println("peak season");
    //     boolean peakSeason = sc.nextBoolean();
    //     System.out.println("Is it in weekend");
    //     boolean weekend= sc.nextBoolean();
    //     System.out.println("You want to include Breakfast or not");
    //     boolean BreakFast = sc.nextBoolean();
    //     int totalExpanse = calculateExpanse(roomType,night,peakSeason, weekend, breakfast);
    //     System.out.println(totalExpanse); 

    //     sc.close();
    // }


    // fourth problem
      private int calculateOverlapArea(int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
        int Left = Math.max(x1, x3);
        int Right = Math.min(x2, x4);
        int Bottom = Math.max(y1, y3);
        int Top = Math.min(y2, y4);

        int width = Right - Left;
        int height = Top -Bottom;

        if (width > 0 && height > 0) {
            return width * height;
        }
        return 0;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter Zone 1 bottom-left (x1 y1):");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.println("Enter Zone 1 top-right (x2 y2):");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        System.out.println("Enter Zone 2 bottom-left (x3 y3):");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();

        System.out.println("Enter Zone 2 top-right (x4 y4):");
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();

        int area = calculateOverlapArea(x1, y1, x2, y2, x3, y3, x4, y4);

        if (area > 0) {
            System.out.println("Zones Overlap: Yes | Overlap Area: " + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
           sc.close();
    }
}