package chuong2.bai_9;

public class SVLT extends SinhVien {

    public SVLT() {
        super();
    }

    public SVLT(String maSV, String hoSV, String tenSV, String ngaysinh, String gioitinh, String manganh, int tuoi) {
        super(maSV, hoSV, tenSV, ngaysinh, gioitinh, manganh, tuoi);
    }

    public SVLT(SVLT s) {
        super(s);
    }

    @Override
    public void nhap() {
        System.out.println("--- Nhap thong tin Sinh vien Lien thong ---");
        super.nhap();
    }

    @Override
    public void xuat() {
        // You can add an indicator if you want, for now reuse the same format
        super.xuat();
    }
}
