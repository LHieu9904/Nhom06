package GUI;

import Dao.NhanVienDao;
import Entity.ChucVu;
import Entity.NhanVien;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;

public class NhanVienUI extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField txtMa, txtTen, txtCCCD, txtSDT, txtNgaySinh;
    private JComboBox<String> cbGioiTinh, cbTrangThai, cbChucVu;

    public NhanVienUI() {

        setLayout(new BorderLayout());
        setBackground(new Color(245,245,245));

        JLabel title = new JLabel("QUẢN LÝ NHÂN VIÊN", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        // ===== FORM =====
        JPanel form = new JPanel(new GridLayout(4,4,30,20));
        form.setBorder(BorderFactory.createEmptyBorder(20,40,10,40));
        form.setMaximumSize(new Dimension(1200, 300));

        txtMa = new JTextField();
        txtTen = new JTextField();
        txtCCCD = new JTextField();
        txtSDT = new JTextField();
        txtNgaySinh = new JTextField();

        cbGioiTinh = new JComboBox<>(new String[]{"Nam","Nữ"});
        cbTrangThai = new JComboBox<>(new String[]{"Đang làm việc","Nghỉ"});
        cbChucVu = new JComboBox<>(new String[]{"Quản Lý","Lễ Tân"});

        Font inputFont = new Font("Segoe UI", Font.PLAIN, 14);

        txtMa.setFont(inputFont);
        txtTen.setFont(inputFont);
        txtCCCD.setFont(inputFont);
        txtSDT.setFont(inputFont);
        txtNgaySinh.setFont(inputFont);

        cbGioiTinh.setFont(inputFont);
        cbTrangThai.setFont(inputFont);
        cbChucVu.setFont(inputFont);

        form.add(label("Mã NV")); form.add(txtMa);
        form.add(label("Họ tên")); form.add(txtTen);

        form.add(label("Giới tính")); form.add(cbGioiTinh);
        form.add(label("Ngày sinh (dd/MM/yyyy)")); form.add(txtNgaySinh);

        form.add(label("CCCD")); form.add(txtCCCD);
        form.add(label("SĐT")); form.add(txtSDT);

        form.add(label("Chức vụ")); form.add(cbChucVu);
        form.add(label("Trạng thái")); form.add(cbTrangThai);

        // ===== BUTTON =====
        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245,245,245));

        JButton btnAdd = new JButton("Thêm");
        JButton btnUpdate = new JButton("Sửa");
        JButton btnDelete = new JButton("Xóa");
        JButton btnReload = new JButton("Reload");

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnReload);

        // ===== TABLE =====
        model = new DefaultTableModel(
                new String[]{"Mã NV","Tên","Giới tính","Ngày sinh","CCCD","SĐT","Chức vụ","Trạng thái"},0
        );

        table = new JTable(model);
        table.setRowHeight(22);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JScrollPane scroll = new JScrollPane(table);

        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBorder(BorderFactory.createEmptyBorder(20,40,20,40));
        tableWrapper.setMaximumSize(new Dimension(1200, 300));
        tableWrapper.add(scroll, BorderLayout.CENTER);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(245,245,245));

        form.setAlignmentX(Component.CENTER_ALIGNMENT);
        tableWrapper.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(form);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(btnPanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(tableWrapper);

        JScrollPane mainScroll = new JScrollPane(mainPanel);
        mainScroll.setBorder(null);

        // ===== ADD =====
        add(title, BorderLayout.NORTH);
        add(mainScroll, BorderLayout.CENTER);

        loadData();

        // ===== ACTION =====
        btnAdd.addActionListener(e -> {
            if (new NhanVienDao().insertNhanVien(getFormData())) {
                JOptionPane.showMessageDialog(this,"Thêm thành công");
                loadData();
            }
        });

        btnUpdate.addActionListener(e -> {
            if (new NhanVienDao().updateNhanVien(getFormData())) {
                JOptionPane.showMessageDialog(this,"Sửa thành công");
                loadData();
            }
        });

        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;

            String ma = model.getValueAt(row,0).toString();

            if (new NhanVienDao().deleteNhanVien(ma)) {
                JOptionPane.showMessageDialog(this,"Xóa thành công");
                loadData();
            }
        });

        btnReload.addActionListener(e -> loadData());

        table.getSelectionModel().addListSelectionListener(e -> fillForm());
    }

    private JLabel label(String text){
        JLabel lb = new JLabel(text);
        lb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return lb;
    }

    private void loadData() {
        model.setRowCount(0);

        List<NhanVien> list = new NhanVienDao().getAllNhanVien();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for (NhanVien nv : list) {
            model.addRow(new Object[]{
                    nv.getMaNV(),
                    nv.getHoTen(),
                    nv.getGioiTinh() == 1 ? "Nam" : "Nữ",
                    sdf.format(nv.getNgaySinh()),
                    nv.getCccd(),
                    nv.getSdt(),
                    nv.getChucVu().getTenChucVu(),
                    nv.getTrangThaiLamViec()
            });
        }
    }

    private NhanVien getFormData() {
        NhanVien nv = new NhanVien();

        nv.setMaNV(txtMa.getText());
        nv.setHoTen(txtTen.getText());
        nv.setGioiTinh(cbGioiTinh.getSelectedItem().equals("Nam") ? 1 : 0);

        try {
            java.util.Date utilDate = new SimpleDateFormat("dd/MM/yyyy").parse(txtNgaySinh.getText());
            nv.setNgaySinh(new Date(utilDate.getTime()));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Sai định dạng ngày!");
        }

        nv.setCccd(txtCCCD.getText());
        nv.setSdt(txtSDT.getText());

        ChucVu cv = new ChucVu();
        cv.setMaChucVu(cbChucVu.getSelectedItem().equals("Quản Lý") ? "CV01" : "CV02");

        nv.setChucVu(cv);
        nv.setTrangThaiLamViec(cbTrangThai.getSelectedItem().toString());

        return nv;
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        txtMa.setText(model.getValueAt(row,0).toString());
        txtTen.setText(model.getValueAt(row,1).toString());
        cbGioiTinh.setSelectedItem(model.getValueAt(row,2).toString());
        txtNgaySinh.setText(model.getValueAt(row,3).toString());
        txtCCCD.setText(model.getValueAt(row,4).toString());
        txtSDT.setText(model.getValueAt(row,5).toString());
        cbChucVu.setSelectedItem(model.getValueAt(row,6).toString());
        cbTrangThai.setSelectedItem(model.getValueAt(row,7).toString());
    }
}
