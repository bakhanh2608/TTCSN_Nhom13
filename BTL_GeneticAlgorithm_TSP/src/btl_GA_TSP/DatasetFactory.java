package btl_GA_TSP;

import java.util.*;

public class DatasetFactory {

    public static ArrayList<City> generateCities(int n, int maxCoord, long seed) {
        Random rnd = new Random(seed);
        ArrayList<City> cities = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = rnd.nextInt(maxCoord + 1);
            int y = rnd.nextInt(maxCoord + 1);
            cities.add(new City(x, y));
        }
        return cities;
    }
}
