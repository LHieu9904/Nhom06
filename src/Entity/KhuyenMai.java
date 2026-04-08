package Entity;

import java.time.LocalDate;

public class KhuyenMai {

    private String maKhuyenMai;
    private String tenKhuyenMai;
    private double phanTramGiam;
    private LocalDate ngayBatDau;
    private LocalDate ngayKetThuc;
    private String trangThai;

    // ===== CONSTRUCTOR RỖNG =====
    public KhuyenMai() {
    }

    // ===== CONSTRUCTOR ĐẦY ĐỦ =====
    public KhuyenMai(String maKhuyenMai, String tenKhuyenMai,
                     double phanTramGiam,
                     LocalDate ngayBatDau,
                     LocalDate ngayKetThuc,
                     String trangThai) {

        this.maKhuyenMai = maKhuyenMai;
        this.tenKhuyenMai = tenKhuyenMai;
        this.phanTramGiam = phanTramGiam;
        this.ngayBatDau = ngayBatDau;
        this.ngayKetThuc = ngayKetThuc;
        this.trangThai = trangThai;
    }

    // ===== GETTER / SETTER =====

    public String getMaKhuyenMai() {
        return maKhuyenMai;
    }

    public void setMaKhuyenMai(String maKhuyenMai) {
        this.maKhuyenMai = maKhuyenMai;
    }

    public String getTenKhuyenMai() {
        return tenKhuyenMai;
    }

    public void setTenKhuyenMai(String tenKhuyenMai) {
        this.tenKhuyenMai = tenKhuyenMai;
    }

    public double getPhanTramGiam() {
        return phanTramGiam;
    }

    public void setPhanTramGiam(double phanTramGiam) {
        this.phanTramGiam = phanTramGiam;
    }

    public LocalDate getNgayBatDau() {
        return ngayBatDau;
    }

    public void setNgayBatDau(LocalDate ngayBatDau) {
        this.ngayBatDau = ngayBatDau;
    }

    public LocalDate getNgayKetThuc() {
        return ngayKetThuc;
    }

    public void setNgayKetThuc(LocalDate ngayKetThuc) {
        this.ngayKetThuc = ngayKetThuc;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    // ===== toString (debug) =====
    @Override
    public String toString() {
        return "KhuyenMai{" +
                "ma='" + maKhuyenMai + '\'' +
                ", ten='" + tenKhuyenMai + '\'' +
                ", %=" + phanTramGiam +
                ", batDau=" + ngayBatDau +
                ", ketThuc=" + ngayKetThuc +
                ", trangThai='" + trangThai + '\'' +
                '}';
    }
}