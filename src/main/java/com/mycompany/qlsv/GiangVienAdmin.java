package com.mycompany.qlsv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GiangVienAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GiangVienAdmin.class.getName());
    
    public GiangVienAdmin() {
        initComponents();
        loadGiangVien();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jTextField3 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblgv = new javax.swing.JTable();
        btnql = new javax.swing.JButton();
        txtho = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtten = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        rdonam = new javax.swing.JRadioButton();
        rdonu = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        txtmon = new javax.swing.JTextField();
        txtma = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtsdt = new javax.swing.JTextField();
        txtchi = new javax.swing.JTextField();
        txtemail = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnsua = new javax.swing.JButton();
        btnxoa = new javax.swing.JButton();
        btnthem = new javax.swing.JButton();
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

        txtho.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Họ:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Tên:");

        txtten.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("MaGV:");

        buttonGroup1.add(rdonam);
        rdonam.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        rdonam.setText("Nam");

        buttonGroup1.add(rdonu);
        rdonu.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        rdonu.setText("Nữ");
        rdonu.addActionListener(this::rdonuActionPerformed);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Mã Môn:");

        txtmon.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        txtma.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Địa chỉ:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("Sdt:");

        txtsdt.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        txtchi.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        txtemail.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("Email:");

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(rdonam, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(69, 69, 69)
                        .addComponent(rdonu, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(80, 80, 80))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtchi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtsdt, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtho)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtten, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtma)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtmon, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(btnthem)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnsua)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnxoa)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btntim)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnql)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(28, 28, 28))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(txtma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtmon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtho, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(txtten, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdonam)
                    .addComponent(rdonu))
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(txtchi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtsdt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtemail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnthem)
                    .addComponent(btnsua)
                    .addComponent(btnxoa)
                    .addComponent(btnql)
                    .addComponent(btntim))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 272, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new MenuAdmin().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void rdonuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rdonuActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rdonuActionPerformed

    private void btnsuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsuaActionPerformed
        if (txtma.getText().trim().isEmpty()
            || txtmon.getText().trim().isEmpty()
            || txtho.getText().trim().isEmpty()
            || txtten.getText().trim().isEmpty()
            || txtchi.getText().trim().isEmpty()
            || txtsdt.getText().trim().isEmpty()
            || txtemail.getText().trim().isEmpty()
            || (!rdonam.isSelected() && !rdonu.isSelected()))  {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
            return;
        }
        int ma = Integer.parseInt(txtma.getText().trim());
        int mon = Integer.parseInt(txtmon.getText().trim());
        String ho = txtho.getText().trim();
        String ten = txtten.getText().trim();
        String chi = txtchi.getText().trim();
        int sdt = Integer.parseInt(txtsdt.getText().trim());
        String email = txtemail.getText().trim();
        String tinh = "";
        if (rdonam.isSelected()) {
            tinh = "Nam";
        } else if (rdonu.isSelected()) {
            tinh = "Nữ";
        }
        
        String sql = "UPDATE GiangVien SET "
            + "HoGV=?, TenGV=?, MaMon=?, GTGV=?, "
            + "DiaChiGV=?, SdtGV=?, EmailGV=? "
            + "WHERE MaGV=?";
        try (Connection conn = KetNoi.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ho);
            ps.setString(2, ten);
            ps.setInt(3, mon);
            ps.setString(4, tinh);
            ps.setString(5, chi);
            ps.setInt(6, sdt);
            ps.setString(7, email);
            ps.setInt(8, ma);
            int kq = ps.executeUpdate();
            if (kq > 0) {
                JOptionPane.showMessageDialog(this, "Sửa thành công!");
                loadGiangVien();
            } else {
                JOptionPane.showMessageDialog(this, "Không tìm thấy giảng viên!");
            }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
    }//GEN-LAST:event_btnsuaActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
    String ma = txtma.getText().trim();
    if (ma.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng chọn giảng viên cần xóa!");
        return;
    }
    int chon = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa giảng viên này?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
    );
    if (chon != JOptionPane.YES_OPTION) {
        return;
    }
    String sql = "DELETE FROM GiangVien WHERE MaGV=?";
    try (Connection conn = KetNoi.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, ma);
        int kq = ps.executeUpdate();
        if (kq > 0) {
            JOptionPane.showMessageDialog(this, "Xóa thành công!");
            loadGiangVien();
            xoaTrang();
        } else {
            JOptionPane.showMessageDialog(this, "Không tìm thấy giảng viên!");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void btnthemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnthemActionPerformed
    int ma = Integer.parseInt(txtma.getText().trim());
    int mon = Integer.parseInt(txtmon.getText().trim());
    int sdt = Integer.parseInt(txtsdt.getText().trim());
    String ho = txtho.getText().trim();
    String ten = txtten.getText().trim();
    String chi = txtchi.getText().trim();
    String email = txtemail.getText().trim();
    String tinh = "";
    if (rdonam.isSelected()) {
        tinh = "Nam";
    } else if (rdonu.isSelected()) {
        tinh = "Nữ";
    }
    if (txtma.getText().trim().isEmpty()
        || txtmon.getText().trim().isEmpty()
        || txtho.getText().trim().isEmpty()
        || txtten.getText().trim().isEmpty()
        || txtchi.getText().trim().isEmpty()
        || txtsdt.getText().trim().isEmpty()
        || txtemail.getText().trim().isEmpty()
        || tinh.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Vui lòng nhập đầy đủ thông tin!");
        return;
    }

    String sql = "INSERT INTO GiangVien "
            + "(MaGV, HoGV, TenGV, MaMon, GTGV, DiaChiGV, SdtGV, EmailGV) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

    try (Connection conn = KetNoi.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, ma);
        ps.setString(2, ho);
        ps.setString(3, ten);
        ps.setInt(4, mon);
        ps.setString(5, tinh);
        ps.setString(6, chi);
        ps.setInt(7, sdt);
        ps.setString(8, email);
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Thêm giảng viên thành công!");
        loadGiangVien();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage());
    }
    }//GEN-LAST:event_btnthemActionPerformed

    private void tblgvMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblgvMouseClicked
    int row = tblgv.getSelectedRow();

    if (row >= 0) {
        txtma.setText(tblgv.getValueAt(row, 0).toString());
        txtmon.setText(tblgv.getValueAt(row, 3).toString());
        txtho.setText(tblgv.getValueAt(row, 1).toString());
        txtten.setText(tblgv.getValueAt(row, 2).toString());
        String gt = tblgv.getValueAt(row, 4).toString();
        if (gt.equals("Nam")) {
            rdonam.setSelected(true);
        } else {
            rdonu.setSelected(true);
        }
        txtchi.setText(tblgv.getValueAt(row, 5).toString());
        txtsdt.setText(tblgv.getValueAt(row, 6).toString());
        txtemail.setText(tblgv.getValueAt(row, 7).toString());
    }
    }//GEN-LAST:event_tblgvMouseClicked

    private void btntimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntimActionPerformed
        DefaultTableModel model = (DefaultTableModel) tblgv.getModel();
        model.setRowCount(0);
        String sql = "SELECT * FROM GiangVien WHERE "
                + "CAST(MaGV AS NVARCHAR) LIKE ? "
                + "AND HoGV LIKE ? "
                + "AND TenGV LIKE ? "
                + "AND CAST(MaMon AS NVARCHAR) LIKE ? "
                + "AND GTGV LIKE ? "
                + "AND DiaChiGV LIKE ? "
                + "AND CAST(SdtGV AS NVARCHAR) LIKE ? "
                + "AND EmailGV LIKE ?";
        try (Connection conn = KetNoi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + txtma.getText().trim() + "%");
            ps.setString(2, "%" + txtho.getText().trim() + "%");
            ps.setString(3, "%" + txtten.getText().trim() + "%");
            ps.setString(4, "%" + txtmon.getText().trim() + "%");
            String tinh = "";
            if (rdonam.isSelected()) {
                tinh = "Nam";
            } else if (rdonu.isSelected()) {
                tinh = "Nữ";
            }
            ps.setString(5, "%" + tinh + "%");
            ps.setString(6, "%" + txtchi.getText().trim() + "%");
            ps.setString(7, "%" + txtsdt.getText().trim() + "%");
            ps.setString(8, "%" + txtemail.getText().trim() + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getObject("MaGV"),
                    rs.getObject("HoGV"),
                    rs.getObject("TenGV"),
                    rs.getObject("MaMon"),
                    rs.getObject("GTGV"),
                    rs.getObject("DiaChiGV"),
                    rs.getObject("SdtGV"),
                    rs.getObject("EmailGV")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btntimActionPerformed

    private void loadGiangVien() {
        DefaultTableModel model = (DefaultTableModel) tblgv.getModel();
        model.setRowCount(0);

        String sql = "SELECT * FROM GiangVien";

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
        txtmon.setText("");
        txtho.setText("");
        txtten.setText("");
        txtchi.setText("");
        txtsdt.setText("");
        txtemail.setText("");
        buttonGroup1.clearSelection();
        tblgv.clearSelection();
    }
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new GiangVienAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnql;
    private javax.swing.JButton btnsua;
    private javax.swing.JButton btnthem;
    private javax.swing.JButton btntim;
    private javax.swing.JButton btnxoa;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JRadioButton rdonam;
    private javax.swing.JRadioButton rdonu;
    private javax.swing.JTable tblgv;
    private javax.swing.JTextField txtchi;
    private javax.swing.JTextField txtemail;
    private javax.swing.JTextField txtho;
    private javax.swing.JTextField txtma;
    private javax.swing.JTextField txtmon;
    private javax.swing.JTextField txtsdt;
    private javax.swing.JTextField txtten;
    // End of variables declaration//GEN-END:variables
}
