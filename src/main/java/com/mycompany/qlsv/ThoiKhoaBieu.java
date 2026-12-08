package com.mycompany.qlsv;

import java.awt.Color;
import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ThoiKhoaBieu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ThoiKhoaBieu.class.getName());
    int maSV;
    public ThoiKhoaBieu() {
        initComponents();
    }
    
    public ThoiKhoaBieu(int maSV) {
        initComponents();
        this.maSV = maSV;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txttkb = new javax.swing.JTextField();
        btnql = new javax.swing.JButton();
        btntra = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbltkb = new javax.swing.JTable();
        cbohocki = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        txttkb.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txttkb.setForeground(new java.awt.Color(204, 204, 204));
        txttkb.setText("Nhap ten lop");
        txttkb.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txttkbFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txttkbFocusLost(evt);
            }
        });

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lai");
        btnql.addActionListener(this::btnqlActionPerformed);

        btntra.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btntra.setText("Tra cứu");
        btntra.addActionListener(this::btntraActionPerformed);

        tbltkb.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Thu", "Buoi", "TenMon", "Phong", "TenGV"
            }
        ));
        jScrollPane1.setViewportView(tbltkb);

        cbohocki.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1", "2", "3", "4", "5", "6", "7", "8" }));
        cbohocki.addActionListener(this::cbohockiActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(179, 179, 179)
                        .addComponent(btnql))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(184, 184, 184)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cbohocki, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btntra, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(txttkb, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(103, Short.MAX_VALUE))
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(52, Short.MAX_VALUE)
                .addComponent(txttkb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(46, 46, 46)
                .addComponent(cbohocki, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(btntra)
                .addGap(47, 47, 47)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(btnql)
                .addGap(33, 33, 33))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txttkbFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttkbFocusGained
        if (txttkb.getText().equals("Nhap ten lop")) {
        txttkb.setText("");
        txttkb.setForeground(Color.BLACK);
    }
    }//GEN-LAST:event_txttkbFocusGained

    private void txttkbFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txttkbFocusLost
        if (txttkb.getText().isEmpty()) {
        txttkb.setText("Nhap ten lop");
        txttkb.setForeground(Color.GRAY);
    }
    }//GEN-LAST:event_txttkbFocusLost

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        Menu m = new Menu(maSV);
        m.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void btntraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntraActionPerformed
        String lop = txttkb.getText().trim();
        String hocki = cbohocki.getSelectedItem().toString();
        if (lop.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập tên lớp!");
            return;
        }
        String sql = "SELECT L.Thu, L.Buoi, M.TenMon, L.Phong, "
                + "G.HoGV + N' ' + G.TenGV AS TenGV "
                + "FROM Lich L "
                + "JOIN Mon M ON L.MaMon = M.MaMon "
                + "JOIN GiangVien G ON L.MaGV = G.MaGV "
                + "WHERE L.Lop = ? AND L.HocKi = ? "
                + "ORDER BY L.Thu, L.Buoi";
        try {
            Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, lop);
            ps.setInt(2, Integer.parseInt(hocki));
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model = (DefaultTableModel) tbltkb.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("Thu"),
                    rs.getString("Buoi"),
                    rs.getString("TenMon"),
                    rs.getString("Phong"),
                    rs.getString("TenGV")
                });
            }
            if (model.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this,
                    "Không tìm thấy thời khóa biểu!");
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Lỗi: " + e.getMessage());
        }
    }//GEN-LAST:event_btntraActionPerformed

    private void cbohockiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbohockiActionPerformed
        
    }//GEN-LAST:event_cbohockiActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new ThoiKhoaBieu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JButton btntra;
    private javax.swing.JComboBox<String> cbohocki;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbltkb;
    private javax.swing.JTextField txttkb;
    // End of variables declaration//GEN-END:variables
}
