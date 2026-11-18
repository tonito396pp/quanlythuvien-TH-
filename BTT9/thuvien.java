package BTT9;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

// Xây dựng các lớp với chức năng thừa kế lớp Sách
class sach {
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

    // Nhập xuất danh sách các loại sách.
    public void nhapthongtin(Scanner scanner) {
        System.out.print("Nhap ma sach: ");
        this.masach = scanner.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            System.out.print("Nhap ngay nhap (dd/MM/yyyy): ");
            this.ngaynhap = sdf.parse(scanner.nextLine());
        } catch (Exception e) {
            System.out.println("Ngay sai dinh dang, lay ngay hom nay lam mac dinh!");
            this.ngaynhap = new Date();
        }

        System.out.print("Nhap don gia: ");
        this.dongia = Double.parseDouble(scanner.nextLine());

        System.out.print("Nhap so luong: ");
        this.soluong = Integer.parseInt(scanner.nextLine());

        System.out.print("Nhap NXB: ");
        this.NXB = scanner.nextLine();
    }

    public void inthongtin() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ma sach: " + masach);
        System.out.println("Ngay nhap: " + (ngaynhap != null ? sdf.format(ngaynhap) : "N/A"));
        System.out.println("Don gia: " + dongia);
        System.out.println("So luong: " + soluong);
        System.out.println("NXB: " + NXB);
    }
}

// Xây dựng các lớp với chức năng thừa kế lớp Sách
class sachgiaokhoa extends sach {
    private String tinhtrang;

    public sachgiaokhoa() {
    }

    public sachgiaokhoa(String masach, Date ngaynhap, double dongia, int soluong, String NXB, String tinhtrang) {
        super(masach, ngaynhap, dongia, soluong, NXB);
        this.tinhtrang = tinhtrang;
    }

    // Tính tổng thành tiền cho từng loại.
    public double thanhtien() {
        if (tinhtrang != null && tinhtrang.equalsIgnoreCase("moi"))
            return soluong * dongia;
        else
            return soluong * dongia * 0.5;
    }

    // Nhập xuất danh sách các loại sách.
    @Override
    public void nhapthongtin(Scanner scanner) {
        super.nhapthongtin(scanner);
        System.out.print("Nhap tinh trang (moi/cu): ");
        this.tinhtrang = scanner.nextLine().trim();
    }

    @Override
    public void inthongtin() {
        super.inthongtin();
        System.out.println("Tinh trang: " + tinhtrang);
        System.out.println("Thanh tien: " + thanhtien());
    }
}

// Xây dựng các lớp với chức năng thừa kế lớp Sách
class sachthamkhao extends sach {
    private double thue;

    public sachthamkhao() {
    }

    public sachthamkhao(String masach, Date ngaynhap, double dongia, int soluong, String NXB, double thue) {
        super(masach, ngaynhap, dongia, soluong, NXB);
        this.thue = thue;
    }

    // Tính tổng thành tiền cho từng loại.
    public double thanhtien() {
        return soluong * dongia + thue;
    }

    // Nhập xuất danh sách các loại sách.
    @Override
    public void nhapthongtin(Scanner scanner) {
        super.nhapthongtin(scanner);
        System.out.print("Nhap thue: ");
        this.thue = Double.parseDouble(scanner.nextLine());
    }

    @Override
    public void inthongtin() {
        super.inthongtin();
        System.out.println("Thue: " + thue);
        System.out.println("Thanh tien: " + thanhtien());
    }
}

public class thuvien {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<sachgiaokhoa> dsSGK = new ArrayList<>();
        ArrayList<sachthamkhao> dsSTK = new ArrayList<>();

        int luaChon;
        do {
            System.out.println("1. Nhap them Sach Giao Khoa");
            System.out.println("2. Nhap them Sach Tham Khao");
            System.out.println("3. Xuat danh sach cac loai sach");
            System.out.println("4. Tinh tong thanh tien cho tung loai sach");
            System.out.println("5. Tinh trung binh cong don gia cua sach tham khao");
            System.out.println("6. Xuat cac sach giao khoa cua nha xuat ban X");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("chon (0-6): ");

            luaChon = Integer.parseInt(sc.nextLine());

            switch (luaChon) {
                case 1:
                    System.out.print("\nNhap so luong sach giao khoa can them: ");
                    int slSGK = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < slSGK; i++) {
                        System.out.println("Nhap sach giao khoa thu " + (i + 1) + ":");
                        sachgiaokhoa sgk = new sachgiaokhoa();
                        sgk.nhapthongtin(sc);
                        dsSGK.add(sgk);
                    }
                    break;

                case 2:
                    System.out.print("\nNhap so luong sach tham khao can them: ");
                    int slSTK = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < slSTK; i++) {
                        System.out.println("Nhap sach tham khao thu " + (i + 1) + ":");
                        sachthamkhao stk = new sachthamkhao();
                        stk.nhapthongtin(sc);
                        dsSTK.add(stk);
                    }
                    break;

