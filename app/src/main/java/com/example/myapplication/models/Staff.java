package com.example.myapplication.models;

public class Staff extends Employee {
    private int soNgayCong;

    public Staff(String maNV, String hoTen, double luongCoBan, int soNgayCong) {
        super(maNV, hoTen, luongCoBan);
        setSoNgayCong(soNgayCong);
    }

    public int getSoNgayCong() { return soNgayCong; }

    public void setSoNgayCong(int soNgayCong) {
        if (soNgayCong >= 0 && soNgayCong <= 26) {
            this.soNgayCong = soNgayCong;
        }
    }

    @Override
    public double tinhLuong() {
        return getLuongCoBan() * soNgayCong / 26;
    }

    @Override
    public String getLoaiNhanVien() {
        return "Nhân viên";
    }

    @Override
    public String getExtraInfo() {
        return "Số ngày công: " + soNgayCong + " ngày";
    }
}
