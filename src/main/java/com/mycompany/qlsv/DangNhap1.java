
package com.mycompany.qlsv;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class DangNhap1 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DangNhap1.class.getName());

    public DangNhap1() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtdn = new javax.swing.JTextField();
        txtmk = new javax.swing.JTextField();
        btndn1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        btndn2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("HỆ THỐNG PHÂN HỆ ĐÀO TẠO HUBT");

        txtdn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtdn.setForeground(new java.awt.Color(204, 204, 204));
        txtdn.setText("Dang nhap");
        txtdn.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtdnFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtdnFocusLost(evt);
            }
        });

        txtmk.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtmk.setForeground(new java.awt.Color(204, 204, 204));
        txtmk.setText("Mat khau");
        txtmk.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtmkFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtmkFocusLost(evt);
            }
        });

        btndn1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btndn1.setText("Đăng nhập");
        btndn1.addActionListener(this::btndn1ActionPerformed);

        jLabel2.setText("---------------Hoặc---------------");

        btndn2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btndn2.setText("Đăng nhập với sinh viên");
        btndn2.addActionListener(this::btndn2ActionPerformed);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("QUẢN LÝ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(36, 36, 36))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtmk, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtdn, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(150, 150, 150)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(175, 175, 175)
                        .addComponent(btndn1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(125, 125, 125)
                        .addComponent(btndn2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(jLabel3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addGap(50, 50, 50)
                .addComponent(txtdn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(55, 55, 55)
                .addComponent(txtmk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(btndn1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btndn2)
                .addContainerGap(83, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btndn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndn2ActionPerformed
        new DangNhap().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btndn2ActionPerformed

    private void btndn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndn1ActionPerformed
        String dn = txtdn.getText().trim();
        int mk = Integer.parseInt(txtmk.getText().trim());

        String sql = "SELECT * FROM TaiKhoanAdmin "
            + "WHERE TenAdmin = ? AND MatKhauAdmin = ?";
        try {
            Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, dn);
            ps.setInt(2, mk);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Đăng nhập thành công!");
                new MenuAdmin().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Sai tài khoản hoặc mật khẩu!");
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btndn1ActionPerformed

    private void txtdnFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtdnFocusGained
        if (txtdn.getText().equals("Dang nhap")) {
        txtdn.setText("");
        txtdn.setForeground(Color.BLACK);
    }
    }//GEN-LAST:event_txtdnFocusGained

    private void txtdnFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtdnFocusLost
        if (txtdn.getText().isEmpty()) {
        txtdn.setText("Dang nhap");
        txtdn.setForeground(Color.GRAY);
    }
    }//GEN-LAST:event_txtdnFocusLost

    private void txtmkFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmkFocusGained
        if (txtmk.getText().equals("Mat khau")) {
        txtmk.setText("");
        txtmk.setForeground(Color.BLACK);
    }
    }//GEN-LAST:event_txtmkFocusGained

    private void txtmkFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtmkFocusLost
        if (txtmk.getText().isEmpty()) {
        txtmk.setText("Mat khau");
        txtmk.setForeground(Color.GRAY);
    }
    }//GEN-LAST:event_txtmkFocusLost

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new DangNhap1().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btndn1;
    private javax.swing.JButton btndn2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JTextField txtdn;
    private javax.swing.JTextField txtmk;
    // End of variables declaration//GEN-END:variables
}
