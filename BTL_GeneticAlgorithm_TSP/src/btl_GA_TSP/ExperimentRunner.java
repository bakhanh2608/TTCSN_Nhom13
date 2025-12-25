package btl_GA_TSP;

import java.io.*;
import java.util.ArrayList;
import java.util.Locale;
import java.util.PrintWriter;

public class ExperimentRunner {

    /**
     * Chạy 1 bộ dữ liệu (danh sách thành phố) và xuất:
     *  - output/convergence_<datasetCode>.csv
     *  - output/summary.csv (append)
     */
    public static Result runSingle(String datasetCode,
                                   ArrayList<City> cities,
                                   int populationSize,
                                   int generations,
                                   String outDir) throws Exception {

        new File(outDir).mkdirs();

        // ===== CONVERGENCE FILE =====
        String convFile = outDir + File.separator + "convergence_" + datasetCode + ".csv";
        try (PrintWriter conv = new PrintWriter(new FileWriter(convFile))) {
            conv.println("Thế hệ,Đường đi ngắn nhất");

            Population pop = new Population(populationSize, cities);

            long start = System.nanoTime();

            // thế hệ 0
            conv.println("0," + pop.getFittest().getDistance());

            for (int g = 1; g <= generations; g++) {
                pop = GeneticAlgorithm.evolve(pop);
                conv.println(g + "," + pop.getFittest().getDistance());
            }

            long end = System.nanoTime();

            double bestDist = pop.getFittest().getDistance();
            double timeMs = (end - start) / 1_000_000.0;

            // ===== APPEND SUMMARY =====
            File summaryFile = new File(outDir + File.separator + "summary.csv");
            boolean needHeader = !summaryFile.exists();
            try (PrintWriter summary = new PrintWriter(new FileWriter(summaryFile, true))) {
                if (needHeader) {
                    summary.println("Mã bộ dữ liệu,Số lượng thành phố,Đường đi ngắn nhất,Thời gian (ms)");
                }
                summary.printf(Locale.US, "%s,%d,%.4f,%.2f%n",
                        datasetCode, cities.size(), bestDist, timeMs);
            }

            System.out.printf(Locale.US,
                    "✓ %s | N=%d | best=%.4f | time=%.2f ms | conv=%s%n",
                    datasetCode, cities.size(), bestDist, timeMs, convFile);

            return new Result(datasetCode, cities.size(), bestDist, timeMs, convFile);
        }
    }

    /**
     * Chạy thực nghiệm mặc định (10 bộ) theo đúng chuẩn báo cáo:
     * N = {10,12,15,18,20,25,30,40,50,60}, maxCoord=200, seed cố định để tái lập.
     */
    public static void runAllDefault() throws Exception {
        int[] Ns = {10,12,15,18,20,25,30,40,50,60};
        int populationSize = 50;
        int generations = 200;

        String outDir = "output";
        // làm sạch summary cũ để tránh trùng dòng
        File summary = new File(outDir + File.separator + "summary.csv");
        if (summary.exists()) summary.delete();

        for (int i = 0; i < Ns.length; i++) {
            int n = Ns[i];
            long seed = 1000L + i; // cố định, tái lập được
            ArrayList<City> cities = DatasetFactory.generateCities(n, 200, seed);

            String code = String.format("D%02d_N%d", (i + 1), n);
            runSingle(code, cities, populationSize, generations, outDir);
        }

        System.out.println("\nExported: output/summary.csv and output/convergence_*.csv");
    }

    /**
     * Giữ lại hàm cũ để tương thích (nếu bạn đang gọi runAll()).
     */
    public static void runAll() throws Exception {
        runAllDefault();
    }

    public static class Result {
        public final String datasetCode;
        public final int nCities;
        public final double bestDistance;
        public final double timeMs;
        public final String convergenceFile;

        public Result(String datasetCode, int nCities, double bestDistance, double timeMs, String convergenceFile) {
            this.datasetCode = datasetCode;
            this.nCities = nCities;
            this.bestDistance = bestDistance;
            this.timeMs = timeMs;
            this.convergenceFile = convergenceFile;
        }
    }
}
