package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class KetQua extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(KetQua.class.getName());
    int maSV;
    public KetQua() {
        initComponents();
    }
    
    public KetQua(int maSV) {
        initComponents();
        this.maSV = maSV;
        loadKetQua();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblketqua = new javax.swing.JTable();
        btnql = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblketqua.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "MaMon", "DiemThi", "LanThi"
            }
        ));
        jScrollPane1.setViewportView(tblketqua);

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(btnql)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 416, Short.MAX_VALUE)
                .addGap(28, 28, 28)
                .addComponent(btnql)
                .addGap(24, 24, 24))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        Menu m = new Menu(maSV);
        m.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void loadKetQua() {
        String sql = "WITH XepHang AS ("
                + "SELECT MaSV, MaMon, DiemThi, LanThi, "
                + "ROW_NUMBER() OVER ("
                + "PARTITION BY MaSV, MaMon "
                + "ORDER BY LanThi DESC) AS STT "
                + "FROM KetQua) "
                + "SELECT MaMon, DiemThi, LanThi "
                + "FROM XepHang "
                + "WHERE STT = 1 AND MaSV = ? "
                + "ORDER BY MaMon";
        try {
            Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, maSV);
            ResultSet rs = ps.executeQuery();
            DefaultTableModel model =
                (DefaultTableModel) tblketqua.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("MaMon"),
                    rs.getFloat("DiemThi"),
                    rs.getInt("LanThi")
                });
            }
            rs.close();
            ps.close();
            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new KetQua().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblketqua;
    // End of variables declaration//GEN-END:variables
}
