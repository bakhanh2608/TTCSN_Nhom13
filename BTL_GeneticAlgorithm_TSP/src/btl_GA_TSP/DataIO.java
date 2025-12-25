package btl_GA_TSP;

import java.io.*;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class DataIO {

    /**
     * Đọc danh sách thành phố từ file CSV/TXT.
     * Định dạng hỗ trợ:
     *  - CSV: mỗi dòng "x,y" hoặc "x;y" hoặc "x y"
     *  - Có/không có header
     */
    public static ArrayList<City> readCities(File file) throws IOException {
        ArrayList<City> cities = new ArrayList<>();
        try (Scanner sc = new Scanner(file)) {
            sc.useLocale(Locale.US);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                // bỏ qua header nếu có chữ
                if (line.matches(".*[a-zA-ZÀ-ỹ].*")) continue;

                String[] parts = line.split("[,;\\s]+");
                if (parts.length < 2) continue;

                int x = Integer.parseInt(parts[0].trim());
                int y = Integer.parseInt(parts[1].trim());
                cities.add(new City(x, y));
            }
        }
        if (cities.isEmpty()) {
            throw new IOException("File không có dữ liệu thành phố hợp lệ: " + file.getName());
        }
        return cities;
    }

    /**
     * Ghi danh sách thành phố ra CSV: mỗi dòng "x,y".
     */
    public static void writeCities(File file, ArrayList<City> cities) throws IOException {
        file.getParentFile().mkdirs();
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("x,y");
            for (City c : cities) {
                pw.println(c.getX() + "," + c.getY());
            }
        }
    }
}
