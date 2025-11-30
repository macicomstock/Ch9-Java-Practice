public class CH09EX37 {
    public static void main(String[] args) {
        String[][] geo = { { "MD", "NY", "NJ", "MA", "ME", "CA", "MI", "OR" },
                { "Detroit", "Newark", "Boston", "Seattle" } };

        for (int i = 0; i < geo.length; i++) {
            //Write code below to print all elements of the array geo
            for(int j = 0; j < geo[i].length; j++) {
                System.out.println(geo[i][j]);
            }
        }

    }
}