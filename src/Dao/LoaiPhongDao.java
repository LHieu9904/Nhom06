package Dao;

import ConnectDB.database;
import Entity.LoaiPhong;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LoaiPhongDao {

    public List<LoaiPhong> getAllLoaiPhong() {
        List<LoaiPhong> list = new ArrayList<>();

        try {
            database.getInstance().connect();
            Connection con = database.getInstance().getConnection();

            String sql = "SELECT * FROM LoaiPhong";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                LoaiPhong lp = new LoaiPhong();

                lp.setMaLP(rs.getString("MaLP"));
                lp.setTenLP(rs.getString("TenLP"));

                list.add(lp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}