package Dao;

import ConnectDB.database;
import Entity.DichVu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DichVuDao {

    public List<DichVu> getAll() {
        List<DichVu> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT * FROM DichVu";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DichVu dv = new DichVu();

                dv.setMaDichVu(rs.getString("MaDichVu"));
                dv.setTenDichVu(rs.getString("TenDichVu"));
                dv.setDonGia(rs.getDouble("DonGia"));
                dv.setTrangThai(rs.getString("TrangThai"));

                list.add(dv);
            }

            System.out.println("Load DV: " + list.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}