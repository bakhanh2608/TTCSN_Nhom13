package btl_GA_TSP;

public class run {
    public static void main(String[] args) throws Exception {

        System.out.println("""
            ╔══════════════════════════════════════════════════════════════════╗
            ║     GIẢI BÀI TOÁN TSP BẰNG THUẬT TOÁN DI TRUYỀN (GA - TSP)       ║
            ║                       TTCSN - NHÓM 13                            ║
            ╚══════════════════════════════════════════════════════════════════╝
            """);

        while (true) {
            System.out.println("═".repeat(68));
            System.out.println("                          MENU CHÍNH");
            System.out.println("═".repeat(68));
            System.out.println("1 → Nhập tay toạ độ thành phố (Manual input)");
            System.out.println("2 → Nhập thông số → sinh ngẫu nhiên thành phố (Random dataset)");
            System.out.println("3 → Đọc thành phố từ file (.csv/.txt)");
            System.out.println("4 → Chạy batch tất cả dataset có sẵn trong thư mục data/");
            System.out.println("5 → Chạy thực nghiệm mặc định 10 bộ (xuất summary + convergence)");
            System.out.println("0 → Thoát chương trình");
            System.out.println("═".repeat(68));

            int choice = InputHandler.nhapSoNguyenKhongAm("→ Nhập lựa chọn của bạn (0-5): ");

            switch (choice) {
                case 0 -> {
                    System.out.println("Đã thoát chương trình.");
                    return;
                }
                case 1 -> TSPRunner.chayNhapTay();
                case 2 -> TSPRunner.chaySinhNgauNhien();
                case 3 -> TSPRunner.chayDocTuFile();
                case 4 -> TSPRunner.chayBatchThuMucData();
                case 5 -> ExperimentRunner.runAllDefault();
                default -> System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.\n");
            }
        }
    }
}
