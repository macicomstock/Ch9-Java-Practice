public class CH09EX41 {
    public static void main(String[] args) {
        int[][] a = { { 9, 6, 8, 10, 5 }, { 7, 6, 8, 9, 6 }, { 4, 8, 10, 6, 6 } };

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            //Add code below to calculate the sum of the elements in the second column of array a.
            sum += a[i][1];
        }
        System.out.println("sum is " + sum);

    }
}