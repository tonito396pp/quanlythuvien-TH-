package BTT10;

import java.util.Date;
import java.util.Scanner;

// Lớp Sách Tham Khảo kế thừa từ lớp trừu tượng sach
public class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {
    }

    public sachthamkhao(String masach, Date ngaynhap, double dongia, int soluong, String NXB, double thue) {
        super(masach, ngaynhap, dongia, soluong, NXB);
        this.thue = thue;
    }

    // Tính thành tiền sách tham khảo
    @Override
    public double tinhThanhTien() {
        return soluong * dongia + thue;
    }

    // Nhập thông tin sách tham khảo
    @Override
    public void nhapthongtin(Scanner scanner) {
        super.nhapthongtin(scanner);
        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(scanner.nextLine());
    }

    // Xuất thông tin sách tham khảo
    @Override
    public void inthongtin() {
        super.inthongtin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + tinhThanhTien());
    }
}
