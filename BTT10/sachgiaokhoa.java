package BTT10;

import java.util.Date;
import java.util.Scanner;

// Lớp Sách Giáo Khoa kế thừa từ lớp trừu tượng sach
public class sachgiaokhoa extends sach {
    private String tinhtrang;

    public sachgiaokhoa() {
    }

    public sachgiaokhoa(String masach, Date ngaynhap, double dongia, int soluong, String NXB, String tinhtrang) {
        super(masach, ngaynhap, dongia, soluong, NXB);
        this.tinhtrang = tinhtrang;
    }

    // Tính thành tiền sách giáo khoa
    @Override
    public double tinhThanhTien() {
        if (tinhtrang != null && tinhtrang.equalsIgnoreCase("moi")) {
            return soluong * dongia;
        } else {
            return soluong * dongia * 0.5;
        }
    }

    // Nhập thông tin sách giáo khoa
    @Override
    public void nhapthongtin(Scanner scanner) {
        super.nhapthongtin(scanner);
        System.out.print("Nhap tinh trang (moi/cu): ");
        this.tinhtrang = scanner.nextLine().trim();
    }

    // Xuất thông tin sách giáo khoa
    @Override
    public void inthongtin() {
        super.inthongtin();
        System.out.println("Tinh trang: " + tinhtrang);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
