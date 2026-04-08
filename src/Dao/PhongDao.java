package Dao;

import ConnectDB.database;
import Entity.Phong;
import Entity.LoaiPhong;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PhongDao {

    public List<Phong> getAllPhong() {
        List<Phong> list = new ArrayList<>();

        try {
            // ===== KẾT NỐI =====
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            // ===== SQL =====
            String sql = """
                SELECT p.MaPhong, p.TrangThai, p.Tang,
                       lp.MaLP, lp.TenLP,
                       kh.HoTen, kh.SDT,
                       ctp.ThoiGianNhan
                FROM Phong p
                JOIN LoaiPhong lp ON p.MaLP = lp.MaLP

                LEFT JOIN ChiTietHoaDonPhong ctp 
                    ON p.MaPhong = ctp.MaPhong
                    AND ctp.TrangThaiSuDung = N'Đang thuê'

                LEFT JOIN PhieuDatPhong pdp 
                    ON ctp.MaPhieuDatPhong = pdp.MaPhieuDatPhong

                LEFT JOIN KhachHang kh 
                    ON pdp.MaKH = kh.MaKH
            """;

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            // ===== ĐỌC DATA =====
            while (rs.next()) {

                // ===== PHÒNG =====
                Phong p = new Phong();
                p.setMaPhong(rs.getString("MaPhong"));
                p.setTrangThai(rs.getString("TrangThai"));
                p.setTang(rs.getString("Tang"));

                // ===== LOẠI PHÒNG =====
                LoaiPhong lp = new LoaiPhong();
                lp.setMaLP(rs.getString("MaLP"));
                lp.setTenLP(rs.getString("TenLP"));

                p.setLoaiPhong(lp);

                // ===== KHÁCH (nếu có) =====
                p.setTenKhach(rs.getString("HoTen"));
                p.setSdt(rs.getString("SDT"));

                if (rs.getTimestamp("ThoiGianNhan") != null) {
                    p.setThoiGianNhan(
                            rs.getTimestamp("ThoiGianNhan").toString()
                    );
                }

                list.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;


    }
    public List<String> getAllTang() {
        List<String> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT DISTINCT Tang FROM Phong";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("Tang"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public List<String> getAllTrangThai() {
        List<String> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT DISTINCT TrangThai FROM Phong";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(rs.getString("TrangThai"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}