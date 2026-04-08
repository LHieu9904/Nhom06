package GUI;

import Dao.KhuyenMaiDao;
import Entity.KhuyenMai;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.util.List;

public class KhuyenMaiUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtMaKM, txtTenKM, txtPhanTram;
    private JComboBox<String> cbTrangThai;
    private JDateChooser dateBD, dateKT;

    public KhuyenMaiUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel("QUẢN LÝ KHUYẾN MÃI", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(3,4,30,20));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,10,40));

        txtMaKM = new JTextField();
        txtTenKM = new JTextField();
        txtPhanTram = new JTextField();

        cbTrangThai = new JComboBox<>(new String[]{
                "Đang áp dụng", "Ngưng áp dụng"
        });

        dateBD = new JDateChooser();
        dateKT = new JDateChooser();

        dateBD.setDateFormatString("yyyy-MM-dd");
        dateKT.setDateFormatString("yyyy-MM-dd");

        form.add(label("Mã KM")); form.add(txtMaKM);
        form.add(label("Tên KM")); form.add(txtTenKM);

        form.add(label("Phần trăm (%)")); form.add(txtPhanTram);
        form.add(label("Trạng thái")); form.add(cbTrangThai);

        form.add(label("Ngày bắt đầu")); form.add(dateBD);
        form.add(label("Ngày kết thúc")); form.add(dateKT);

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

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{
                        "Mã KM","Tên KM","% Giảm",
                        "Ngày BD","Ngày KT","Trạng thái"
                },0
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

        // ===== CLICK TABLE =====
        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int row = table.getSelectedRow();

                txtMaKM.setText(model.getValueAt(row, 0).toString());
                txtTenKM.setText(model.getValueAt(row, 1).toString());
                txtPhanTram.setText(model.getValueAt(row, 2).toString());

                cbTrangThai.setSelectedItem(model.getValueAt(row, 5).toString());

                dateBD.setDate(Date.valueOf(model.getValueAt(row, 3).toString()));
                dateKT.setDate(Date.valueOf(model.getValueAt(row, 4).toString()));
            }
        });

        // ===== BUTTON ACTION =====

        btnReload.addActionListener(e -> loadData());

        btnThem.addActionListener(e -> {
            KhuyenMai km = getFormData();
            if (km != null) {
                if (new KhuyenMaiDao().insert(km)) {
                    JOptionPane.showMessageDialog(this, "Thêm thành công!");
                    loadData();
                }
            }
        });

        btnSua.addActionListener(e -> {
            KhuyenMai km = getFormData();
            if (km != null) {
                if (new KhuyenMaiDao().update(km)) {
                    JOptionPane.showMessageDialog(this, "Cập nhật thành công!");
                    loadData();
                }
            }
        });

        btnXoa.addActionListener(e -> {
            String ma = txtMaKM.getText();

            if (JOptionPane.showConfirmDialog(this,
                    "Xóa khuyến mãi này?",
                    "Xác nhận",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {

                if (new KhuyenMaiDao().delete(ma)) {
                    JOptionPane.showMessageDialog(this, "Xóa thành công!");
                    loadData();
                }
            }
        });

        loadData();
    }

    private JLabel label(String t){
        JLabel lb = new JLabel(t);
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lb;
    }

    // ===== VALIDATE + LẤY DATA =====
    private KhuyenMai getFormData() {
        try {
            String ma = txtMaKM.getText().trim();
            String ten = txtTenKM.getText().trim();
            double pt = Double.parseDouble(txtPhanTram.getText());

            if (pt < 0 || pt > 100) {
                JOptionPane.showMessageDialog(this, "% phải từ 0 - 100");
                return null;
            }

            if (dateBD.getDate() == null || dateKT.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Chọn ngày!");
                return null;
            }

            Date bd = new Date(dateBD.getDate().getTime());
            Date kt = new Date(dateKT.getDate().getTime());

            if (kt.before(bd)) {
                JOptionPane.showMessageDialog(this, "Ngày kết thúc phải sau ngày bắt đầu!");
                return null;
            }

            String tt = cbTrangThai.getSelectedItem().toString();

            return new KhuyenMai(ma, ten, pt,
                    bd.toLocalDate(),
                    kt.toLocalDate(),
                    tt);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Dữ liệu không hợp lệ!");
            return null;
        }
    }

    // ===== LOAD DATA =====
    private void loadData() {
        model.setRowCount(0);

        List<KhuyenMai> list = new KhuyenMaiDao().getAll();

        for (KhuyenMai km : list) {
            model.addRow(new Object[]{
                    km.getMaKhuyenMai(),
                    km.getTenKhuyenMai(),
                    km.getPhanTramGiam(),
                    km.getNgayBatDau(),
                    km.getNgayKetThuc(),
                    km.getTrangThai()
            });
        }
    }
}