package Entity;

import java.util.Objects;

public class TaiKhoan {

    private String maTaiKhoan;
    private String tenDangNhap;
    private String matKhau;
    private NhanVien nhanVien;   // ✅ FK -> Entity
    private String trangThai;
    private String maQuyen;

    public TaiKhoan() {
    }

    public TaiKhoan(
            String maTaiKhoan,
            String tenDangNhap,
            String matKhau,
            NhanVien nhanVien,
            String trangThai
    ) {
        this.maTaiKhoan = maTaiKhoan;
        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.nhanVien = nhanVien;
        this.trangThai = trangThai;
    }

    public String getMaTaiKhoan() {
        return maTaiKhoan;
    }

    public void setMaTaiKhoan(String maTaiKhoan) {
        this.maTaiKhoan = maTaiKhoan;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    // ✅ QUAN TRỌNG – dùng cho LoginUI
    public NhanVien getNhanVien() {
        return nhanVien;
    }

    public void setNhanVien(NhanVien nhanVien) {
        this.nhanVien = nhanVien;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getMaQuyen() {
        return maQuyen;
    }

    public void setMaQuyen(String maQuyen) {
        this.maQuyen = maQuyen;
    }

    @Override
    public int hashCode() {
        return Objects.hash(maTaiKhoan);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof TaiKhoan)) return false;
        TaiKhoan other = (TaiKhoan) obj;
        return Objects.equals(maTaiKhoan, other.maTaiKhoan);
    }

    @Override
    public String toString() {
        return "TaiKhoan [maTaiKhoan=" + maTaiKhoan
                + ", tenDangNhap=" + tenDangNhap
                + ", nhanVien=" + nhanVien
                + ", trangThai=" + trangThai + "]";
    }
}