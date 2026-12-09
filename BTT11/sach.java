package BTT11;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

// Lớp trừu tượng Sach hiện thực interface IThanhtien
public abstract class sach implements IThanhtien {
    protected String masach;
    protected Date ngaynhap;
    protected double dongia;
    protected int soluong;
    protected String NXB;

    public sach() {
    }

    public sach(String masach, Date ngaynhap, double dongia, int soluong, String NXB) {
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.dongia = dongia;
        this.soluong = soluong;
        this.NXB = NXB;
    }

    public String getMasach() {
        return masach;
    }

    public double getDongia() {
        return dongia;
    }

    public int getSoluong() {
        return soluong;
    }

    public String getNXB() {
        return NXB;
    }

    @Override
    public abstract double tinhThanhTien();

    // Nhập thông tin sách
    public void nhapthongtin(Scanner scanner) {
        System.out.print("Nhap ma sach: ");
        this.masach = scanner.nextLine().trim();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            this.ngaynhap = sdf.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Ngay sai dinh dang, lay ngay hom nay lam mac dinh");
            this.ngaynhap = new Date();
        }

        System.out.print("Nhap don gia: ");
        this.dongia = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhap so luong: ");
        this.soluong = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap NXB: ");
        this.NXB = scanner.nextLine().trim();
    }

    // Xuất thông tin sách
    public void inthongtin() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ma sach: " + masach);
        System.out.println("Ngay nhap: " + (ngaynhap != null ? sdf.format(ngaynhap) : "N/A"));
        System.out.println("Don gia: " + dongia);
        System.out.println("So luong: " + soluong);
        System.out.println("NXB: " + NXB);
    }
}
