package Dao;

import ConnectDB.database;
import Entity.KhachHang;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class KhachHangDao {

    public List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT * FROM KhachHang";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                KhachHang kh = new KhachHang();

                kh.setMaKH(rs.getString("MaKH"));
                kh.setHoTen(rs.getString("HoTen"));
                kh.setSdt(rs.getString("SDT"));
                kh.setGioiTinh(rs.getInt("GioiTinh"));
                kh.setCccd(rs.getString("CCCD"));

                list.add(kh);
            }

            System.out.println("Load KH: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}