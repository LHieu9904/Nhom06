package Dao;

import ConnectDB.database;
import Entity.KhuyenMai;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class KhuyenMaiDao {

    // ===== GET ALL =====
    public List<KhuyenMai> getAll() {
        List<KhuyenMai> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT * FROM KhuyenMai";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                KhuyenMai km = new KhuyenMai();

                km.setMaKhuyenMai(rs.getString("MaKhuyenMai"));
                km.setTenKhuyenMai(rs.getString("TenKhuyenMai"));
                km.setPhanTramGiam(rs.getDouble("PhanTramGiam"));

                km.setNgayBatDau(rs.getDate("NgayBatDau").toLocalDate());
                km.setNgayKetThuc(rs.getDate("NgayKetThuc").toLocalDate());

                km.setTrangThai(rs.getString("TrangThai"));

                list.add(km);
            }

            System.out.println("Load KM: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ===== INSERT =====
    public boolean insert(KhuyenMai km) {
        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "INSERT INTO KhuyenMai VALUES (?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, km.getMaKhuyenMai());
            ps.setString(2, km.getTenKhuyenMai());
            ps.setDouble(3, km.getPhanTramGiam());
            ps.setDate(4, java.sql.Date.valueOf(km.getNgayBatDau()));
            ps.setDate(5, java.sql.Date.valueOf(km.getNgayKetThuc()));
            ps.setString(6, km.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== UPDATE =====
    public boolean update(KhuyenMai km) {
        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "UPDATE KhuyenMai SET TenKhuyenMai=?, PhanTramGiam=?, NgayBatDau=?, NgayKetThuc=?, TrangThai=? WHERE MaKhuyenMai=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, km.getTenKhuyenMai());
            ps.setDouble(2, km.getPhanTramGiam());
            ps.setDate(3, java.sql.Date.valueOf(km.getNgayBatDau()));
            ps.setDate(4, java.sql.Date.valueOf(km.getNgayKetThuc()));
            ps.setString(5, km.getTrangThai());
            ps.setString(6, km.getMaKhuyenMai());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ===== DELETE =====
    public boolean delete(String maKM) {
        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "DELETE FROM KhuyenMai WHERE MaKhuyenMai=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maKM);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}