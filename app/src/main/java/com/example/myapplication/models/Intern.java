package com.example.myapplication.models;

public class Intern extends Employee {
    private int soGioLamViec;

    public Intern(String maNV, String hoTen, double luongCoBan, int soGioLamViec) {
        super(maNV, hoTen, luongCoBan);
        setSoGioLamViec(soGioLamViec);
    }

    public int getSoGioLamViec() { return soGioLamViec; }

    public void setSoGioLamViec(int soGioLamViec) {
        if (soGioLamViec >= 0) this.soGioLamViec = soGioLamViec;
    }

    @Override
    public double tinhLuong() {
        return soGioLamViec * 30000;
    }

    @Override
    public String getLoaiNhanVien() {
        return "Thực tập sinh";
    }

    @Override
    public String getExtraInfo() {
        return "Số giờ làm việc: " + soGioLamViec + " giờ";
    }
}
