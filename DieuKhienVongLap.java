import java.util.Scanner;

public class DieuKhienVongLap {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- NHẬP SỐ TRONG KHOẢNG [1, 10] ---");
        int soHopLe;
        do {
            System.out.print("Vui lòng nhập một số nguyên từ 1 đến 10: ");
            soHopLe = scanner.nextInt();

            if (soHopLe < 1 || soHopLe > 10) {
                System.out.println("-> Số không hợp lệ, vui lòng nhập lại!");
            }
        } while (soHopLe < 1 || soHopLe > 10);

        System.out.println("==> Cảm ơn! Bạn đã nhập số hợp lệ là: " + soHopLe);
        System.out.println("\n--------------------------------------------------\n");

        System.out.println("--- NHẬP LIÊN TỤC (Dừng khi gặp số âm) ---");


        while (true) {
            System.out.print("Nhập một số (số âm để dừng, số 0 để bỏ qua): ");
            int soBatKy = scanner.nextInt();

            if (soBatKy < 0) {
                System.out.println("-> Bạn đã nhập số âm. Vòng lặp kết thúc.");
                break;
            }

            if (soBatKy == 0) {
                System.out.println("-> Bạn đã nhập số 0. Bỏ qua lần lặp này.");
                continue;
            }

            System.out.println("    => Xử lý số bạn vừa nhập: " + soBatKy);
        }

        System.out.println("==> Chương trình đã kết thúc.");
        scanner.close(); // Đóng scanner
    }
}
