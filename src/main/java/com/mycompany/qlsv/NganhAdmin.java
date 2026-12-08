package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class NganhAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(NganhAdmin.class.getName());
    
    public NganhAdmin() {
        initComponents();
        loadNganh();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField3 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblnganh = new javax.swing.JTable();
        btnql = new javax.swing.JButton();
        txtten = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtma = new javax.swing.JTextField();
        btnsua = new javax.swing.JButton();
        btnxoa = new javax.swing.JButton();
        btnthem = new javax.swing.JButton();
        btntim = new javax.swing.JButton();

        jTextField3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblnganh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã", "Họ", "Tên", "Mã môn", "Giới tính", "Địa chỉ", "Sđt", "Email"
            }
        ));
        tblnganh.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblnganhMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblnganh);

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        txtten.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Tên ngành:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Mã ngành:");

        txtma.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        btnsua.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsua.setText("Sửa");
        btnsua.addActionListener(this::btnsuaActionPerformed);

        btnxoa.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnxoa.setText("Xóa");
        btnxoa.addActionListener(this::btnxoaActionPerformed);

        btnthem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnthem.setText("Thêm");
        btnthem.addActionListener(this::btnthemActionPerformed);

        btntim.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btntim.setText("Tìm kiếm");
        btntim.addActionListener(this::btntimActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(14, 14, 14)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtten, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                            .addComponent(txtma)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(btnthem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnxoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btntim)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnql)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btntim)
                    .addComponent(btnql))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 435, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new MenuAdmin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        if (txtma.getText().trim().isEmpty()
            || txtten.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }
        int ma = Integer.parseInt(txtma.getText().trim());
        String ten = txtten.getText().trim();
        
        String sql = "UPDATE Nganh SET "
            + "TenNganh=? "
            + "WHERE MaNganh=?";
        try (Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ten);
            ps.setInt(2, ma);
            int kq = ps.executeUpdate();
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Sửa thành công!");
                loadNganh();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy ngành!");
            }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
    String ma = txtma.getText().trim();
    if (ma.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn ngành cần xóa!");
        return;
    }
    int chon = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa ngành này?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
    );
    if (chon != JOptionPane.YES_OPTION) {
        return;
    }
    String sql = "DELETE FROM Nganh WHERE MaNganh=?";
    try (Connection conn = KetNoi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, ma);
        int kq = ps.executeUpdate();
        if (kq > 0) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadNganh();
            xoaTrang();
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy !");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void btnthemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthemActionPerformed
    int ma = Integer.parseInt(txtma.getText().trim());
    String ten = txtten.getText().trim();
    if (txtma.getText().trim().isEmpty()
        || txtten.getText().trim().isEmpty()){
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
        return;
    }
    String sql = "INSERT INTO Nganh "
            + "(MaNganh, TenNganh) "
            + "VALUES (?, ?)";
    try (Connection conn = KetNoi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, ma);
        ps.setString(2, ten);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Thêm ngành thành công!");
        loadNganh();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnthemActionPerformed

    private void tblnganhMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblnganhMouseClicked
    int row = tblnganh.getSelectedRow();

    if (row >= 0) {
        txtma.setText(tblnganh.getValueAt(row, 0).toString());
        txtten.setText(tblnganh.getValueAt(row, 1).toString());
    }
    }//GEN-LAST:event_tblnganhMouseClicked

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        DefaultTableModel model = (DefaultTableModel) tblnganh.getModel();
        model.setRowCount(0);
        String sql = "SELECT * FROM Nganh WHERE "
                + "CAST(MaNganh AS NVARCHAR) LIKE ? "
                + "AND TenNganh LIKE ?";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + txtma.getText().trim() + "%");
            ps.setString(2, "%" + txtten.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getObject("MaNganh"),
                    rs.getObject("TenNganh")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btntimActionPerformed

    private void loadNganh() {
        DefaultTableModel model = (DefaultTableModel) tblnganh.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM Nganh";

        try {
            Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int soCot = rsmd.getColumnCount();
            model.setColumnCount(0);
            for (int i = 1; i <= soCot; i++) {
                model.addColumn(rsmd.getColumnName(i));
            }
            while (rs.next()) {
                Object[] row = new Object[soCot];                
                for (int i = 0; i < soCot; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void xoaTrang() {
        txtma.setText("");
        txtten.setText("");
        tblnganh.clearSelection();
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new NganhAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTable tblnganh;
    private javax.swing.JTextField txtma;
    private javax.swing.JTextField txtten;
    // End of variables declaration//GEN-END:variables
}
