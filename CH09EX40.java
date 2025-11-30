public class CH09EX40 {
    public static void main(String[] args) {
        int[][] a = { { 9, 6, 8, 10, 5 }, { 7, 6, 8, 9, 6 }, { 4, 8, 10, 6, 6 } };

        int count = 0;
        //Add one line below to create a loop header so the code counts and prints the number of times the value 6 appears in the second row of array a.
        for (int j = 0; j < a[1].length; j ++) {
            if (a[1][j] == 6)
                count++;
        }
        System.out.println("# of 6s in the 2nd row: " + count);

    }
}