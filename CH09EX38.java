public class CH09EX38 {
    public static void main(String[] args) {
        int[][] a = {{9, 6, 8, 10, 5},{7, 6, 8, 9, 6},{4, 8, 10, 6, 6}};

        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            // Write code below to calculate and print the sum of all the elements in the array a
            for (int j = 0; j < a[i].length; j++) {
                sum += a[i][j];
            }
        }
        System.out.println("The sum is " + sum);

    }
}