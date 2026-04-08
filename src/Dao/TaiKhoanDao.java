package Dao;

import ConnectDB.database;
import Entity.TaiKhoan;
import Entity.NhanVien;
import Entity.ChucVu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TaiKhoanDao {


    public TaiKhoan dangNhap(String tenDangNhap, String matKhau) {

        TaiKhoan taiKhoan = null;

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = """
                SELECT 
                    tk.MaTaiKhoan,
                    tk.TenDangNhap,
                    tk.MatKhau,
                    tk.TrangThai,

                    nv.MaNV,
                    nv.HoTen,
                    nv.GioiTinh,
                    nv.NgaySinh,
                    nv.CCCD,
                    nv.SDT,
                    nv.TrangThaiLamViec,

                    cv.MaChucVu,
                    cv.TenChucVu

                FROM TaiKhoan tk
                JOIN NhanVien nv ON tk.MaNV = nv.MaNV
                JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu
                WHERE tk.TenDangNhap = ? 
                  AND tk.MatKhau = ?
                  AND tk.TrangThai = N'Đang sử dụng'
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, tenDangNhap);
            ps.setString(2, matKhau);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                // ----- Chức vụ -----
                ChucVu chucVu = new ChucVu(
                        rs.getString("MaChucVu"),
                        rs.getString("TenChucVu")
                );

                // ----- Nhân viên -----
                NhanVien nhanVien = new NhanVien(
                        rs.getString("MaNV"),
                        rs.getString("HoTen"),
                        rs.getInt("GioiTinh"),
                        rs.getDate("NgaySinh"),
                        rs.getString("CCCD"),
                        rs.getString("SDT"),
                        chucVu,
                        rs.getString("TrangThaiLamViec")
                );

                // ----- Tài khoản -----
                taiKhoan = new TaiKhoan(
                        rs.getString("MaTaiKhoan"),
                        rs.getString("TenDangNhap"),
                        rs.getString("MatKhau"),
                        nhanVien,
                        rs.getString("TrangThai")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return taiKhoan;
    }
    public List<TaiKhoan> getAll() {
        List<TaiKhoan> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = """
                SELECT tk.TenDangNhap, tk.MatKhau, tk.TrangThai,
                       cv.TenChucVu
                FROM TaiKhoan tk
                JOIN NhanVien nv ON tk.MaNV = nv.MaNV
                JOIN ChucVu cv ON nv.MaChucVu = cv.MaChucVu
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                TaiKhoan tk = new TaiKhoan();

                tk.setTenDangNhap(rs.getString("TenDangNhap"));
                tk.setMatKhau(rs.getString("MatKhau"));
                tk.setTrangThai(rs.getString("TrangThai"));

                tk.setMaQuyen(rs.getString("TenChucVu"));

                list.add(tk);
            }

            System.out.println("Load TK: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public boolean resetPassword(String username, String cccd, String newPass) {

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = """
            UPDATE TaiKhoan
            SET MatKhau = ?
            WHERE TenDangNhap = ?
              AND MaNV IN (
                  SELECT MaNV FROM NhanVien WHERE CCCD = ?
              )
        """;

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, newPass);
            ps.setString(2, username);
            ps.setString(3, cccd);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}