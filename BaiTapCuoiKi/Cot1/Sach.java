package BaiTapCuoiKi.Cot1;

import java.time.*;
import java.util.*;

public class Sach {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private double donGia;
    private int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String tacGia, int namXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan > 0 && namXuatBan <= namHienTai) {
            this.namXuatBan = namXuatBan;
        } else {
            System.out.println("Nam xuat ban khong hop le");
        }
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia > 0) {
            this.donGia = donGia;
        } else {
            System.out.println("Don gia phai lon hon 0");
        }
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong >= 0) {
            this.soLuong = soLuong;
        } else {
            System.out.println("So luong khong duoc am");
        }
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        this.maSach = sc.nextLine().trim();
        System.out.print("Nhap ten sach: ");
        this.tenSach = sc.nextLine().trim();
        System.out.print("Nhap tac gia: ");
        this.tacGia = sc.nextLine().trim();
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine().trim()));
        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine().trim()));
    }

    public double tinhThanhTien() {
        return donGia * soLuong;
    }

    public void hienThiThongTin() {
        System.out.println("Ma sach      : " + maSach);
        System.out.println("Ten sach     : " + tenSach);
        System.out.println("Tac gia      : " + tacGia);
        System.out.println("Nam xuat ban : " + namXuatBan);
        System.out.println("Don gia      : " + donGia);
        System.out.println("So luong     : " + soLuong);
        System.out.println("Thanh tien   : " + tinhThanhTien());
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        return "Ma: " + maSach + " | Ten: " + tenSach + " | Tac gia: " + tacGia
                + " | Nam XB: " + namXuatBan + " | Don gia: " + donGia
                + " | SL: " + soLuong + " | Thanh tien: " + tinhThanhTien();
    }
}
