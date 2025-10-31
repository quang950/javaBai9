package chuong2.bai_9;

import java.util.Scanner;

public class QuanLyDSSV {
    private DanhSachSV dssv = new DanhSachSV();

    public void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap danh sach sinh vien ");
        dssv.nhapDanhSachSinhVien();
        while (true) {
            System.out.println("\n----- Quan Ly Danh Sach Sinh Vien -----");
            System.out.println("1. Them SV moi");
            System.out.println("2. Xem danh sach SV");
            System.out.println("3. Xoa SV theo ma");
            System.out.println("4. Tim kiem SV theo ten");
            System.out.println("5. Tim kiem SV theo ho");
            System.out.println("6. Tim kiem SV theo ma");
            System.out.println("7. Thong ke SV theo gioi tinh");
            System.out.println("8. Thong ke SV theo tuoi");
            System.out.println("9. Sua thong tin SV theo ma");
            System.out.println("10. Thoat");
            System.out.print("Chon: ");
            int chon = sc.nextInt();
            sc.nextLine();
            switch (chon) {
                case 1:
                    dssv.themSV();
                    break;
                case 2:
                    dssv.inDanhSach();
                    break;
                case 3:
                    System.out.print("Nhap ma SV can xoa: ");
                    String ma = sc.nextLine();
                    dssv.xoaSinhVien(ma);
                    break;
                case 4:
                    System.out.println();
                    System.out.print("Nhap ten SV can tim: ");
                    System.out.println();
                    String ten = sc.nextLine();
                    dssv.timKiemTheoTen(ten);
                    break;
                case 5:
                    System.out.println();
                    System.out.print("Nhap ho SV can tim: ");
                    System.out.println();
                    String ho = sc.nextLine();
                    dssv.timKiemTheoHo(ho);
                    break;
                case 6:
                    System.out.println();
                    System.out.println("Nhap ma SV can tim: ");
                    String msv = sc.nextLine();
                    dssv.timKiemTheoMa(msv);
                    break;
                case 7:
                    System.out.println();
                    dssv.thongKeTheoGioiTinh();
                    break;
                case 8:
                    System.out.println();
                    dssv.thongKeTheoTuoi();
                    break;
                case 9:
                    System.out.println();
                    System.out.println("Nhap ma SV can sua: ");
                    String maSV = sc.nextLine();
                    dssv.suaThongTin(maSV);
                    break;
                case 10:
                    return;
                default:
                    System.out.println("Lua chon khong hop le. Vui long nhap lai!");
            }
        }
    }
}