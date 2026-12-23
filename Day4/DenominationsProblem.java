import java.util.*;

public class DenominationsProblem {
    public void changeOwed(int paidAmount, int ticketFare) {
        int amount = paidAmount - ticketFare;
        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        System.out.println("Change Owed: Rs " + amount);

        for (int i = 0; i < notes.length; i++) {

            int count = amount / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count);

                amount = amount % notes[i];

                if (amount > 0) {
                    System.out.print(" | ");
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int paidAmount = sc.nextInt();
        int ticketFare = sc.nextInt();
        System.outprintln(changeOwed(paidAmount, ticketFare));
    }
}


/*
 * public class A13_L1_ExactChangeBreakdown { public static void main(String[]
 * args) { int ch = 2000 - 637; System.out.println("Change Owed: Rs " + ch);
 * boolean first = true; for (int x : new int[]{ 500,200,100,50,20,10,5,2,1 }) {
 * int c = ch / x; if (c > 0) { System.out.print((!first ? " | " : "") + x + "x"
 * + c); first = false; ch %= x; } } System.out.println(); } }
 */
// https://practice.ejet.ai/