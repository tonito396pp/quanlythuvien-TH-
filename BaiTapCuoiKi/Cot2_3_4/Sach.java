package BaiTapCuoiKi.Cot2_3_4;

import java.text.*;
import java.time.*;
import java.util.*;

public abstract class Sach implements ITinhTien {
    protected String maSach;
    protected String tenSach;
    protected String nhaXuatBan;
    protected int namXuatBan;
    protected Date ngayNhap;
    protected double donGia;
    protected int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, int namXuatBan,
                Date ngayNhap, double donGia, int soLuong) throws DuLieuKhongHopLeException {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setNamXuatBan(namXuatBan);
        setNgayNhap(ngayNhap);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) throws DuLieuKhongHopLeException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ma sach khong duoc de trong");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) throws DuLieuKhongHopLeException {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Ten sach khong duoc de trong");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) throws DuLieuKhongHopLeException {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Nha xuat ban khong duoc de trong");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) throws DuLieuKhongHopLeException {
        int namHienTai = Year.now().getValue();
        if (namXuatBan <= 0 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException("Nam xuat ban khong hop le");
        }
        this.namXuatBan = namXuatBan;
    }

    public Date getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(Date ngayNhap) throws DuLieuKhongHopLeException {
        if (ngayNhap == null) {
            throw new DuLieuKhongHopLeException("Ngay nhap khong duoc de trong");
        }
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) throws DuLieuKhongHopLeException {
        if (donGia <= 0) {
            throw new DuLieuKhongHopLeException("Don gia phai lon hon 0");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) throws DuLieuKhongHopLeException {
        if (soLuong < 0) {
            throw new DuLieuKhongHopLeException("So luong khong duoc am");
        }
        this.soLuong = soLuong;
    }

    public void nhapThongTin(Scanner sc) throws DuLieuKhongHopLeException {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());

        System.out.print("Nhap ten sach: ");
        setTenSach(sc.nextLine());

        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());

        System.out.print("Nhap nam xuat ban: ");
        try {
            setNamXuatBan(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Nam xuat ban phai la so nguyen");
        }

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
        try {
            setNgayNhap(sdf.parse(sc.nextLine().trim()));
        } catch (ParseException e) {
            throw new DuLieuKhongHopLeException("Ngay nhap sai dinh dang dd/MM/yyyy");
        }

        System.out.print("Nhap don gia: ");
        try {
            setDonGia(Double.parseDouble(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("Don gia phai la so thuc");
        }

        System.out.print("Nhap so luong: ");
        try {
            setSoLuong(Integer.parseInt(sc.nextLine().trim()));
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("So luong phai la so nguyen");
        }
    }

    public String getNgayNhapString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return ngayNhap != null ? sdf.format(ngayNhap) : "";
    }

    public void hienThiThongTin() {
        System.out.println(this.toString());
    }

    @Override
    public abstract double tinhThanhTien();

    @Override
    public String toString() {
        return "Ma: " + maSach + " | Ten: " + tenSach + " | NXB: " + nhaXuatBan
                + " | Nam XB: " + namXuatBan + " | Ngay nhap: " + getNgayNhapString()
                + " | Don gia: " + donGia + " | SL: " + soLuong;
    }
}
