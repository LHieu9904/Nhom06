/*package GUI;

import Dao.LoaiPhongDao;
import Dao.PhongDao;
import Entity.LoaiPhong;
import Entity.Phong;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class HomeUI extends JPanel {

    private JPanel roomPanel;

    public HomeUI() {
        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        // ===== TITLE =====
        JLabel title = new JLabel("Trang Chủ", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(new EmptyBorder(10,0,10,0));

        // ===== SEARCH =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        topPanel.setBackground(new Color(245,245,245));

        JLabel lbSearch = new JLabel("Tìm theo số điện thoại");
        lbSearch.setFont(new Font("Segoe UI", Font.BOLD, 14));

        JTextField txtSearch = new JTextField(20);
        txtSearch.setPreferredSize(new Dimension(250, 35));

        JButton btnSearch = new JButton("🔍");
        btnSearch.setPreferredSize(new Dimension(50,35));

        topPanel.add(lbSearch);
        topPanel.add(txtSearch);
        topPanel.add(btnSearch);

        // ===== MAIN =====
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245,245,245));

        PhongDao phongDAO = new PhongDao();
        LoaiPhongDao loaiDAO = new LoaiPhongDao();

// ===== TRẠNG THÁI =====
        JComboBox<String> cbTrangThai = new JComboBox<>();
        cbTrangThai.addItem("Tất Cả");
        for (String s : phongDAO.getAllTrangThai()) {
            cbTrangThai.addItem(s);
        }

// ===== LOẠI PHÒNG =====
        JComboBox<String> cbLoai = new JComboBox<>();
        cbLoai.addItem("Tất Cả");
        for (LoaiPhong lp : loaiDAO.getAllLoaiPhong()) {
            cbLoai.addItem(lp.getTenLP());
        }

// ===== TẦNG =====
        JComboBox<String> cbTang = new JComboBox<>();
        cbTang.addItem("Tất Cả");
        for (String t : phongDAO.getAllTang()) {
            cbTang.addItem(t);
        }



        // ===== FILTER =====
        JPanel left = new JPanel();
        left.setPreferredSize(new Dimension(180,0));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(new Color(245,245,245));
        left.setBorder(new EmptyBorder(10,10,10,10));

        left.add(createFilter("Trạng Thái", cbTrangThai));
        left.add(Box.createVerticalStrut(10));

        left.add(createFilter("Loại Phòng", cbLoai));
        left.add(Box.createVerticalStrut(10));

        left.add(createFilter("Tầng", cbTang));

        // ===== ROOM LIST =====
        roomPanel = new JPanel(new GridLayout(0,3,15,15));
        roomPanel.setBorder(new EmptyBorder(10,10,10,10));
        roomPanel.setBackground(new Color(245,245,245));

        JScrollPane scroll = new JScrollPane(roomPanel);
        scroll.setBorder(null);

        main.add(left, BorderLayout.WEST);
        main.add(scroll, BorderLayout.CENTER);

        add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(245,245,245));

        centerPanel.add(topPanel, BorderLayout.NORTH);
        centerPanel.add(main, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        loadData();
    }

    // ================= LOAD DATA =================
    private void loadData() {
        PhongDao dao = new PhongDao();
        List<Phong> list = dao.getAllPhong();

        roomPanel.removeAll();

        for (Phong p : list) {
            if ("Đang thuê".equals(p.getTrangThai())) {
                roomPanel.add(createRoomBusy(p));
            } else {
                roomPanel.add(createRoom(p));
            }
        }

        roomPanel.revalidate();
        roomPanel.repaint();
    }

    // ================= FILTER =================
    private JPanel createFilter(String title, JComboBox<String> cb) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);

        p.setPreferredSize(new Dimension(140, 55));
        p.setMaximumSize(new Dimension(140, 55));

        p.setAlignmentX(Component.LEFT_ALIGNMENT);

        p.setBorder(BorderFactory.createLineBorder(new Color(200,200,200)));

        JLabel lb = new JLabel(title);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 12));

        cb.setPreferredSize(new Dimension(120, 25));

        JPanel box = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        box.setBackground(Color.WHITE);
        box.add(cb);

        p.add(lb, BorderLayout.NORTH);
        p.add(box, BorderLayout.CENTER);

        return p;
    }

    // ================= PHÒNG TRỐNG =================
    private JPanel createRoom(Phong p) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(220,220,220));
        card.setBorder(new EmptyBorder(10,10,10,10));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        top.add(new JLabel("Tầng " + p.getTang() + " - " + p.getMaPhong()), BorderLayout.WEST);
        top.add(new JLabel("Trống"), BorderLayout.EAST);

        JLabel center = new JLabel(p.getLoaiPhong().getTenLP(), JLabel.CENTER);

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        return card;
    }

    // ================= PHÒNG ĐANG THUÊ =================
    private JPanel createRoomBusy(Phong p) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255,120,120));
        card.setBorder(new EmptyBorder(10,10,10,10));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        top.add(new JLabel("Tầng " + p.getTang() + " - " + p.getMaPhong()), BorderLayout.WEST);
        top.add(new JLabel("Đang thuê"), BorderLayout.EAST);

        String info = "<html>"
                + p.getTenKhach() + "<br>"
                + p.getSdt() + "<br>"
                + p.getThoiGianNhan()
                + "</html>";

        JLabel lb = new JLabel(info);

        card.add(top, BorderLayout.NORTH);
        card.add(lb, BorderLayout.CENTER);

        return card;
    }


}*/