package BTT11;

import java.util.Scanner;

public class thuvien {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();

        int luaChon;
        do {
            System.out.println("\n========== QUAN LY THU VIEN ==========");
            System.out.println("1. Them moi Sach Giao Khoa");
            System.out.println("2. Them moi Sach Tham Khao");
            System.out.println("3. Xuat danh sach cac loai sach");
            System.out.println("4. Xoa sach theo ma");
            System.out.println("5. Cap nhat sach theo ma");
            System.out.println("6. Thong ke theo loai sach (Giao khoa va Tham khao)");
            System.out.println("7. Xuat cac sach giao khoa cua NXB X");
            System.out.println("8. Tong tien tat ca cac loai sach");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Chon (0-8): ");

            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {
                case 1:
                    dsSach.themSach(sc, 1);
                    break;
                case 2:
                    dsSach.themSach(sc, 2);
                    break;
                case 3:
                    dsSach.xuatDanhSach();
                    break;
                case 4:
                    System.out.print("Nhap ma sach can xoa: ");
                    dsSach.xoaTheoMa(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Nhap ma sach can cap nhat: ");
                    dsSach.capNhatTheoMa(sc.nextLine(), sc);
                    break;
                case 6:
                    dsSach.thongKeTheoLoai();
                    break;
                case 7:
                    System.out.print("Nhap ten Nha Xuat Ban X can tim: ");
                    dsSach.xuatSGKTheoNXB(sc.nextLine());
                    break;
                case 8:
                    dsSach.tongThanhTien();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    break;
                default:
                    System.out.println("Vui long chon tu 0 den 8");
            }
        } while (luaChon != 0);

        sc.close();
    }
}
