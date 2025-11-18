public class DemSoNguyenTo {

    public static boolean laSoNguyenTo(int number) {
        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void demBangVongLapFor() {
        System.out.println("--- Đếm số nguyên tố từ 1 đến 100 (dùng FOR) ---");
        int dem = 0; 

        for (int i = 1; i <= 100; i++) {
            if (laSoNguyenTo(i)) {
                System.out.print(i + " ");
                dem++; 
            }
        }

        System.out.println("\n\nTổng cộng có " + dem + " số nguyên tố từ 1 đến 100.");
    }

    public static void demBangVongLapWhile() {
        System.out.println("--- Đếm số nguyên tố từ 1 đến 100 (dùng WHILE) ---");
        int dem = 0;
        int soHienTai = 1; 

        while (soHienTai <= 100) {
            if (laSoNguyenTo(soHienTai)) {
                System.out.print(soHienTai + " ");
                dem++; 
            }
            soHienTai++;
        }
        System.out.println("\n\nTổng cộng có " + dem + " số nguyên tố từ 1 đến 100.");
    }

    public static void main(String[] args) {
        demBangVongLapFor();
        System.out.println("\n==================================================\n");
        demBangVongLapWhile();
    }
}
