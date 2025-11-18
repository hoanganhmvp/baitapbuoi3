public class PhanHoiKhachHang {
    public static void xuLyPhanHoi(String mucDoHaiLong) {
        if (mucDoHaiLong == null) {
            System.out.println("Mức độ hài lòng không được để trống.");
            return;
        }
        switch (mucDoHaiLong) {
            case "Rất không hài lòng":
                System.out.println("Chúng tôi rất tiếc về trải nghiệm của bạn. Bộ phận chăm sóc khách hàng sẽ liên hệ với bạn ngay lập tức.");
                break;

            case "Không hài lòng":
                System.out.println("Cảm ơn bạn đã phản hồi. Chúng tôi sẽ xem xét vấn đề này để cải thiện dịch vụ.");
                break;

            case "Bình thường":
                System.out.println("Cảm ơn bạn. Chúng tôi luôn nỗ lực để mang đến trải nghiệm tốt hơn trong tương lai.");
                break;

            case "Hài lòng":
                System.out.println("Thật tuyệt khi biết bạn đã có một trải nghiệm tốt. Cảm ơn bạn!");
                break;

            case "Rất hài lòng":
                System.out.println("Wow! Cảm ơn bạn rất nhiều vì đã tin tưởng và ủng hộ chúng tôi!");
                break;

            default:
                System.out.println("Lựa chọn không hợp lệ. Vui lòng cung cấp một trong các mức độ hài lòng đã cho.");
                break;
        }
    }

    public static void main(String[] args) {
        System.out.println("--- Thử với 'Rất hài lòng' ---");
        xuLyPhanHoi("Rất hài lòng");

        System.out.println("\n--- Thử với 'Không hài lòng' ---");
        xuLyPhanHoi("Không hài lòng");

        System.out.println("\n--- Thử với 'Bình thường' ---");
        xuLyPhanHoi("Bình thường");

        System.out.println("\n--- Thử với một lựa chọn không hợp lệ ---");
        xuLyPhanHoi("Tạm được");

        System.out.println("\n--- Thử với giá trị null ---");
        xuLyPhanHoi(null);
    }
}
