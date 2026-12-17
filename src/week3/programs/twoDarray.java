package week3.programs;

public class twoDarray {
    public static void main(String[] args) {
        int[][] arr={
                {1,2},
                {3,4}
        };
        for (int[] ints : arr) {
            for (int j = 0; j < arr.length; j++) {
                System.out.println(ints[j]);
            }
        }
    }
    }








