package com.mycompany.qlsv;

public class MenuAdmin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuAdmin.class.getName());
   
    public MenuAdmin() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton8 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnnganh = new javax.swing.JButton();
        btnmon = new javax.swing.JButton();
        btnkq = new javax.swing.JButton();
        btnsv = new javax.swing.JButton();
        btngv = new javax.swing.JButton();
        btnlich = new javax.swing.JButton();
        btnql = new javax.swing.JButton();

        jButton8.setText("jButton8");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("GIAO DIỆN CHÍNH");

        btnnganh.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnnganh.setText("Ngành");
        btnnganh.addActionListener(this::btnnganhActionPerformed);

        btnmon.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnmon.setText("Môn");
        btnmon.addActionListener(this::btnmonActionPerformed);

        btnkq.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnkq.setText("Kết quả");
        btnkq.addActionListener(this::btnkqActionPerformed);

        btnsv.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnsv.setText("Sinh viên");
        btnsv.addActionListener(this::btnsvActionPerformed);

        btngv.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btngv.setText("Giảng viên");
        btngv.addActionListener(this::btngvActionPerformed);

        btnlich.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnlich.setText("Lịch học");
        btnlich.addActionListener(this::btnlichActionPerformed);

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
                        .addGap(133, 133, 133)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btngv)
                            .addComponent(btnsv, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(27, 27, 27)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnql, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnnganh, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnmon, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnlich, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnkq, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jLabel1)
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnlich, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btngv, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnmon, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnnganh, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnkq, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnsv, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57)
                .addComponent(btnql)
                .addContainerGap(70, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btngvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btngvActionPerformed
        GiangVienAdmin gv = new GiangVienAdmin();
        gv.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btngvActionPerformed

    private void btnqlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnqlActionPerformed
        new DangNhap1().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnqlActionPerformed

    private void btnsvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsvActionPerformed
        SinhVienAdmin sv = new SinhVienAdmin();
        sv.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnsvActionPerformed

    private void btnmonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmonActionPerformed
        MonAdmin m = new MonAdmin();
        m.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnmonActionPerformed

    private void btnnganhActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnnganhActionPerformed
        NganhAdmin n = new NganhAdmin();
        n.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnnganhActionPerformed

    private void btnlichActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlichActionPerformed
        LichAdmin l = new LichAdmin();
        l.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnlichActionPerformed

    private void btnkqActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnkqActionPerformed
        KetQuaAdmin kq = new KetQuaAdmin();
        kq.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnkqActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MenuAdmin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btngv;
    private javax.swing.JButton btnkq;
    private javax.swing.JButton btnlich;
    private javax.swing.JButton btnmon;
    private javax.swing.JButton btnnganh;
    private javax.swing.JButton btnql;
    private javax.swing.JButton btnsv;
    private javax.swing.JButton jButton8;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
