package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class LichAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LichAdmin.class.getName());
    
    public LichAdmin() {
        initComponents();        
        cboki.setModel(new DefaultComboBoxModel<>(
        new String[]{"1","2","3","4","5","6","7","8"}
        ));
        cbothu.setModel(new DefaultComboBoxModel<>(
            new String[]{"2","3","4","5","6","7"}
        ));
        cbobuoi.setModel(new DefaultComboBoxModel<>(
            new String[]{"Sáng","Chiều"}
        ));
        loadLich();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField3 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblgv = new javax.swing.JTable();
        btnql = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtnganh = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtmon = new javax.swing.JTextField();
        txtgv = new javax.swing.JTextField();
        txtlop = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnsua = new javax.swing.JButton();
        btnxoa = new javax.swing.JButton();
        btnthem = new javax.swing.JButton();
        txtphong = new javax.swing.JTextField();
        cboki = new javax.swing.JComboBox<>();
        cbothu = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        cbobuoi = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        btntim = new javax.swing.JButton();

        jTextField3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblgv.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã", "Họ", "Tên", "Mã môn", "Giới tính", "Địa chỉ", "Sđt", "Email"
            }
        ));
        tblgv.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblgvMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblgv);

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Ngành:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Học kì:");

        txtnganh.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Mã GV:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Phòng:");

        txtmon.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        txtgv.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        txtlop.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Lớp:");

        btnsua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsua.setText("Sửa");
        btnsua.addActionListener(this::btnsuaActionPerformed);

        btnxoa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnxoa.setText("Xóa");
        btnxoa.addActionListener(this::btnxoaActionPerformed);

        btnthem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnthem.setText("Thêm");
        btnthem.addActionListener(this::btnthemActionPerformed);

        txtphong.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        cboki.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cboki.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8" }));

        cbothu.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cbothu.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2", "3", "4", "5", "6", "7" }));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel9.setText("Thứ:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel10.setText("Môn:");

        cbobuoi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cbobuoi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Sáng", "chiều" }));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setText("Buổi:");

        btntim.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btntim.setText("Tìm kiếm");
        btntim.addActionListener(this::btntimActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtlop))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtgv))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtphong))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel10)
                                .addGap(18, 18, 18)
                                .addComponent(txtmon))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtnganh))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cboki, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbothu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cbobuoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnthem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnxoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btntim)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnql)))
                .addContainerGap(28, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtnganh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(cboki, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(cbothu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(cbobuoi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtphong, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtgv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtlop, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btnql)
                    .addComponent(btntim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new MenuAdmin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
        int row = tblgv.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lịch cần xóa!");
            return;
        }
        int chon = JOptionPane.showConfirmDialog(
                this,
                "Bạn có chắc chắn muốn xóa lịch này?",
                "Xác nhận",
                JOptionPane.YES_NO_OPTION
        );
        if (chon != JOptionPane.YES_OPTION) {
            return;
        }
        String sql = "DELETE FROM Lich WHERE "
                + "MaMon=? AND MaNganh=? AND Phong=? "
                + "AND MaGV=? AND Lop=? AND HocKi=? AND Thu=? AND Buoi=?";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < 5; i++) {
                ps.setObject(i + 1, tblgv.getValueAt(row, i));
            }
            for (int i = 5; i < 8; i++) {
                ps.setObject(i + 1, tblgv.getValueAt(row, i));
            }
            int kq = ps.executeUpdate();
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Xóa thành công!");
                loadLich();
                xoaTrang();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy lịch!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void tblgvMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblgvMouseClicked
        int row = tblgv.getSelectedRow();
        if (row >= 0) {
            txtmon.setText(tblgv.getValueAt(row, 0).toString());
            txtnganh.setText(tblgv.getValueAt(row, 1).toString());
            txtphong.setText(tblgv.getValueAt(row, 2).toString());
            txtgv.setText(tblgv.getValueAt(row, 3).toString());
            txtlop.setText(tblgv.getValueAt(row, 4).toString());
            cboki.setSelectedItem(tblgv.getValueAt(row, 5).toString());
            cbothu.setSelectedItem(tblgv.getValueAt(row, 6).toString());
            cbobuoi.setSelectedItem(tblgv.getValueAt(row, 7).toString());
        }
    }//GEN-LAST:event_tblgvMouseClicked

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        int row = tblgv.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn lịch cần sửa!");
            return;
        }
        try {
            int nganh = Integer.parseInt(txtnganh.getText().trim());
            int mon = Integer.parseInt(txtmon.getText().trim());
            String phong = txtphong.getText().trim();
            int gv = Integer.parseInt(txtgv.getText().trim());
            String lop = txtlop.getText().trim();
            int ki = Integer.parseInt(cboki.getSelectedItem().toString());
            int thu = Integer.parseInt(cbothu.getSelectedItem().toString());
            String buoi = cbobuoi.getSelectedItem().toString();
            String sql = "UPDATE Lich SET "
                    + "MaMon=?, MaNganh=?, Phong=?, MaGV=?, Lop=? "
                    + "WHERE HocKi=? AND Thu=? AND Buoi=? "
                    + "AND MaMon=? AND MaNganh=? AND Phong=? AND MaGV=? AND Lop=?";
            try (Connection conn = KetNoi.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, mon);
                ps.setInt(2, nganh);
                ps.setString(3, phong);
                ps.setInt(4, gv);
                ps.setString(5, lop);
                ps.setObject(6, tblgv.getValueAt(row, 5));
                ps.setObject(7, tblgv.getValueAt(row, 6));
                ps.setObject(8, tblgv.getValueAt(row, 7));
                ps.setObject(9, tblgv.getValueAt(row, 0));
                ps.setObject(10, tblgv.getValueAt(row, 1));
                ps.setObject(11, tblgv.getValueAt(row, 2));
                ps.setObject(12, tblgv.getValueAt(row, 3));
                ps.setObject(13, tblgv.getValueAt(row, 4));
                int kq = ps.executeUpdate();
                if (kq > 0) {
                    JOptionPane.showMessageDialog(this, "Sửa lịch thành công!");
                    loadLich();
                    xoaTrang();
                } else {
                    JOptionPane.showMessageDialog(this, "Không tìm thấy lịch!");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void btnthemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthemActionPerformed
        try {
            int nganh = Integer.parseInt(txtnganh.getText().trim());
            int mon = Integer.parseInt(txtmon.getText().trim());
            String phong = txtphong.getText().trim();
            int gv = Integer.parseInt(txtgv.getText().trim());
            String lop = txtlop.getText().trim();
            int ki = Integer.parseInt(cboki.getSelectedItem().toString());
            int thu = Integer.parseInt(cbothu.getSelectedItem().toString());
            String buoi = cbobuoi.getSelectedItem().toString();
            String sql = "INSERT INTO Lich "
                    + "(MaMon, MaNganh, Phong, MaGV, Lop, HocKi, Thu, Buoi) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            try (Connection conn = KetNoi.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, mon);
                ps.setInt(2, nganh);
                ps.setString(3, phong);
                ps.setInt(4, gv);
                ps.setString(5, lop);
                ps.setInt(6, ki);
                ps.setInt(7, thu);
                ps.setString(8, buoi);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Thêm lịch thành công!");
                loadLich();
                xoaTrang();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnthemActionPerformed

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        DefaultTableModel model = (DefaultTableModel) tblgv.getModel();
        model.setRowCount(0);
        String sql = "SELECT * FROM Lich WHERE "
                + "CAST(MaNganh AS NVARCHAR) LIKE ? "
                + "AND CAST(MaMon AS NVARCHAR) LIKE ? "
                + "AND Phong LIKE ? "
                + "AND CAST(MaGV AS NVARCHAR) LIKE ? "
                + "AND Lop LIKE ? "
                + "AND CAST(HocKi AS NVARCHAR) LIKE ? "
                + "AND CAST(Thu AS NVARCHAR) LIKE ? "
                + "AND Buoi LIKE ?";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + txtnganh.getText().trim() + "%");
            ps.setString(2, "%" + txtmon.getText().trim() + "%");
            ps.setString(3, "%" + txtphong.getText().trim() + "%");
            ps.setString(4, "%" + txtgv.getText().trim() + "%");
            ps.setString(5, "%" + txtlop.getText().trim() + "%");
            ps.setString(6, "%" + cboki.getSelectedItem().toString() + "%");
            ps.setString(7, "%" + cbothu.getSelectedItem().toString() + "%");
            ps.setString(8, "%" + cbobuoi.getSelectedItem().toString() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getObject("MaMon"),
                    rs.getObject("MaNganh"),
                    rs.getObject("Phong"),
                    rs.getObject("MaGV"),
                    rs.getObject("Lop"),
                    rs.getObject("HocKi"),
                    rs.getObject("Thu"),
                    rs.getObject("Buoi")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btntimActionPerformed

    private void loadLich() {
        DefaultTableModel model = (DefaultTableModel) tblgv.getModel();
        model.setRowCount(0);
        String sql = "SELECT MaMon, MaNganh, Phong, MaGV, Lop, HocKi, Thu, Buoi FROM Lich";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("MaMon"),
                    rs.getInt("MaNganh"),
                    rs.getString("Phong"),
                    rs.getInt("MaGV"),
                    rs.getString("Lop"),
                    rs.getInt("HocKi"),
                    rs.getInt("Thu"),
                    rs.getString("Buoi")
                });
            }
            model.setColumnIdentifiers(new String[]{
                "Mã môn", "Mã ngành", "Phòng", "Mã GV",
                "Lớp", "Học kì", "Thứ", "Buổi"
            });
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void xoaTrang() {
        txtnganh.setText("");
        txtmon.setText("");
        txtphong.setText("");
        txtgv.setText("");
        txtlop.setText("");
        cboki.setSelectedIndex(0);
        cbothu.setSelectedIndex(0);
        cbobuoi.setSelectedIndex(0);
        tblgv.clearSelection();
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new LichAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxoa;
    private javax.swing.JComboBox<String> cbobuoi;
    private javax.swing.JComboBox<String> cboki;
    private javax.swing.JComboBox<String> cbothu;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTable tblgv;
    private javax.swing.JTextField txtgv;
    private javax.swing.JTextField txtlop;
    private javax.swing.JTextField txtmon;
    private javax.swing.JTextField txtnganh;
    private javax.swing.JTextField txtphong;
    // End of variables declaration//GEN-END:variables
}
