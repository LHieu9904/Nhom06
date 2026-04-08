package GUI;

import Dao.TaiKhoanDao;
import Entity.TaiKhoan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TaiKhoanUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JComboBox<String> cbRole, cbTrangThai;

    public TaiKhoanUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel("QUẢN LÝ TÀI KHOẢN", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(2,4,30,20));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,10,40));

        txtUser = new JTextField();
        txtPass = new JPasswordField();

        cbRole = new JComboBox<>(new String[]{
                "Quản Lý",
                "Lễ Tân"
        });

        cbTrangThai = new JComboBox<>(new String[]{
                "Đang sử dụng",
                "Khóa"
        });

        Font f = new Font("Segoe UI", Font.PLAIN, 14);

        txtUser.setFont(f);
        txtPass.setFont(f);
        cbRole.setFont(f);
        cbTrangThai.setFont(f);

        form.add(label("Tên đăng nhập")); form.add(txtUser);
        form.add(label("Mật khẩu")); form.add(txtPass);

        form.add(label("Quyền")); form.add(cbRole);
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
                new String[]{"Tên đăng nhập","Mật khẩu","Quyền","Trạng thái"},0
        );

        table = new JTable(model);
        table.setRowHeight(22);

        // 🔥 EVENT CLICK TABLE (THÊM MÀ KHÔNG PHÁ CODE CŨ)
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromTable();
            }
        });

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

        loadData();
    }

    private void fillFormFromTable() {

        int row = table.getSelectedRow();
        if (row == -1) return;

        txtUser.setText(model.getValueAt(row, 0).toString());
        txtPass.setText(model.getValueAt(row, 1).toString());

        String role = model.getValueAt(row, 2).toString();
        cbRole.setSelectedItem(role);

        String trangThai = model.getValueAt(row, 3).toString();
        cbTrangThai.setSelectedItem(trangThai);
    }

    private JLabel label(String t){
        JLabel lb = new JLabel(t);
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lb;
    }

    private void loadData() {
        model.setRowCount(0);

        TaiKhoanDao dao = new TaiKhoanDao();
        List<TaiKhoan> list = dao.getAll();

        for (TaiKhoan tk : list) {
            model.addRow(new Object[]{
                    tk.getTenDangNhap(),
                    tk.getMatKhau(),
                    tk.getMaQuyen(),
                    tk.getTrangThai()
            });
        }
    }
}
