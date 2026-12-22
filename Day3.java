import java.util.*;

public class Day3 {
    // // problem 1
    // private String smartThermostat(String Season, int temperature){
    //     if(Season == "S"){
    //         if(temperature > 28){
    //             String ans =  "Season Summer | temp:"+temperature+" Mode-> 'High Cool";
    //             return ans;
    //         }else if( temperature< 28 && temperature >23){
    //             String ans = "Season Summer | temp:"+temperature+" Mode-> 'Eco Cool";
    //             return ans;
    //         }else if(temperature<23){
    //             String ans ="Season Summer | temp:"+temperature+" Mode-> 'Fan'";
    //             return ans;
            
    //     }else if(Season =="W"){
    //             if(temperature <16){
    //             String ans =  "Season winter:"+temperature+" Mode-> 'High heat";
    //             return ans;
    //         }
    //           else if(temperature <16 && temperature >22){
    //             String ans =  "Season winter:"+temperature+" Mode-> 'Eco heat";
    //             return ans;
    //         }
    //         else if(temperature > 22){
    //             String ans =  "Season winter:"+temperature+" Mode-> 'fan only";
    //             return ans;
    //         }
    //     }
    //     return "enter the valid details";
        

    // }

    // public static void main(String args[]) {
    //     Scanner sc = new scanner(System.in);
    //     System.out.println("Enter the season: for Winter Write 'w' and for Summer write 'S': ");
    //     String Season = sc.nextLine();
    //     System.out.println("Enter the temperature");
    //     int temperature = sc.nextInt();

    //     String ans = smartThermostat(Season, temperature);
    //     System.out.println(ans);

    //     sc.close();
    // }

  


    // problem 2

    // public static void main(String[] args) {
    //     Scanner sc = new Scanner(System.in);
    //     int code = 5;
    //     int view = 1;
    //     int edit = 2;
    //     int delete = 4;

    //     if((code & view) != 0) {
    //         System.out.print("View: Yes | ");
    //     } else {
    //         System.out.print("View: No | ");
    //     }

    //     if((code & edit) != 0) {
    //         System.out.print("Edit: Yes | ");
    //     } else {
    //         System.out.print("Edit: No | ");
    //     }

    //     if((code & delete) != 0) {
    //         System.out.print("Delete: Yes");
    //     } else {
    //         System.out.print("Delete: No");
    //     }
    //     sc.close();
    // }



//     //problem 3
//     public static void main(String args[]){
//      Scanner sc = new Scanner(System.in);

//         int m1 = 92;
//         int m2 = 88;
//         int m3 = 90;
//         double total = m1 + m2 + m3;
//         double percentage = total / 3;
//         double score = percentage / 10;

//         String standing;
//         if(m1 < 40 || m2 < 40 || m3 < 40) {
//             standing = "Fail";
//         }
//         else if(score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
//             standing = "First Division with Distinction";
//         }
//         else if(score >= 6.0) {
//             standing = "First Division";
//         }
//         else if(score >= 4.0) {
//             standing = "Pass";
//         }
//         else {
//             standing = "Fail";
//         }

//         System.out.printf("Percentage: %.2f%%", percentage);
//         System.out.printf(" | Score: %.2f/10", score);
//         System.out.print(" | Standing: " + standing);
//         sc.close();
//     }


    // problem 4
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int usage = 65;
        double charge = 0;
        double levy = 0;
        double total;

        if(usage <= 20) {
            charge = usage * 15;
        }
        else if(usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if(usage < 15) {
            charge = charge - 100;
        }

        if(usage > 60) {
            levy = charge * 12 / 100;
        }

        total = charge + levy;

        System.out.printf("Usage Charge: Rs %.2f", charge);
        System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        System.out.printf(" | Total: Rs %.2f", total);
        sc.close();
    }
}
