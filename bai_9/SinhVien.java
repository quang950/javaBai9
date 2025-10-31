package chuong2.bai_9;
import java.util.Scanner;

public class SinhVien {
    private String maSV;
    private String hoSV;
    private String tenSV;
    private String ngaysinh;
    private String gioitinh;
    private String manganh;
    private int tuoi;

    public SinhVien() {
        maSV = "";
        hoSV = "";
        tenSV = "";
        ngaysinh = "";
        gioitinh = "";
        manganh = "";
        tuoi = 0;
    }

    public SinhVien(String maSV, String hoSV, String tenSV, String ngaysinh, String gioitinh, String manganh, int tuoi) {
        this.maSV = maSV;
        this.hoSV = hoSV;
        this.tenSV = tenSV;
        this.ngaysinh = ngaysinh;
        this.gioitinh = gioitinh;
        this.manganh = manganh;
        this.tuoi = tuoi;
        this.manganh = manganh;
    }

    public SinhVien(SinhVien s) {
        this.maSV = s.maSV;
        this.hoSV = s.hoSV;
        this.tenSV = s.tenSV;
        this.ngaysinh = s.ngaysinh;
        this.gioitinh = s.gioitinh;
        this.manganh = s.manganh;
        this.tuoi = s.tuoi;
    }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }
    public String getHoSV() { return hoSV; }
    public void setHoSV(String hoSV) { this.hoSV = hoSV; }
    public String getTenSV() { return tenSV; }
    public void setTenSV(String tenSV) { this.tenSV = tenSV; }
    public String getNgaySinh() { return ngaysinh; }
    public void setNgaySinh(String ngaysinh) { this.ngaysinh = ngaysinh; }
    public String getGioiTinh() { return gioitinh; }
    public void setGioiTinh(String gioitinh) { this.gioitinh = gioitinh; }
    public String getMaNganh() { return manganh; }
    public void setMaNganh(String manganh) { this.manganh = manganh; }
    public int getTuoi() { return tuoi; }
    public void setTuoi(int tuoi) { this.tuoi = tuoi; }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ma SV: ");
        maSV = sc.nextLine();
        System.out.print("Nhap ho SV: ");
        hoSV = sc.nextLine();
        System.out.print("Nhap ten SV: ");
        tenSV = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        ngaysinh = sc.nextLine();
        System.out.print("Nhap gioi tinh: ");
        gioitinh = sc.nextLine();
        System.out.print("Nhap ma nganh: ");
        manganh = sc.nextLine();
        System.out.print("Nhap tuoi: ");
        tuoi = sc.nextInt();
        System.out.println();
    }

    public void xuat() {
        System.out.printf("%-20s %-20s %-20s %-20s %-20s %-20s %-20s\n", maSV, hoSV, tenSV, ngaysinh, gioitinh, manganh, tuoi);
    }
}


