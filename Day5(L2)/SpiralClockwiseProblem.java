package Day5(L2);

import java.util.*;

public class SpiralClockwiseProblem {

    public int[] spiralPrint(int[][] arr) {
        int top = 0;
        int bottom = arr.length - 1;
        int left = 0;
        int right = arr[0].length - 1;

        ArrayList<Integer> spiral = new ArrayList<>();

        while (top <= bottom && left <= right) {
            for (int col = left; col <= right; col++) {
                spiral.add(arr[top][col]);
            }
            top++;
            for (int row = top; row <= bottom; row++) {
                spiral.add(arr[row][right]);
            }
            right--;
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    spiral.add(arr[bottom][col]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    spiral.add(arr[row][left]);
                }
                left++;
            }
        }
        int[] result = new int[spiral.size()];

        for (int i = 0; i < spiral.size(); i++) {
            result[i] = spiral.get(i);
        }

        return result;
     }

    }

    public static void main(String args[]) {

    }
}
