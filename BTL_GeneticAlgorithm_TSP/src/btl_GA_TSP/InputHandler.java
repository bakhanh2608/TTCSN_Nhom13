package btl_GA_TSP;

import java.util.Scanner;

public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    public static int nhapSoNguyenDuong(String msg) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) return value;
                System.out.println("Lỗi: Giá trị phải lớn hơn 0. Vui lòng nhập lại.\n");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ.\n");
            }
        }
    }

    public static int nhapSoNguyenKhongAm(String msg) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= 0) return value;
                System.out.println("Lỗi: Giá trị phải >= 0. Vui lòng nhập lại.\n");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên hợp lệ.\n");
            }
        }
    }

    public static long nhapSoLong(String msg) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số hợp lệ.\n");
            }
        }
    }

    public static double nhapSoThucDuong(String msg) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim().replace(',', '.');
            try {
                double value = Double.parseDouble(input);
                if (value > 0) return value;
                System.out.println("Lỗi: Giá trị phải > 0. Vui lòng nhập lại.\n");
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số thực hợp lệ.\n");
            }
        }
    }

    public static String nhapChuoi(String msg) {
        while (true) {
            System.out.print(msg);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Lỗi: Không được để trống. Vui lòng nhập lại.\n");
        }
    }

    public static boolean nhapYesNo(String msg) {
        while (true) {
            System.out.print(msg + " (Y/N): ");
            String s = scanner.nextLine().trim().toUpperCase();
            if (s.equals("Y") || s.equals("YES")) return true;
            if (s.equals("N") || s.equals("NO")) return false;
            System.out.println("Lỗi: Vui lòng nhập Y hoặc N.\n");
        }
    }
}
