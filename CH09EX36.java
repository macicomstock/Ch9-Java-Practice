public class CH09EX36 {
    public static void main(String[] args) {
        String[][] geo = { { "MD", "NY", "NJ", "MA", "ME", "CA", "MI", "OR" },
                { "Detroit", "Newark", "Boston", "Seattle" } };

        for (int j = 0; j < geo[1].length; j++) {
            //Write code below to print all the cities in the array geo.
            System.out.println(geo[1][j]);
        }

    }
}