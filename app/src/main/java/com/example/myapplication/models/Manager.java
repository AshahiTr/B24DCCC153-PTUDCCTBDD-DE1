package com.example.myapplication.models;

public class Manager extends Employee {
    private double phuCapChucVu;

    public Manager(String maNV, String hoTen, double luongCoBan, double phuCapChucVu) {
        super(maNV, hoTen, luongCoBan);
        setPhuCapChucVu(phuCapChucVu);
    }

    public double getPhuCapChucVu() { return phuCapChucVu; }

    public void setPhuCapChucVu(double phuCapChucVu) {
        if (phuCapChucVu >= 0) this.phuCapChucVu = phuCapChucVu;
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() + phuCapChucVu;
    }

    @Override
    public String getLoaiNhanVien() {
        return "Giám đốc";
    }

    @Override
    public String getExtraInfo() {
        return "Phụ cấp chức vụ: " + String.format("%,.0f", phuCapChucVu) + " VNĐ";
    }
}
