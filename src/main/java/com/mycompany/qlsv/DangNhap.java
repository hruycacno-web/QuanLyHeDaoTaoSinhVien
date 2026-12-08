package com.mycompany.qlsv;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DangNhap extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DangNhap.class.getName());

    public DangNhap() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtmasv = new javax.swing.JTextField();
        txtmksv = new javax.swing.JTextField();
        btndn1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btndn2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("HỆ THỐNG PHÂN HỆ ĐÀO TẠO HUBT");

        txtmasv.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtmasv.setForeground(new java.awt.Color(204, 204, 204));
        txtmasv.setText("Ma sinh vien");
        txtmasv.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtmasvFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtmasvFocusLost(evt);
            }
        });

        txtmksv.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtmksv.setForeground(new java.awt.Color(204, 204, 204));
        txtmksv.setText("Mat khau");
        txtmksv.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtmksvFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtmksvFocusLost(evt);
            }
        });

        btndn1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btndn1.setText("Đăng nhập");
        btndn1.addActionListener(this::btndn1ActionPerformed);

        jLabel2.setText("---------------Hoặc---------------");

        btndn2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btndn2.setText("Đăng nhập với quản lý");
        btndn2.addActionListener(this::btndn2ActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("SINH VIÊN");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtmksv, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtmasv, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addComponent(btndn2)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(36, 36, 36))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btndn1)
                        .addGap(187, 187, 187))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(164, 164, 164)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(184, 184, 184)
                        .addComponent(jLabel3)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(58, 58, 58)
                .addComponent(txtmasv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(txtmksv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(54, 54, 54)
                .addComponent(btndn1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(btndn2)
                .addContainerGap(61, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btndn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndn2ActionPerformed
        new DangNhap1().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btndn2ActionPerformed

    private void btndn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndn1ActionPerformed
        try {
            int ma = Integer.parseInt(txtmasv.getText().trim());
            int mk = Integer.parseInt(txtmksv.getText().trim());
            if (mk != 123456) {
                JOptionPane.showMessageDialog(this, "Sai mật khẩu!");
                return;
            }
            String sql = "SELECT MaSV FROM SinhVien WHERE MaSV = ?";
            Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, ma);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Menu m = new Menu(ma);
                m.setVisible(true);
                this.dispose();
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Mã sinh viên và mật khẩu phải là số!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL: " + e.getMessage());
        }
    }//GEN-LAST:event_btndn1ActionPerformed

    private void txtmasvFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmasvFocusGained
        if (txtmasv.getText().equals("Ma sinh vien")) {
        txtmasv.setText("");
        txtmasv.setForeground(Color.BLACK);
    }
    }//GEN-LAST:event_txtmasvFocusGained

    private void txtmasvFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmasvFocusLost
        if (txtmasv.getText().isEmpty()) {
        txtmasv.setText("Ma sinh vien");
        txtmasv.setForeground(Color.GRAY);
    }
    }//GEN-LAST:event_txtmasvFocusLost

    private void txtmksvFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmksvFocusGained
        if (txtmksv.getText().equals("Mat khau")) {
        txtmksv.setText("");
        txtmksv.setForeground(Color.BLACK);
    }
    }//GEN-LAST:event_txtmksvFocusGained

    private void txtmksvFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmksvFocusLost
        if (txtmksv.getText().isEmpty()) {
        txtmksv.setText("Mat khau");
        txtmksv.setForeground(Color.GRAY);
    }
    }//GEN-LAST:event_txtmksvFocusLost

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new DangNhap().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btndn1;
    private javax.swing.JButton btndn2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txtmasv;
    private javax.swing.JTextField txtmksv;
    // End of variables declaration//GEN-END:variables
}
