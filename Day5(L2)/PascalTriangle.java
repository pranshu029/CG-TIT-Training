package Day5(L2);

import java.util.*;

public class PascalTriangle {

    public int[][] pascalTringle(int n) {
        int[][] arr = new int[n][];
        for (int i = 0; i < n; i++) {
            arr[i] = new int[i + 1];

            // first and last element is always 1
            arr[i][0] = 1;
            arr[i][i] = 1;

            // middle element
            for (int j = 1; j < i; j++) {
                arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
            }
        }
        return arr;
    }

}
