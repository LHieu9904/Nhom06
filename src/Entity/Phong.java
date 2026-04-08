package Entity;

public class Phong {

    private String maPhong;
    private String trangThai;
    private String tang;

    // Quan hệ
    private LoaiPhong loaiPhong;

    // ===== THÔNG TIN ĐANG THUÊ =====
    private String tenKhach;
    private String sdt;
    private String thoiGianNhan;

    // ===== CONSTRUCTOR =====
    public Phong() {}

    public Phong(String maPhong, String trangThai, String tang) {
        this.maPhong = maPhong;
        this.trangThai = trangThai;
        this.tang = tang;
    }

    // ===== GETTER SETTER =====

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getTang() {
        return tang;
    }

    public void setTang(String tang) {
        this.tang = tang;
    }

    public LoaiPhong getLoaiPhong() {
        return loaiPhong;
    }

    public void setLoaiPhong(LoaiPhong loaiPhong) {
        this.loaiPhong = loaiPhong;
    }

    public String getTenKhach() {
        return tenKhach;
    }

    public void setTenKhach(String tenKhach) {
        this.tenKhach = tenKhach;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getThoiGianNhan() {
        return thoiGianNhan;
    }

    public void setThoiGianNhan(String thoiGianNhan) {
        this.thoiGianNhan = thoiGianNhan;
    }
}