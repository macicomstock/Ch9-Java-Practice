public class CH09EX39 {
    public static void main(String[] args) {
        int[][] a = { { 9, 6, 8, 10, 5 }, { 7, 6, 8, 9, 6 }, { 4, 8, 10, 6, 6 } };

        int count = 0;
        for (int i = 0; i < a.length; i++) {
            //Write code below to count and print the number of times the value 8 appears in the array a.
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] == 8) {
                    count++;
                }
            }
        }
        System.out.println("# of 8s in a: "+count);
    }
}