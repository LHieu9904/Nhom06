package Dao;

import ConnectDB.database;
import Entity.NhanVien;
import Entity.ChucVu;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NhanVienDao {

    // ================= LOGIN =================
    public NhanVien dangNhap(String username, String password) {
        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT nv.*, cv.TenChucVu " +
                    "FROM TaiKhoan tk " +
                    "JOIN NhanVien nv ON tk.MaNV = nv.MaNV " +
                    "JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu " +
                    "WHERE tk.TenDangNhap = ? AND tk.MatKhau = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapNhanVien(rs);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // ================= GET ALL =================
    public List<NhanVien> getAllNhanVien() {
        List<NhanVien> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = """
                SELECT nv.*, cv.TenChucVu
                FROM NhanVien nv
                JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapNhanVien(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= INSERT =================
    public boolean insertNhanVien(NhanVien nv) {
        try {
            Connection con = database.getInstance().getConnection();

            String sql = """
                INSERT INTO NhanVien 
                (MaNV, HoTen, GioiTinh, NgaySinh, CCCD, SDT, MaChucVu, TrangThaiLamViec)
                VALUES (?,?,?,?,?,?,?,?)
            """;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoTen());
            ps.setInt(3, nv.getGioiTinh());
            ps.setDate(4, nv.getNgaySinh());
            ps.setString(5, nv.getCccd());
            ps.setString(6, nv.getSdt());
            ps.setString(7, nv.getChucVu().getMaChucVu());
            ps.setString(8, nv.getTrangThaiLamViec());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= UPDATE =================
    public boolean updateNhanVien(NhanVien nv) {
        try {
            Connection con = database.getInstance().getConnection();

            String sql = """
                UPDATE NhanVien
                SET HoTen=?, GioiTinh=?, NgaySinh=?, CCCD=?, SDT=?, MaChucVu=?, TrangThaiLamViec=?
                WHERE MaNV=?
            """;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nv.getHoTen());
            ps.setInt(2, nv.getGioiTinh());
            ps.setDate(3, nv.getNgaySinh());
            ps.setString(4, nv.getCccd());
            ps.setString(5, nv.getSdt());
            ps.setString(6, nv.getChucVu().getMaChucVu());
            ps.setString(7, nv.getTrangThaiLamViec());
            ps.setString(8, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DELETE =================
    public boolean deleteNhanVien(String maNV) {
        try {
            Connection con = database.getInstance().getConnection();

            String sql = "DELETE FROM NhanVien WHERE MaNV=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maNV);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= MAP =================
    private NhanVien mapNhanVien(ResultSet rs) throws Exception {

        ChucVu cv = new ChucVu();
        cv.setMaChucVu(rs.getString("MaChucVu"));
        cv.setTenChucVu(rs.getString("TenChucVu"));

        NhanVien nv = new NhanVien();
        nv.setMaNV(rs.getString("MaNV"));
        nv.setHoTen(rs.getString("HoTen"));
        nv.setGioiTinh(rs.getInt("GioiTinh"));
        nv.setNgaySinh(rs.getDate("NgaySinh"));
        nv.setCccd(rs.getString("CCCD"));
        nv.setSdt(rs.getString("SDT"));

        try {
            nv.setTrangThaiLamViec(rs.getString("TrangThaiLamViec"));
        } catch (Exception e) {
            nv.setTrangThaiLamViec("Đang làm việc"); // fallback nếu DB chưa có cột
        }

        nv.setChucVu(cv);

        return nv;
    }
}