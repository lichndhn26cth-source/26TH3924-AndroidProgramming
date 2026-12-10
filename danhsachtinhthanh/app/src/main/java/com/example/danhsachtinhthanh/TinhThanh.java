package com.example.danhsachtinhthanh;

public class TinhThanh {
    private int hinhAnh;
    private String tenTinh;
    private String moTa;

    public TinhThanh(int hinhAnh, String tenTinh, String moTa) {
        this.hinhAnh = hinhAnh;
        this.tenTinh = tenTinh;
        this.moTa = moTa;
    }

    public int getHinhAnh() { return hinhAnh; }
    public String getTenTinh() { return tenTinh; }
    public String getMoTa() { return moTa; }
}