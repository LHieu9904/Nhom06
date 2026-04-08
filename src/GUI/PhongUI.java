package GUI;

import Dao.LoaiPhongDao;
import Dao.PhongDao;
import Entity.LoaiPhong;
import Entity.Phong;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class PhongUI extends JPanel {

    private JPanel roomPanel;

    private JTextField txtMaPhong, txtTang;
    private JComboBox<String> cbTrangThai, cbLoai;

    public PhongUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        // ===== TITLE =====
        JLabel title = new JLabel("QUẢN LÝ PHÒNG", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(new EmptyBorder(10,0,10,0));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(2,4,20,10));
        form.setBorder(new EmptyBorder(10,40,10,40));
        form.setPreferredSize(new Dimension(0, 100));

        txtMaPhong = new JTextField();
        txtTang = new JTextField();

        cbTrangThai = new JComboBox<>(new String[]{"Trống","Đang thuê"});
        cbLoai = new JComboBox<>();

        LoaiPhongDao loaiDAO = new LoaiPhongDao();
        for (LoaiPhong lp : loaiDAO.getAllLoaiPhong()) {
            cbLoai.addItem(lp.getTenLP());
        }

        form.add(label("Mã phòng")); form.add(txtMaPhong);
        form.add(label("Tầng")); form.add(txtTang);
        form.add(label("Trạng thái")); form.add(cbTrangThai);
        form.add(label("Loại phòng")); form.add(cbLoai);

        // ===== BUTTON =====
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245,245,245));

        JButton btnThem = new JButton("Thêm");
        JButton btnSua = new JButton("Sửa");
        JButton btnXoa = new JButton("Xóa");
        JButton btnReload = new JButton("Reload");

        btnPanel.add(btnThem);
        btnPanel.add(btnSua);
        btnPanel.add(btnXoa);
        btnPanel.add(btnReload);

        // ===== LEFT FILTER =====
        JPanel left = new JPanel();
        left.setPreferredSize(new Dimension(180,0));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(new Color(245,245,245));
        left.setBorder(new EmptyBorder(10,10,10,10));

        JComboBox<String> cbFilterTrangThai =
                new JComboBox<>(new String[]{"Tất cả","Trống","Đang thuê"});

        left.add(createFilter("Trạng thái", cbFilterTrangThai));

        // ===== ROOM PANEL =====
        roomPanel = new JPanel(new GridLayout(0,3,15,15));
        roomPanel.setBorder(new EmptyBorder(10,10,10,10));
        roomPanel.setBackground(new Color(245,245,245));

        JScrollPane scroll = new JScrollPane(roomPanel);
        scroll.setBorder(null);

        // ===== MAIN =====
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245,245,245));

        main.add(left, BorderLayout.WEST);
        main.add(scroll, BorderLayout.CENTER);

        // ===== TOP WRAPPER =====
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBackground(new Color(245,245,245));

        top.add(form);
        top.add(btnPanel);

        // ===== CENTER WRAPPER (FIX LỖI SIZE) =====
        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(new Color(245,245,245));

        centerWrapper.add(top, BorderLayout.NORTH);
        centerWrapper.add(main, BorderLayout.CENTER);

        add(title, BorderLayout.NORTH);
        add(centerWrapper, BorderLayout.CENTER);

        // ===== ACTION =====
        btnReload.addActionListener(e -> loadData());

        cbFilterTrangThai.addActionListener(e -> {
            loadData(cbFilterTrangThai.getSelectedItem().toString());
        });

        loadData();
    }

    // ================= LOAD =================
    private void loadData() {
        loadData("Tất cả");
    }

    private void loadData(String filter) {

        roomPanel.removeAll();

        PhongDao dao = new PhongDao();
        List<Phong> list = dao.getAllPhong();

        for (Phong p : list) {

            if (!filter.equals("Tất cả") && !p.getTrangThai().equals(filter)) {
                continue;
            }

            if ("Đang thuê".equals(p.getTrangThai())) {
                roomPanel.add(createRoomBusy(p));
            } else {
                roomPanel.add(createRoom(p));
            }
        }

        roomPanel.revalidate();
        roomPanel.repaint();
    }

    // ================= CARD TRỐNG =================
    private JPanel createRoom(Phong p) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220)),
                new EmptyBorder(10,10,10,10)
        ));

        JLabel top = new JLabel("Tầng " + p.getTang() + " - " + p.getMaPhong());
        top.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel center = new JLabel(p.getLoaiPhong().getTenLP(), JLabel.CENTER);
        center.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JLabel status = new JLabel("Trống", JLabel.RIGHT);
        status.setForeground(new Color(0,150,0));

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        card.add(status, BorderLayout.SOUTH);

        return card;
    }

    // ================= CARD BẬN =================
    private JPanel createRoomBusy(Phong p) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(255,230,230));

        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(255,120,120)),
                new EmptyBorder(10,10,10,10)
        ));

        JLabel top = new JLabel("Tầng " + p.getTang() + " - " + p.getMaPhong());
        top.setFont(new Font("Segoe UI", Font.BOLD, 13));

        String info = "<html>" +
                p.getTenKhach() + "<br>" +
                p.getSdt() +
                "</html>";

        JLabel center = new JLabel(info);

        JLabel status = new JLabel("Đang thuê", JLabel.RIGHT);
        status.setForeground(Color.RED);

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);
        card.add(status, BorderLayout.SOUTH);

        return card;
    }

    // ================= FILTER =================
    private JPanel createFilter(String title, JComboBox<String> cb) {

        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(Color.WHITE);

        p.setMaximumSize(new Dimension(160, 60));
        p.setBorder(BorderFactory.createLineBorder(new Color(220,220,220)));

        JLabel lb = new JLabel(title);
        lb.setFont(new Font("Segoe UI", Font.BOLD, 12));

        JPanel box = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        box.setBackground(Color.WHITE);
        box.add(cb);

        p.add(lb, BorderLayout.NORTH);
        p.add(box, BorderLayout.CENTER);

        return p;
    }

    private JLabel label(String t){
        JLabel lb = new JLabel(t);
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lb;
    }
}
