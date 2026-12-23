import java.util.Scanner;

public class TrainArrivalProblem {

    public String arrivalTime(int hour, int minute, int duration) {

        int totalMinutes = (hour * 60) + minute + duration);
        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;
        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;
        String ans = "Arrival Time:"+arrivalHour+":"+arrivalMinute+"(+"+days+"day)";
       
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();
        int duration = sc.nextInt();

        String ans = arrivalTime(hour,minute,duration);
        System.out.println("ans");
    }

}
