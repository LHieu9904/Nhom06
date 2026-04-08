package Entity;

import java.util.Objects;

public class ChucVu {

    private String maChucVu;
    private String tenChucVu;

    public ChucVu() {
    }

    public ChucVu(String maChucVu, String tenChucVu) {
        this.maChucVu = maChucVu;
        this.tenChucVu = tenChucVu;
    }

    public String getMaChucVu() {
        return maChucVu;
    }

    public void setMaChucVu(String maChucVu) {
        this.maChucVu = maChucVu;
    }

    public String getTenChucVu() {
        return tenChucVu;
    }

    public void setTenChucVu(String tenChucVu) {
        this.tenChucVu = tenChucVu;
    }

    @Override
    public int hashCode() {
        return Objects.hash(maChucVu);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof ChucVu)) return false;
        ChucVu other = (ChucVu) obj;
        return Objects.equals(this.maChucVu, other.maChucVu);
    }

    @Override
    public String toString() {
        return "ChucVu [maChucVu=" + maChucVu + ", tenChucVu=" + tenChucVu + "]";
    }
}