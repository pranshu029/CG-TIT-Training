package Day5(L2);
import java.util.*;

public class TerrainSpotter{

    public class Main {
        public static void main(String[] args) {

            int[][] a = { { 3, 7, 8 }, { 9, 11, 13 }, { 15, 16, 17 } };
            for (int i = 0; i < 3; i++) {
                //minimum element in the row
                int min = a[i][0];
                int col = 0;

                for (int j = 1; j < 3; j++) {
                    if (a[i][j] < min) {
                        min = a[i][j];
                        col = j;
                    }
                }
                boolean saddle = true; // // Check if it is maximum in its column

                for (int k = 0; k < 3; k++) {
                    if (a[k][col] > min) {
                        saddle = false;
                        break;
                    }
                }
                if (saddle) {
                    System.out.println("Saddle Point: " + min + " at (Row " + (i + 1) + ", Col " + (col + 1) + ")");
                }
            }
        }
    }
}
