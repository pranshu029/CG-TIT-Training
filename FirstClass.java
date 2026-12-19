import java.util.*;

public class FirstClass {
    // private int calculateBaseTax(int salary){
    // // first problem
    // if(salary <= 300000){
    // return 0;
    // }else if(salary > 300000 && salary <= 700000 ){
    // int tax = (5/100)*salary;
    // return tax;
    // }else if(salary > 700000 && salary <= 1200000 ){
    // int tax = (10/100)*salary;
    // return tax;
    // }else{
    // int tax = (15/100)*salary;
    // return tax;
    // }
    // }

    // public static void main(String args[]){
    // Scanner sc = new Scanner(System.in);
    // System.out.println("Enter your Salary");
    // int salary = sc.nextInt();
    // int tax = calculateBaseTax(salary);
    // int cess = (4/100)*salary;
    // int totalTax = tax+cess;
    // int ans = salary-totalTax;
    // System.out.println(ans);
    // }

    // Second problem

    // public static void main(String[] args) {
    // Scanner sc = new Scanner(System.in);

    // char zone = sc.next().charAt(0);
    // double weight = sc.nextDouble();
    // String hazard = sc.next();
    // String priority = sc.next();

    // double rate = 0;
    // if (zone == 'N') {
    // rate = 12;
    // } else if (zone == 'S') {
    // rate = 15;
    // } else if (zone == 'E') {
    // rate = 18;
    // } else {
    // rate = 14;
    // }

    // double base = weight * rate;
    // double heavy = 0;
    // if (weight >= 50) {
    // heavy = base * 0.10;
    // }

    // double hazardFee = 0;
    // if (hazard.equals("Yes")) {
    // hazardFee = 500;
    // }

    // double total = base + heavy + hazardFee;
    // if (priority.equalsIgnoreCase("Yes")) {
    // total = total * 1.25;
    // }

    // System.out.println("Zone Base Charge  Rs " + base);
    // System.out.println("Heavy Fee (10%) Rs " + heavy);
    // System.out.println("Hazard Escort Fee Rs " + hazardFee);
    // System.out.println("Priority Total Rs " + total);
    // sc.close();
    // }

    // 3rd problem

    // public static void main(String args[]) {
    // Scanner sc = new Scanner(System.in);

    // int day = 28;
    // int month = 2;
    // int year = 2024;

    // int totalDays = 0;

    // if(month == 1 || month == 3 || month == 5 ||
    // month == 7 || month == 8 || month == 10 ||
    // month == 12) {
    // totalDays = 31;
    // }
    // else if(month == 4 || month == 6 ||
    // month == 9 || month == 11) {
    // totalDays = 30;
    // }
    // else if(month == 2) {
    // if(year%400 == 0 || (year% 4 == 0 && year %100 != 0)) {
    // totalDays = 29;
    // }
    // else {
    // totalDays = 28;
    // }
    // }

    // day = day + 1;

    // if(day > totalDays) {
    // day = 1;
    // month = month + 1;
    // }

    // if(month > 12) {
    // month = 1;
    // year = year + 1;
    // }

    // System.out.println("Next Date: " + day + "-" + month + "-" + year);
    // }

    // 4th problem
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int hour = 3;
        int minute = 30;

        double h = (hour % 12) * 30 + minute * 0.5;
        double m = minute * 6;

        double angle = h - m;

        if (angle < 0) {
            angle = -angle;
        }

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("smaller Hand angle at " + hour + ":" + minute + " = " + angle + " degrees");
        sc.close();
    }
}