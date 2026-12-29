package BaiTapCuoiKi.Cot2_3_4;

import java.util.*;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                        Date ngayNhap, double donGia, int soLuong, String tinhTrang)
            throws DuLieuKhongHopLeException {
        super(maSach, tenSach, nhaXuatBan, namXuatBan, ngayNhap, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) throws DuLieuKhongHopLeException {
        if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Tinh trang khong duoc de trong");
        }
        String tt = tinhTrang.trim();
        if (tt.equalsIgnoreCase("moi")) {
            this.tinhTrang = "Moi";
        } else if (tt.equalsIgnoreCase("cu")) {
            this.tinhTrang = "Cu";
        } else {
            throw new DuLieuKhongHopLeException("Tinh trang chi duoc nhap Moi hoac Cu");
        }
    }

    @Override
    public void nhapThongTin(Scanner sc) throws DuLieuKhongHopLeException {
        super.nhapThongTin(sc);
        System.out.print("Nhap tinh trang (Moi/Cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        if (tinhTrang.equalsIgnoreCase("Moi")) {
            return soLuong * donGia;
        }
        return soLuong * donGia * 0.5;
    }

    @Override
    public String toString() {
        return "[Sach Giao Khoa] " + super.toString()
                + " | Tinh trang: " + tinhTrang + " | Thanh tien: " + tinhThanhTien();
    }
}
