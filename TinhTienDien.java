public class TinhTienDien {
    public static long tinhTienDien(double soKwh) {
        long tongTien = 0;

        if (soKwh < 0) {
            System.out.println("Số kWh không hợp lệ, phải là một số không âm.");
            return 0;
        }
        if (soKwh > 0) {
            double kwhBac1 = Math.min(soKwh, 50);
            tongTien += kwhBac1 * 1900;
        }
        if (soKwh > 50) {
            double kwhBac2 = Math.min(soKwh - 50, 50);
            tongTien += kwhBac2 * 2100;
        }
        if (soKwh > 100) {
            double kwhBac3 = soKwh - 100;
            tongTien += kwhBac3 * 2500;
        }

        return tongTien;
    }

    public static void main(String[] args) {
  
        double kwh1 = 45;
        System.out.println("Tiêu thụ " + kwh1 + " kWh. Số tiền phải trả: " + tinhTienDien(kwh1) + " VND");

        double kwh2 = 80;
        System.out.println("Tiêu thụ " + kwh2 + " kWh. Số tiền phải trả: " + tinhTienDien(kwh2) + " VND");

        double kwh3 = 150;
        System.out.println("Tiêu thụ " + kwh3 + " kWh. Số tiền phải trả: " + tinhTienDien(kwh3) + " VND");

        double kwh4 = 100;
        System.out.println("Tiêu thụ " + kwh4 + " kWh. Số tiền phải trả: " + tinhTienDien(kwh4) + " VND");

        double kwh5 = -10;
        System.out.println("Tiêu thụ " + kwh5 + " kWh. Số tiền phải trả: " + tinhTienDien(kwh5) + " VND");
    }
}