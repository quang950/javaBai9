package chuong2.bai_9;
public class SVCQ extends SinhVien {

    public SVCQ() {
        super();
    }

    public SVCQ(String maSV, String hoSV, String tenSV, String ngaysinh, String gioitinh, String manganh, int tuoi) {
        super(maSV, hoSV, tenSV, ngaysinh, gioitinh, manganh, tuoi);
    }

    public SVCQ(SVCQ s) {
        super(s);
    }

    @Override
    public void nhap() {
        System.out.println("--- Nhap thong tin Sinh vien Chinh quy ---");
        super.nhap();
    }

    @Override
    public void xuat() {
        super.xuat();
    }
}
