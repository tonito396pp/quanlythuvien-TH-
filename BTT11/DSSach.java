package BTT11;

import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<sach> ds = new ArrayList<>();

    // Thêm mới sách theo loại (1: Sách giáo khoa, 2: Sách tham khảo)
    public void themSach(Scanner sc, int loai) {
        System.out.print("\nNhap so luong sach can them: ");
        int n = Integer.parseInt(sc.nextLine());
        if (n <= 0) {
            System.out.println("So luong phai lon hon 0!");
            return;
        }
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap sach thu " + (i + 1) + ":");
            sach s = (loai == 1) ? new sachgiaokhoa() : new sachthamkhao();
            s.nhapthongtin(sc);
            ds.add(s);
        }
        System.out.println("Da them thanh cong " + n + " sach!");
    }

    // Xuất toàn bộ danh sách sách
    public void xuatDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach sach dang trong!");
            return;
        }
        for (int i = 0; i < ds.size(); i++) {
            sach s = ds.get(i);
            String loai = (s instanceof sachgiaokhoa) ? "SACH GIAO KHOA" : "SACH THAM KHAO";
            System.out.println("\n--- Sach thu " + (i + 1) + " (" + loai + ") ---");
            s.inthongtin();
        }
    }

    // Xoá sách theo mã sách
    public void xoaTheoMa(String maSach) {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong, khong co gi de xoa!");
            return;
        }
        String ma = maSach.trim();
        boolean daXoa = false;
        for (int i = ds.size() - 1; i >= 0; i--) {
            if (ds.get(i).getMasach() != null && ds.get(i).getMasach().equalsIgnoreCase(ma)) {
                ds.remove(i);
                daXoa = true;
            }
        }
        if (daXoa) {
            System.out.println("Da xoa sach co ma: " + ma);
        } else {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    // Cập nhật thông tin sách theo mã sách
    public void capNhatTheoMa(String maSach, Scanner sc) {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong, khong co gi de cap nhat!");
            return;
        }
        String ma = maSach.trim();
        boolean timThay = false;
        for (sach s : ds) {
            if (s.getMasach() != null && s.getMasach().equalsIgnoreCase(ma)) {
                System.out.println("Thong tin hien tai:");
                s.inthongtin();
                System.out.println("Nhap thong tin moi:");
                s.nhapthongtin(sc);
                System.out.println("Da cap nhat thanh cong!");
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach co ma: " + ma);
        }
    }

    // Thống kê theo loại sách (Sách giáo khoa và Sách tham khảo)
    public void thongKeTheoLoai() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong, chua co du lieu thong ke!");
            return;
        }

        int soDauSachSGK = 0;
        int tongSL_SGK = 0;
        double tongTienSGK = 0;

        int soDauSachSTK = 0;
        int tongSL_STK = 0;
        double tongTienSTK = 0;
        double tongDonGiaSTK = 0;

        for (sach s : ds) {
            if (s instanceof sachgiaokhoa) {
                soDauSachSGK++;
                tongSL_SGK = tongSL_SGK + s.getSoluong();
                tongTienSGK = tongTienSGK + s.tinhThanhTien();
            } else if (s instanceof sachthamkhao) {
                soDauSachSTK++;
                tongSL_STK = tongSL_STK + s.getSoluong();
                tongTienSTK = tongTienSTK + s.tinhThanhTien();
                tongDonGiaSTK = tongDonGiaSTK + s.getDongia();
            }
        }
        System.out.println("\n===== THONG KE THEO LOAI SACH =====");
        System.out.println("1. SACH GIAO KHOA:");
        System.out.println("   - So dau sach     : " + soDauSachSGK);
        System.out.println("   - Tong so luong   : " + tongSL_SGK);
        System.out.printf("   - Tong thanh tien : %.0f\n", tongTienSGK);

        System.out.println("2. SACH THAM KHAO:");
        System.out.println("   - So dau sach     : " + soDauSachSTK);
        System.out.println("   - Tong so luong   : " + tongSL_STK);
        System.out.printf("   - Tong thanh tien : %.0f\n", tongTienSTK);
        if (soDauSachSTK > 0) {
            System.out.printf("   - TBC don gia     : %.0f\n", (tongDonGiaSTK / soDauSachSTK));
        }
    }

    // Xuất các sách giáo khoa của nhà xuất bản X
    public void xuatSGKTheoNXB(String nxbX) {
        boolean timThay = false;
        String nxb = nxbX.trim();
        System.out.println("\nCAC SACH GIAO KHOA CUA NXB '" + nxb + "':");
        for (sach s : ds) {
            if (s instanceof sachgiaokhoa && s.getNXB() != null && s.getNXB().equalsIgnoreCase(nxb)) {
                s.inthongtin();
                System.out.println();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa nao cua NXB: " + nxb);
        }
    }

    // tính thành tiền
    public void tongThanhTien() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong, chua co du lieu tinh thanh tien!");
            return;
        }
        double tongThanhTien = 0;
        for (sach s : ds) {
            tongThanhTien = tongThanhTien + s.tinhThanhTien();
        }
        System.out.println("\n===== TONG THANH TIEN CAC LOAI SACH =====");
        System.out.printf("Tong thanh tien: %.0f\n", tongThanhTien);

    }
}
