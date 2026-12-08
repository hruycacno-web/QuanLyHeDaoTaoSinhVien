package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class KetQuaAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KetQuaAdmin.class.getName());
    
    public KetQuaAdmin() {
        initComponents();
        loadKetQua();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField3 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblkq = new javax.swing.JTable();
        btnql = new javax.swing.JButton();
        txtmon = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtthi = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtdiem = new javax.swing.JTextField();
        txtma = new javax.swing.JTextField();
        btnsua = new javax.swing.JButton();
        btnxoa = new javax.swing.JButton();
        btnthem = new javax.swing.JButton();
        btntim = new javax.swing.JButton();

        jTextField3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblkq.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Mã", "Họ", "Tên", "Mã môn", "Giới tính", "Địa chỉ", "Sđt", "Email"
            }
        ));
        tblkq.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblkqMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblkq);

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        txtmon.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Điểm:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Lần thi:");

        txtthi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("MaSV:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Mã Môn:");

        txtdiem.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        txtdiem.addActionListener(this::txtdiemActionPerformed);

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
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel3))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtmon)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtma, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtdiem, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(18, 18, 18)
                                .addComponent(txtthi, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(80, 80, 80))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnthem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnsua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnxoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btntim)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnql)
                        .addGap(28, 28, 28))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtdiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtthi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btnql)
                    .addComponent(btntim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 310, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new MenuAdmin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        if (txtma.getText().trim().isEmpty()
            || txtdiem.getText().trim().isEmpty()
            || txtmon.getText().trim().isEmpty()
            || txtthi.getText().trim().isEmpty())  {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }
        int ma = Integer.parseInt(txtma.getText().trim());
        int diem = Integer.parseInt(txtdiem.getText().trim());
        int mon = Integer.parseInt(txtmon.getText().trim());
        int thi = Integer.parseInt(txtthi.getText().trim());
        
        String sql = "UPDATE KetQua SET "
            + "DiemThi=? "
            + "WHERE MaSV=?"
            + "AND MaMon=?"
            + "AND LanThi=?";
        try (Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, diem);
            ps.setInt(2, ma);
            ps.setInt(3, mon);
            ps.setInt(4, thi);
            int kq = ps.executeUpdate();
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Sửa thành công!");
                loadKetQua();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy!");
            }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
    String mon = txtmon.getText().trim();
    if (mon.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn kết quả cần xóa!");
        return;
    }
    int chon = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa kết quả này?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
    );
    if (chon != JOptionPane.YES_OPTION) {
        return;
    }
    String sql = "DELETE FROM KetQua WHERE MaSV=? AND MaMon=? AND LanThi=?";
    try (Connection conn = KetNoi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, mon);
        int kq = ps.executeUpdate();
        if (kq > 0) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadKetQua();
            xoaTrang();
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy!");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void btnthemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthemActionPerformed
    int ma = Integer.parseInt(txtma.getText().trim());
    int mon = Integer.parseInt(txtmon.getText().trim());
    int diem = Integer.parseInt(txtdiem.getText().trim());
    int thi = Integer.parseInt(txtthi.getText().trim());
    
    if (txtma.getText().trim().isEmpty()
        || txtdiem.getText().trim().isEmpty()
        || txtmon.getText().trim().isEmpty()
        || txtthi.getText().trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

    String sql = "INSERT INTO KetQua "
            + "(MaSV, MaMon, DiemThi ,LanThi) "
            + "VALUES (?, ?, ?, ?)";

    try (Connection conn = KetNoi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, ma);
        ps.setInt(2, mon);
        ps.setInt(3, diem);
        ps.setInt(4, thi);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Thêm kết  thành công!");
        loadKetQua();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnthemActionPerformed

    private void tblkqMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblkqMouseClicked
    int row = tblkq.getSelectedRow();

    if (row >= 0) {
        txtma.setText(tblkq.getValueAt(row, 0).toString());
        txtdiem.setText(tblkq.getValueAt(row, 2).toString());
        txtmon.setText(tblkq.getValueAt(row, 1).toString());
        txtthi.setText(tblkq.getValueAt(row, 3).toString());
    }
    }//GEN-LAST:event_tblkqMouseClicked

    private void txtdiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdiemActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtdiemActionPerformed

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        DefaultTableModel model = (DefaultTableModel) tblkq.getModel();
        model.setRowCount(0);
        String sql = "SELECT * FROM KetQua WHERE "
                + "CAST(MaSV AS NVARCHAR) LIKE ? "
                + "AND CAST(MaMon AS NVARCHAR) LIKE ? "
                + "AND CAST(Diem AS NVARCHAR) LIKE ? "
                + "AND CAST(LanThi AS NVARCHAR) LIKE ?";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + txtma.getText().trim() + "%");
            ps.setString(2, "%" + txtmon.getText().trim() + "%");
            ps.setString(3, "%" + txtdiem.getText().trim() + "%");
            ps.setString(4, "%" + txtthi.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getObject("MaSV"),
                    rs.getObject("MaMon"),
                    rs.getObject("Diem"),
                    rs.getObject("LanThi")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btntimActionPerformed

    private void loadKetQua() {
        DefaultTableModel model = (DefaultTableModel) tblkq.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM KetQua";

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
        txtdiem.setText("");
        txtmon.setText("");
        txtthi.setText("");
        tblkq.clearSelection();
    }
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new KetQuaAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTable tblkq;
    private javax.swing.JTextField txtdiem;
    private javax.swing.JTextField txtma;
    private javax.swing.JTextField txtmon;
    private javax.swing.JTextField txtthi;
    // End of variables declaration//GEN-END:variables
}
