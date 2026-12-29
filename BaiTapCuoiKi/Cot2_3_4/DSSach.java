package BaiTapCuoiKi.Cot2_3_4;

import java.io.*;
import java.text.*;
import java.util.*;

public class DSSach {
    public static final String FILE_NAME = "SACH.TXT";
    private ArrayList<Sach> ds = new ArrayList<>();

    public boolean kiemTraTrungMa(String ma) {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) {
                return true;
            }
        }
        return false;
    }

    // 1. Them sach moi (1: SGK, 2: STK)
    public void themSach(Scanner sc, int loai) throws DuLieuKhongHopLeException {
        System.out.print("Nhap so luong sach can them: ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            throw new DuLieuKhongHopLeException("So luong phai la so nguyen");
        }
        if (n <= 0) {
            throw new DuLieuKhongHopLeException("So luong phai lon hon 0");
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap sach thu " + (i + 1) + ":");
            Sach s = (loai == 1) ? new SachGiaoKhoa() : new SachThamKhao();
            s.nhapThongTin(sc);
            if (kiemTraTrungMa(s.getMaSach())) {
                throw new DuLieuKhongHopLeException("Ma sach da ton tai: " + s.getMaSach());
            }
            ds.add(s);
        }
        System.out.println("Da them " + n + " sach");
    }

    // 2. Hien thi danh sach
    public void hienThiDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong");
            return;
        }
        System.out.println("\n--- DANH SACH SACH ---");
        for (Sach s : ds) {
            System.out.println(s.toString());
        }
    }

    // 3. Tim kiem theo ma sach
    public Sach timKiemTheoMa(String ma) throws KhongTimThaySachException {
        for (Sach s : ds) {
            if (s.getMaSach().equalsIgnoreCase(ma.trim())) {
                return s;
            }
        }
        throw new KhongTimThaySachException("Khong tim thay sach co ma: " + ma);
    }

    // 4. Xoa theo ma sach
    public void xoaTheoMa(String ma) throws KhongTimThaySachException {
        Sach s = timKiemTheoMa(ma);
        ds.remove(s);
        System.out.println("Da xoa sach co ma: " + ma);
    }

    // 5. Cap nhat theo ma sach
    public void capNhatTheoMa(String ma, Scanner sc)
            throws KhongTimThaySachException, DuLieuKhongHopLeException {
        Sach s = timKiemTheoMa(ma);
        System.out.println("Thong tin hien tai:");
        s.hienThiThongTin();
        System.out.println("Nhap thong tin moi:");
        s.nhapThongTin(sc);
        System.out.println("Da cap nhat xong");
    }

    // 6. Thong ke theo loai va tong tien
    public void thongKe() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach dang trong");
            return;
        }

        int slSGK = 0, slSTK = 0, demSTK = 0;
        double tienSGK = 0, tienSTK = 0, tongDonGiaSTK = 0;

        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa) {
                slSGK += s.getSoLuong();
                tienSGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                slSTK += s.getSoLuong();
                tienSTK += s.tinhThanhTien();
                tongDonGiaSTK += s.getDonGia();
                demSTK++;
            }
        }

        System.out.println("\n--- THONG KE ---");
        System.out.println("Sach giao khoa - Tong SL: " + slSGK + " | Tong tien: " + tienSGK);
        System.out.println("Sach tham khao - Tong SL: " + slSTK + " | Tong tien: " + tienSTK);
        if (demSTK > 0) {
            System.out.println("TBC don gia sach tham khao: " + (tongDonGiaSTK / demSTK));
        }
        System.out.println("Tong thanh tien tat ca sach: " + (tienSGK + tienSTK));
    }

    // 7. Xuat sach giao khoa theo NXB
    public void xuatSGKTheoNXB(String nxb) throws KhongTimThaySachException {
        boolean timThay = false;
        System.out.println("\n--- SACH GIAO KHOA NXB " + nxb + " ---");
        for (Sach s : ds) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                s.hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) {
            throw new KhongTimThaySachException("Khong tim thay sach giao khoa cua NXB: " + nxb);
        }
    }

    private File layFile(String tenFile) {
        File dir = new File("BaiTapCuoiKi/Cot2_3_4");
        if (dir.isDirectory()) {
            return new File(dir, tenFile);
        }
        dir = new File("Cot2_3_4");
        if (dir.isDirectory()) {
            return new File(dir, tenFile);
        }
        return new File(tenFile);
    }

    // 8. Ghi file SACH.TXT bang FileWriter + BufferedWriter
    public void ghiFile(String tenFile) throws IOException {
        File file = layFile(tenFile);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (Sach s : ds) {
                String dong = "";
                if (s instanceof SachGiaoKhoa) {
                    SachGiaoKhoa sgk = (SachGiaoKhoa) s;
                    dong = "SGK|" + sgk.getMaSach() + "|" + sgk.getTenSach() + "|"
                            + sgk.getNhaXuatBan() + "|" + sgk.getNamXuatBan() + "|"
                            + sgk.getNgayNhapString() + "|" + sgk.getDonGia() + "|"
                            + sgk.getSoLuong() + "|" + sgk.getTinhTrang();
                } else if (s instanceof SachThamKhao) {
                    SachThamKhao stk = (SachThamKhao) s;
                    dong = "STK|" + stk.getMaSach() + "|" + stk.getTenSach() + "|"
                            + stk.getNhaXuatBan() + "|" + stk.getNamXuatBan() + "|"
                            + stk.getNgayNhapString() + "|" + stk.getDonGia() + "|"
                            + stk.getSoLuong() + "|" + stk.getThue();
                }
                bw.write(dong);
                bw.newLine();
            }
        }
        System.out.println("Da ghi file thanh cong: " + file.getPath());
    }

    // 9. Doc file SACH.TXT bang FileReader + BufferedReader va kiem tra du lieu
    public void docFile(String tenFile) throws IOException {
        File file = layFile(tenFile);
        if (!file.exists()) {
            throw new IOException("Khong tim thay file " + file.getPath());
        }

        ArrayList<Sach> dsTam = new ArrayList<>();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int dong = 0;
            while ((line = br.readLine()) != null) {
                dong++;
                if (line.trim().isEmpty()) {
                    continue;
                }
                try {
                    String[] p = line.split("\\|");
                    if (p.length != 9) {
                        throw new DuLieuKhongHopLeException("Sai so cot du lieu");
                    }
                    String loai = p[0].trim();
                    String ma = p[1].trim();
                    String ten = p[2].trim();
                    String nxb = p[3].trim();
                    int namXB = Integer.parseInt(p[4].trim());
                    Date ngayNhap = sdf.parse(p[5].trim());
                    double donGia = Double.parseDouble(p[6].trim());
                    int soLuong = Integer.parseInt(p[7].trim());

                    if (loai.equalsIgnoreCase("SGK")) {
                        dsTam.add(new SachGiaoKhoa(ma, ten, nxb, namXB, ngayNhap, donGia, soLuong, p[8].trim()));
                    } else if (loai.equalsIgnoreCase("STK")) {
                        double thue = Double.parseDouble(p[8].trim());
                        dsTam.add(new SachThamKhao(ma, ten, nxb, namXB, ngayNhap, donGia, soLuong, thue));
                    } else {
                        throw new DuLieuKhongHopLeException("Loai sach khong hop le");
                    }
                } catch (Exception e) {
                    System.out.println("Bo qua dong " + dong + ": " + e.getMessage());
                }
            }
        }

        ds = dsTam;
        System.out.println("Da doc " + ds.size() + " sach tu file");
    }
}
