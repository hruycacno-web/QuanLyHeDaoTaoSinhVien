package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class HoSo extends javax.swing.JFrame {    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HoSo.class.getName());    
    int maSV;
    public HoSo() {
        initComponents();
    }
    public HoSo(int maSV) {
        initComponents();
        this.maSV = maSV;
        loadHoSo(maSV);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblsdt = new javax.swing.JLabel();
        lblemail = new javax.swing.JLabel();
        lblgioi = new javax.swing.JLabel();
        lblchi = new javax.swing.JLabel();
        lblten = new javax.swing.JLabel();
        lblma = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        btnql = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Mã sinh viên:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Họ tên:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Giới tính:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Địa chỉ:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Số điện thoại:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Email:");

        lblsdt.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblsdt.setText("_____");

        lblemail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblemail.setText("_____");

        lblgioi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblgioi.setText("_____");

        lblchi.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblchi.setText("_____");

        lblten.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblten.setText("_____");

        lblma.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblma.setText("_____");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel13.setText("Hồ sơ sinh viên");

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblten)
                                    .addComponent(lblgioi)
                                    .addComponent(lblemail)
                                    .addComponent(lblsdt)
                                    .addComponent(lblchi)
                                    .addComponent(btnql)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lblma))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(135, 135, 135)
                        .addComponent(jLabel13)))
                .addContainerGap(194, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel13)
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblma))
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblten))
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblgioi))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lblchi))
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(lblsdt))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lblemail))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(btnql)
                .addGap(21, 21, 21))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new Menu(maSV).setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    
    private void loadHoSo(int maSV) {
        String sql = "SELECT * FROM SinhVien WHERE MaSV = ?";
        try {
        Connection conn = KetNoi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, maSV);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            lblma.setText(String.valueOf(rs.getInt("MaSV")));

            lblten.setText(
                rs.getString("HoSV") + " " + rs.getString("TenSV")
            );

            lblgioi.setText(rs.getString("GTSV"));
            lblchi.setText(rs.getString("DiaChiSV"));
            lblsdt.setText(String.valueOf(rs.getInt("SdtSV")));
            lblemail.setText(rs.getString("EmailGV"));
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy sinh viên!");
        }

        rs.close();
        ps.close();
        conn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
}

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new HoSo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel lblchi;
    private javax.swing.JLabel lblemail;
    private javax.swing.JLabel lblgioi;
    private javax.swing.JLabel lblma;
    private javax.swing.JLabel lblsdt;
    private javax.swing.JLabel lblten;
    // End of variables declaration//GEN-END:variables
}
