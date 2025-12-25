package btl_GA_TSP;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class TSPRunner {

    public static void chayNhapTay() throws Exception {
        System.out.println("\nBẠN ĐÃ CHỌN: NHẬP TAY TOẠ ĐỘ THÀNH PHỐ\n");

        int n = InputHandler.nhapSoNguyenDuong("→ Nhập số lượng thành phố (N): ");
        int populationSize = InputHandler.nhapSoNguyenDuong("→ Nhập kích thước quần thể (Population size): ");
        int generations = InputHandler.nhapSoNguyenDuong("→ Nhập số thế hệ (Generations): ");

        ArrayList<City> cities = new ArrayList<>();
        System.out.println("\nNhập toạ độ từng thành phố (x, y). Ví dụ: x=10, y=20");
        for (int i = 0; i < n; i++) {
            System.out.println("— Thành phố " + (i + 1));
            int x = InputHandler.nhapSoNguyenKhongAm("   x = ");
            int y = InputHandler.nhapSoNguyenKhongAm("   y = ");
            cities.add(new City(x, y));
        }

        String datasetCode = InputHandler.nhapChuoi("→ Đặt mã bộ dữ liệu (vd: D_tay_01): ");
        String outDir = "output";
        ExperimentRunner.runSingle(datasetCode, cities, populationSize, generations, outDir);

        // tùy chọn: lưu lại dataset để dùng cho lần chạy sau
        boolean save = InputHandler.nhapYesNo("Bạn có muốn lưu bộ dữ liệu này vào thư mục data/ không?");
        if (save) {
            File f = new File("data/" + datasetCode + ".csv");
            DataIO.writeCities(f, cities);
            System.out.println("Đã lưu dataset: " + f.getPath());
        }
    }

    public static void chaySinhNgauNhien() throws Exception {
        System.out.println("\nBẠN ĐÃ CHỌN: NHẬP THÔNG SỐ → SINH DỮ LIỆU THÀNH PHỐ NGẪU NHIÊN\n");

        int n = InputHandler.nhapSoNguyenDuong("→ Nhập số lượng thành phố (N): ");
        int maxCoord = InputHandler.nhapSoNguyenDuong("→ Nhập giá trị toạ độ tối đa (maxCoord): ");
        long seed = InputHandler.nhapSoLong("→ Nhập seed (vd: 12345) để tái lập kết quả: ");

        int populationSize = InputHandler.nhapSoNguyenDuong("→ Nhập kích thước quần thể (Population size): ");
        int generations = InputHandler.nhapSoNguyenDuong("→ Nhập số thế hệ (Generations): ");

        ArrayList<City> cities = DatasetFactory.generateCities(n, maxCoord, seed);

        String datasetCode = "D_rand_N" + n + "_S" + seed;
        ExperimentRunner.runSingle(datasetCode, cities, populationSize, generations, "output");

        boolean save = InputHandler.nhapYesNo("Bạn có muốn lưu bộ dữ liệu này vào thư mục data/ không?");
        if (save) {
            File f = new File("data/" + datasetCode + ".csv");
            DataIO.writeCities(f, cities);
            System.out.println("Đã lưu dataset: " + f.getPath());
        }
    }

    public static void chayDocTuFile() throws Exception {
        System.out.println("\nBẠN ĐÃ CHỌN: ĐỌC DỮ LIỆU THÀNH PHỐ TỪ FILE\n");
        String path = InputHandler.nhapChuoi("→ Nhập đường dẫn file (vd: data/dataset_01.csv): ");
        File file = new File(path);

        ArrayList<City> cities = DataIO.readCities(file);

        int populationSize = InputHandler.nhapSoNguyenDuong("→ Nhập kích thước quần thể (Population size): ");
        int generations = InputHandler.nhapSoNguyenDuong("→ Nhập số thế hệ (Generations): ");

        String name = file.getName();
        String datasetCode = name.contains(".") ? name.substring(0, name.lastIndexOf('.')) : name;

        ExperimentRunner.runSingle(datasetCode, cities, populationSize, generations, "output");
    }

    public static void chayBatchThuMucData() throws Exception {
        System.out.println("\nBẠN ĐÃ CHỌN: CHẠY BATCH TẤT CẢ DATASET TRONG THƯ MỤC data/\n");

        File folder = new File("data");
        if (!folder.exists() || !folder.isDirectory()) {
            System.out.println("KHÔNG TÌM THẤY THƯ MỤC data/. Hãy tạo thư mục data/ và đặt các file .csv vào đó.");
            return;
        }

        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".csv"));
        if (files == null || files.length == 0) {
            System.out.println("THƯ MỤC data/ KHÔNG CÓ FILE .csv NÀO!");
            return;
        }

        Arrays.sort(files, Comparator.comparing(File::getName));

        int populationSize = InputHandler.nhapSoNguyenDuong("→ Nhập kích thước quần thể (Population size): ");
        int generations = InputHandler.nhapSoNguyenDuong("→ Nhập số thế hệ (Generations): ");

        for (File f : files) {
            ArrayList<City> cities = DataIO.readCities(f);
            String name = f.getName();
            String datasetCode = name.contains(".") ? name.substring(0, name.lastIndexOf('.')) : name;
            ExperimentRunner.runSingle(datasetCode, cities, populationSize, generations, "output");
        }

        System.out.println("\nĐã chạy xong batch. Kiểm tra: output/summary.csv và output/convergence_*.csv");
    }
}