                case 3:
                    System.out.println("\nDANH SACH SACH GIAO KHOA");
                    if (dsSGK.isEmpty()) {
                        System.out.println("Chua co sach giao khoa nao!");
                    } else {
                        int sttSGK = 0;
                        for (sachgiaokhoa sgk : dsSGK) {
                            sttSGK++;
                            System.out.println("sach giao khoa thu " + sttSGK + " ");
                            sgk.inthongtin();
                            System.out.println("\n");
                        }
                    }

                    System.out.println("\nDANH SACH SACH THAM KHAO");
                    if (dsSTK.isEmpty()) {
                        System.out.println("Chua co sach tham khao nao!");
                    } else {
                        int sttSTK = 0;
                        for (sachthamkhao stk : dsSTK) {
                            sttSTK++;
                            System.out.println("sach tham khao thu " + sttSTK + " ");
                            stk.inthongtin();
                            System.out.println("\n");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\nTHANH TIEN TUNG MA SACH & TONG TIEN TUNG LOAI");

                    // Thành tiền từng cuốn và tổng tiền Sách Giáo Khoa
                    System.out.println("\n1. SACH GIAO KHOA");
                    double tongTienSGK = 0;
                    if (dsSGK.isEmpty())
                        System.out.println("Chua co sach giao khoa nao!");
                    else
                        for (sachgiaokhoa sgk : dsSGK) {
                            double tien = sgk.thanhtien();
                            System.out.println("+ Ma sach: " + sgk.masach + " Thanh tien: " + tien);
                            tongTienSGK = tongTienSGK + tien;
                        }
                    System.out.println("TONG THANH TIEN SACH GIAO KHOA: " + tongTienSGK);

                    // Thành tiền từng cuốn và tổng tiền Sách Tham Khảo
                    System.out.println("\n2. SACH THAM KHAO");
                    double tongTienSTK = 0;
                    if (dsSTK.isEmpty())
                        System.out.println("Chua co sach tham khao nao!");
                    else
                        for (sachthamkhao stk : dsSTK) {
                            double tien = stk.thanhtien();
                            System.out.println("+ Ma sach: " + stk.masach + " Thanh tien: " + tien);
                            tongTienSTK = tongTienSTK + tien;
                        }
                    System.out.println("TONG THANH TIEN SACH THAM KHAO: " + tongTienSTK);
                    break;
                // Tính trung bình cộng đơn giá của các sách tham khảo.
                case 5:
                    System.out.println("\nTRUNG BINH CONG DON GIA SACH THAM KHAO");
                    if (dsSTK.isEmpty())
                        System.out.println("Khong co sach tham khao nao de tinh trung binh cong!");
                    else {
                        double tongDonGiaSTK = 0;
                        for (sachthamkhao stk : dsSTK)
                            tongDonGiaSTK = tongDonGiaSTK + stk.dongia;
                        double tbc = tongDonGiaSTK / dsSTK.size();
                        System.out.println("Trung binh cong don gia cua sach tham khao la: " + tbc);
                    }
                    break;
                // Xuất ra các sách giáo khoa của nhà xuất bản X.
                case 6:
                    System.out.print("\nNhap ten Nha Xuat Ban X can tim: ");
                    String nxbX = sc.nextLine().trim();
                    System.out.println("\n CAC SACH GIAO KHOA CUA NXB '" + nxbX + "");
                    boolean timThay = false;
                    for (sachgiaokhoa sgk : dsSGK)
                        if (sgk.NXB != null && sgk.NXB.equalsIgnoreCase(nxbX)) {
                            sgk.inthongtin();
                            timThay = true;
                        }
                    if (!timThay)
                        System.out.println("Khong tim thay sach giao khoa nao cua NXB: " + nxbX);
                    break;

                case 0:
                    System.out.println("thoat chuong trinh");
                    break;
                default:
                    System.out.println("vui long chon tu 0 den 6!");
            }
        } while (luaChon != 0);

        sc.close();
    }
}
