package BaiTapCuoiKi.Cot2_3_4;

import java.util.*;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        Date ngayNhap, double donGia, int soLuong, double thue)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, ngayNhap, donGia, soLuong);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) throws DuLieuKhongHopLeException {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thue khong duoc am");
        }
        this.thue = thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) throws DuLieuKhongHopLeException {
        super.nhapThongTin(sc);
        System.out.print("Nhap thue: ");
        try {
            setThue(Double.parseDouble(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Thue phai la so thuc");
        }
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia + thue;
    }

    @Override
    public String toString() {
        return "[Sach Tham Khao] " + super.toString()
                + " | Thue: " + thue + " | Thanh tien: " + tinhThanhTien();
    }
}
