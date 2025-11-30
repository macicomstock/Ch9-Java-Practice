public class CH09EX35 {
    public static void main(String[] args) {
        String[][] geo = { { "MD", "NY", "NJ", "MA", "ME", "CA", "MI", "OR" },
                { "Detroit", "Newark", "Boston", "Seattle" } };

        for (int j = 0; j < geo[0].length; j++) {
            // Write code below to print all the states that start with an M in the array geo.
            if(geo[0][j].startsWith("M")){
                System.out.println(geo[0][j]);
            }
        }

    }
}