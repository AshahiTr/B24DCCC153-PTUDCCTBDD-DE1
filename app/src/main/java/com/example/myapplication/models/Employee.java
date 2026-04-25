package com.example.myapplication.models;

public abstract class Employee {
    private String maNV;
    private String hoTen;
    private double luongCoBan;

    public Employee(String maNV, String hoTen, double luongCoBan) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        this.luongCoBan = luongCoBan;
    }

    // Getters
    public String getMaNV() { return maNV; }
    public String getHoTen() { return hoTen; }
    public double getLuongCoBan() { return luongCoBan; }

    // Setters with validation
    public void setMaNV(String maNV) {
        if (maNV != null && !maNV.isEmpty()) this.maNV = maNV;
    }

    public void setHoTen(String hoTen) {
        if (hoTen != null && !hoTen.isEmpty()) this.hoTen = hoTen;
    }

    public void setLuongCoBan(double luongCoBan) {
        if (luongCoBan > 0) this.luongCoBan = luongCoBan;
    }

    // Abstract methods
    public abstract double tinhLuong();
    public abstract String getLoaiNhanVien();
    public abstract String getExtraInfo();
}
