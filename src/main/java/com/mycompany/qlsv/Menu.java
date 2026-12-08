package com.mycompany.qlsv;

import javax.swing.JOptionPane;

public class Menu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Menu.class.getName());
    int maSV;
    public Menu() {
        initComponents();
    }
    public Menu(int maSV) {
        initComponents();
        this.maSV = maSV;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnhoso = new javax.swing.JButton();
        btnkq = new javax.swing.JButton();
        btnlich = new javax.swing.JButton();
        btntkb = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnql = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnhoso.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnhoso.setText("Hồ sơ sinh viên");
        btnhoso.addActionListener(this::btnhosoActionPerformed);

        btnkq.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnkq.setText("Kết quả");
        btnkq.addActionListener(this::btnkqActionPerformed);

        btnlich.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnlich.setText("Lịch thi");
        btnlich.addActionListener(this::btnlichActionPerformed);

        btntkb.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btntkb.setText("Thời khóa biểu");
        btntkb.setActionCommand("Tra cứu");
        btntkb.addActionListener(this::btntkbActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Trang chủ HUBT");

        btnql.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnql.setText("Quay lại");
        btnql.addActionListener(this::btnqlActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnhoso)
                    .addComponent(btnlich, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btntkb, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnkq, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(54, 54, 54))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(138, 138, 138)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(186, 186, 186)
                        .addComponent(btnql)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnhoso, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btntkb, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnlich, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnkq, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53)
                .addComponent(btnql)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnkqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkqActionPerformed
        KetQua kq = new KetQua(maSV);
        kq.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnkqActionPerformed

    private void btntkbActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btntkbActionPerformed
        ThoiKhoaBieu tkb = new ThoiKhoaBieu(maSV);
        tkb.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btntkbActionPerformed

    private void btnhosoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhosoActionPerformed
        HoSo hs = new HoSo(maSV);
        hs.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnhosoActionPerformed

    private void btnlichActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlichActionPerformed
        JOptionPane.showMessageDialog(
        this,
        "Chức năng lịch thi hiện đang bảo trì!\nVui lòng quay lại sau.",
        "Thông báo",
        JOptionPane.INFORMATION_MESSAGE
    );
    }//GEN-LAST:event_btnlichActionPerformed

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        DangNhap dn = new DangNhap();
        dn.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new Menu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnhoso;
    private javax.swing.JButton btnkq;
    private javax.swing.JButton btnlich;
    private javax.swing.JButton btnql;
    private javax.swing.JButton btntkb;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
