package BaiTapCuoiKi.Cot1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Sach s1 = new Sach("S01", "Lap trinh Java co ban", "Nguyen Van A", 2024, 75000, 10);
        System.out.println("=== THONG TIN SACH 1  ===");
        s1.hienThiThongTin();

        Sach s2 = new Sach();
        s2.setMaSach("S02");
        s2.setTenSach("Cau truc du lieu va giai thuat");
        s2.setTacGia("Tran Thi B");
        s2.setNamXuatBan(2023);
        s2.setDonGia(90000);
        s2.setSoLuong(5);

        System.out.println("=== THONG TIN SACH 2 ===");
        s2.hienThiThongTin();
        System.out.println("Lay ten sach s2 : " + s2.getTenSach());

        Scanner sc = new Scanner(System.in);
        Sach s3 = new Sach();
        System.out.println("\n=== NHAP THONG TIN SACH 3  ===");
        s3.nhapThongTin(sc);
        System.out.println("\n=== THONG TIN SACH 3 VUA NHAP ===");
        s3.hienThiThongTin();
        sc.close();
    }
}
