package GUI;

import Dao.DichVuDao;
import Entity.DichVu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DichVuUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtMa, txtTen, txtGia;
    private JComboBox<String> cbTrangThai;

    public DichVuUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel("QUẢN LÝ DỊCH VỤ", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(2,4,30,20));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,10,40));

        txtMa = new JTextField();
        txtTen = new JTextField();
        txtGia = new JTextField();

        cbTrangThai = new JComboBox<>(new String[]{
                "Đang bán",
                "Ngưng"
        });

        form.add(label("Mã DV")); form.add(txtMa);
        form.add(label("Tên DV")); form.add(txtTen);

        form.add(label("Đơn giá")); form.add(txtGia);
        form.add(label("Trạng thái")); form.add(cbTrangThai);

        // ===== BUTTON =====
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245,245,245));

        btnPanel.add(new JButton("Thêm"));
        btnPanel.add(new JButton("Sửa"));
        btnPanel.add(new JButton("Xóa"));
        btnPanel.add(new JButton("Reload"));

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Mã DV","Tên DV","Đơn giá","Trạng thái"},0
        );

        table = new JTable(model);
        table.setRowHeight(22);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));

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

        // 🔥 EVENT CLICK TABLE
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                txtMa.setText(model.getValueAt(row, 0).toString());
                txtTen.setText(model.getValueAt(row, 1).toString());
                txtGia.setText(model.getValueAt(row, 2).toString());

                String trangThai = model.getValueAt(row, 3).toString();
                cbTrangThai.setSelectedItem(trangThai);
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

        DichVuDao dao = new DichVuDao();
        List<DichVu> list = dao.getAll();

        for (DichVu dv : list) {
            model.addRow(new Object[]{
                    dv.getMaDichVu(),
                    dv.getTenDichVu(),
                    dv.getDonGia(),
                    dv.getTrangThai()
            });
        }
    }
}
