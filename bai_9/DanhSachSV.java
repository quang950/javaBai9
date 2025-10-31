package chuong2.bai_9;

import java.util.Arrays;
import java.util.Scanner;

public class DanhSachSV {
    private SinhVien[] ds;
    private int siSo;

    public boolean maSVDuyNhat(String ma){
        for (int i = 0;i<siSo;i++){
            if(ds[i].getMaSV().equalsIgnoreCase(ma))
                return true;
        }
        return false;
    }
    
    public DanhSachSV() {
        ds = new SinhVien[0];
        siSo = 0;
    }
    
    public DanhSachSV(int soLuongToiDa) {
        ds = new SinhVien[soLuongToiDa];
        siSo = 0;
    }
    
    public DanhSachSV(DanhSachSV dssv) {
        this.ds = new SinhVien[dssv.ds.length];
        this.siSo = dssv.siSo;
        for (int i = 0; i < dssv.siSo; i++) {
            this.ds[i] = new SinhVien(dssv.ds[i]);
        }
    }

    public void nhapDanhSachSinhVien() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so luong sinh vien: ");
        int soLuong = sc.nextInt();
        sc.nextLine();
        System.out.println();
        ds = new SinhVien[soLuong];
        for (int i = 0; i < soLuong; i++) {
            System.out.println("Nhap thong tin sinh vien thu " + (i + 1) + ":");
            ds[i] = new SinhVien();
            ds[i].nhap();
            siSo++;
        }
    }

    public void themSV() {
        siSo = ds.length;
        ds = Arrays.copyOf(ds, siSo + 1);
        ds[siSo] = new SinhVien();
        ds[siSo].nhap();
        siSo++;
    }

    public void themSV(SinhVien sv) {
        int n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = sv;
        siSo++;
    }

    public void inDanhSach() {
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-20s %-20s %-20s %-20s %-20s\n", "Ma SV", "Ho SV", "Ten SV", "Ngay sinh", "Gioi tinh", "Ma nganh", "Tuoi");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < siSo; i++) {
            ds[i].xuat();
        }
        System.out.println("------------------------------------------------------------------------------------------------------------------------------");
        System.out.println("So luong sinh vien: " + siSo);
    }
    
    public void xoaSinhVien(String maSV) {
        boolean found = false;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getMaSV().equals(maSV)) {
                for (int j = i; j < siSo - 1; j++) {
                    ds[j] = ds[j + 1];
                }
                ds[siSo - 1] = null;
                siSo--;
                found = true;
                System.out.println("Da xoa sinh vien co ma: " + maSV);
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay sinh vien co ma: " + maSV);
        }
    }

    public void timKiemTheoTen(String ten) {
        System.out.println();
        System.out.println("Ket qua tim kiem:");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-20s %-20s %-20s %-20s %-20s\n", "Ma SV", "Ho SV", "Ten SV", "Ngay sinh", "Gioi tinh", "Ma nganh", "Tuoi");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        boolean found = false;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getTenSV().equals(ten)) {
                ds[i].xuat();
                System.out.println("------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay sinh vien co ten chua: " + ten);
        }
    }

    public void timKiemTheoHo(String ho) {
        System.out.println();
        System.out.println("Ket qua tim kiem:");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-20s %-20s %-20s %-20s %-20s\n", "Ma SV", "Ho SV", "Ten SV", "Ngay sinh", "Gioi tinh", "Ma nganh", "Tuoi");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        boolean found = false;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getHoSV().contains(ho)) {
                ds[i].xuat();
                System.out.println("------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay sinh vien co ho chua: " + ho);
        }
    }

    public void timKiemTheoMa(String maSV) {
        System.out.println();
        System.out.println("Ket qua tim kiem:");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-20s %-20s %-20s %-20s %-20s\n", "Ma SV", "Ho SV", "Ten SV", "Ngay sinh", "Gioi tinh", "Ma nganh", "Tuoi");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------");
        boolean found = false;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getMaSV().equals(maSV)) {
                ds[i].xuat();
                System.out.println("------------------------------------------------------------------------------------------------------------------------------");
                System.out.println();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay sinh vien co ma: " + maSV);
        }
    }

    public void thongKeTheoGioiTinh() {
    int countNam = 0;
    int countNu = 0;
    
    for (int i = 0; i < siSo; i++) {
        if (ds[i] != null && ds[i].getGioiTinh() != null) {
            String gioiTinh = ds[i].getGioiTinh().trim();
            
            if (gioiTinh.equalsIgnoreCase("Nam")) {  
                countNam++;
            } else if (gioiTinh.equalsIgnoreCase("Nữ") || gioiTinh.equalsIgnoreCase("Nu")) {  
                countNu++;
            }
        }
    }
    
    //thống kê nam
    System.out.println("So luong sinh vien Nam: " + countNam);
    System.out.println("Cac sinh vien nam: ");
    for (int i = 0; i < siSo; i++) {
        if (ds[i] != null && ds[i].getGioiTinh() != null) {
            String gioiTinh = ds[i].getGioiTinh().trim();
            if (gioiTinh.equalsIgnoreCase("Nam")) {  
                System.out.println(ds[i].getTenSV());
            }
        }
    }
    
    System.out.println("-----------------");
    
    //thống kê nữ
    System.out.println("So luong sinh vien Nu: " + countNu);
    System.out.println("Cac sinh vien nu: ");
    for (int i = 0; i < siSo; i++) {
        if (ds[i] != null && ds[i].getGioiTinh() != null) {
            String gioiTinh = ds[i].getGioiTinh().trim();
            if (gioiTinh.equalsIgnoreCase("Nữ") || gioiTinh.equalsIgnoreCase("Nu")) {
                System.out.println(ds[i].getTenSV());
            }
        }
    }
}

    public void thongKeTheoTuoi() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap tuoi can thong ke: ");
        int age = sc.nextInt();
        int count = 0;
        System.out.print ("Cac sinh vien co tuoi la " + age + ":");
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getTuoi() == age) {
                System.out.println(ds[i].getTenSV());
                count++;
            }
        }
        System.out.println("So luong: " + count);
    }

    public void suaThongTin(String maSV) {
        Scanner sc = new Scanner(System.in);
        boolean found = false;
        System.out.print("Nhap ma so SV can sua: ");
        maSV = sc.nextLine();
        System.out.println("Nhap thong tin cua SV can sua (MaSV/ Ho/ Ten/ Ngay sinh/ Gioi tinh/ Ma nganh/ Tuoi): ");
        String thongtin = sc.nextLine();
        switch (thongtin) {
            case "MaSV":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap ma SV moi: ");
                        String newMaSV = sc.nextLine();
                        ds[i].setMaSV(newMaSV);
                        found = true;
                        System.out.println("Da sua ma cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Ho":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap ho moi: ");
                        String hoSV = sc.nextLine();
                        ds[i].setHoSV(hoSV);
                        found = true;
                        System.out.println("Da sua ho cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Ten":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap ten moi: ");
                        String tenSV = sc.nextLine();
                        ds[i].setTenSV(tenSV);
                        found = true;
                        System.out.println("Da sua ten cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Ngay sinh":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap ngay sinh moi: ");
                        String ngaysinh = sc.nextLine();
                        ds[i].setNgaySinh(ngaysinh);
                        found = true;
                        System.out.println("Da sua ngay sinh cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Gioi tinh":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap gioi tinh moi: ");
                        String gioitinh = sc.nextLine();
                        ds[i].setGioiTinh(gioitinh);
                        found = true;
                        System.out.println("Da sua gioi tinh cua sinh vien co ma: " + maSV);
                    }	
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Ma nganh":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap ma nganh moi: ");
                        String manganh = sc.nextLine();
                        ds[i].setMaNganh(manganh);
                        found = true;
                        System.out.println("Da sua ma nganh cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
            case "Tuoi":
                for (int i = 0; i < siSo; i++) {
                    if (ds[i].getMaSV().equals(maSV)) {
                        System.out.print("Nhap tuoi moi: ");
                        int tuoi = sc.nextInt();
                        ds[i].setTuoi(tuoi);
                        found = true;
                        System.out.println("Da sua tuoi cua sinh vien co ma: " + maSV);
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Khong tim thay sinh vien co ma: " + maSV);
                }
                break;
        }
    }

    // Trả về số lượng sinh viên nam
    public int getSoLuongNam() {
        int countNam = 0;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getGioiTinh().equals("Nam")) {
                countNam++;
            }
        }
        return countNam;
    }

    // Trả về số lượng sinh viên nữ
    public int getSoLuongNu() {
        int countNu = 0;
        for (int i = 0; i < siSo; i++) {
            if (ds[i].getGioiTinh().equals("Nu")) {
                countNu++;
            }
        }
        return countNu;
    }

    // Nhap sinh vien dau tien: chon 1 = chinh quy, 2 = lien thong
    public void NhapSinhVienDauTien() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Chon loai sinh vien de nhap: 1 = Chinh quy, 2 = Lien thong");
        System.out.print("Lua chon (1/2): ");
        int choice = 0;
        try {
            choice = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Lua chon khong hop le.");
            return;
        }

        SinhVien sv = null;
        switch (choice) {
            case 1:
                sv = new SVCQ();
                sv.nhap();
                break;
            case 2:
                sv = new SVLT();
                sv.nhap();
                break;
            default:
                System.out.println("Lua chon khong hop le. Vui long chon 1 hoac 2.");
                return;
        }

        // add to danh sach
        themSV(sv);
        System.out.println("Da them sinh vien moi vao danh sach.");
    }
}