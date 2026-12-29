package BaiTapCuoiKi.Cot2_3_4;

import java.io.*;
import java.util.*;

public class ThuVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();
        int chon = -1;

        do {
            System.out.println("\n===== QUAN LY THU VIEN =====");
            System.out.println("1. Them Sach Giao Khoa");
            System.out.println("2. Them Sach Tham Khao");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim kiem theo ma");
            System.out.println("5. Cap nhat theo ma");
            System.out.println("6. Xoa theo ma");
            System.out.println("7. Thong ke");
            System.out.println("8. Xuat SGK theo NXB");
            System.out.println("9. Ghi file " + DSSach.FILE_NAME);
            System.out.println("10. Doc file " + DSSach.FILE_NAME);
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0 den 10");
                continue;
            }

            try {
                switch (chon) {
                    case 1:
                        ds.themSach(sc, 1);
                        break;
                    case 2:
                        ds.themSach(sc, 2);
                        break;
                    case 3:
                        ds.hienThiDanhSach();
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can tim: ");
                        Sach kq = ds.timKiemTheoMa(sc.nextLine());
                        kq.hienThiThongTin();
                        break;
                    case 5:
                        System.out.print("Nhap ma sach can sua: ");
                        ds.capNhatTheoMa(sc.nextLine(), sc);
                        break;
                    case 6:
                        System.out.print("Nhap ma sach can xoa: ");
                        ds.xoaTheoMa(sc.nextLine());
                        break;
                    case 7:
                        ds.thongKe();
                        break;
                    case 8:
                        System.out.print("Nhap ten NXB: ");
                        ds.xuatSGKTheoNXB(sc.nextLine());
                        break;
                    case 9:
                        ds.ghiFile(DSSach.FILE_NAME);
                        break;
                    case 10:
                        ds.docFile(DSSach.FILE_NAME);
                        break;
                    case 0:
                        System.out.println("Thoat chuong trinh");
                        break;
                    default:
                        System.out.println("Chon sai, nhap lai tu 0 den 10");
                }
            } catch (DuLieuKhongHopLeException e) {
                System.out.println("Loi du lieu: " + e.getMessage());
            } catch (KhongTimThaySachException e) {
                System.out.println("Loi tim kiem: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Loi file: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }
}
