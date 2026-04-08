package GUI;

import Dao.KhachHangDao;
import Entity.KhachHang;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class KhachHangUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtMa, txtTen, txtSDT, txtCCCD;
    private JComboBox<String> cbGioiTinh;

    public KhachHangUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel("QUẢN LÝ KHÁCH HÀNG", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(3,4,30,20));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,10,40));

        txtMa = new JTextField();
        txtTen = new JTextField();
        txtSDT = new JTextField();
        txtCCCD = new JTextField();

        cbGioiTinh = new JComboBox<>(new String[]{"Nam","Nữ"});

        form.add(label("Mã KH")); form.add(txtMa);
        form.add(label("Tên KH")); form.add(txtTen);

        form.add(label("Giới tính")); form.add(cbGioiTinh);
        form.add(label("SĐT")); form.add(txtSDT);

        form.add(label("CCCD")); form.add(txtCCCD);

        // ===== BUTTON =====
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245,245,245));

        btnPanel.add(new JButton("Thêm"));
        btnPanel.add(new JButton("Sửa"));
        btnPanel.add(new JButton("Xóa"));
        btnPanel.add(new JButton("Reload"));

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Mã KH","Tên KH","Giới tính","SĐT","CCCD"},0
        );

        table = new JTable(model);
        table.setRowHeight(22);

        JScrollPane scroll = new JScrollPane(table);

        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        tableWrapper.add(scroll);

        // ===== MAIN =====
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(new Color(245,245,245));

        main.add(form);
        main.add(Box.createVerticalStrut(10));
        main.add(btnPanel);
        main.add(Box.createVerticalStrut(20));
        main.add(tableWrapper);

        add(title, BorderLayout.NORTH);
        add(main, BorderLayout.CENTER);

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                txtMa.setText(model.getValueAt(row, 0).toString());
                txtTen.setText(model.getValueAt(row, 1).toString());

                String gioiTinh = model.getValueAt(row, 2).toString();
                cbGioiTinh.setSelectedItem(gioiTinh);

                txtSDT.setText(model.getValueAt(row, 3).toString());
                txtCCCD.setText(model.getValueAt(row, 4).toString());
            }
        });

        loadData();
    }

    private JLabel label(String t){
        JLabel lb = new JLabel(t);
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lb;
    }

    private void loadData() {
        model.setRowCount(0);

        KhachHangDao dao = new KhachHangDao();
        List<KhachHang> list = dao.getAll();

        for (KhachHang kh : list) {
            model.addRow(new Object[]{
                    kh.getMaKH(),
                    kh.getHoTen(),
                    kh.getGioiTinh() == 1 ? "Nam" : "Nữ",
                    kh.getSdt(),
                    kh.getCccd()
            });
        }
    }
}
