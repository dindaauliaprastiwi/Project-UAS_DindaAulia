package Form;
import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.KoneksiDB;

public class FormReservasi extends javax.swing.JFrame {
    
    DefaultTableModel model;
    String idReservasi;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormReservasi.class.getName());

    public FormReservasi() {
    initComponents();
    tampilData();
}
    private void tampilData() {
    model = new DefaultTableModel();
    tblReservasi.setModel(model);

    model.addColumn("ID Reservasi");
    model.addColumn("ID Pasien");
    model.addColumn("Tanggal");
    model.addColumn("Keluhan");
    model.addColumn("Status");

    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();
        String sql = "SELECT * FROM reservasi";
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_reservasi"),
                rs.getString("id_pasien"),
                rs.getString("tanggal"),
                rs.getString("keluhan"),
                rs.getString("status_reservasi")
            });
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        IdPasien = new javax.swing.JTextField();
        TanggalReservasi = new javax.swing.JTextField();
        Keluhan = new javax.swing.JTextField();
        Simpan = new javax.swing.JButton();
        Ubah = new javax.swing.JButton();
        hapus = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        Reset = new javax.swing.JButton();
        Kembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReservasi = new javax.swing.JTable();
        btnCetak = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Id Pasien");

        jLabel3.setText("Tanggal Reservasi");

        jLabel4.setText("Keluhan");

        IdPasien.addActionListener(this::IdPasienActionPerformed);

        Keluhan.addActionListener(this::KeluhanActionPerformed);

        Simpan.setText("Simpan");
        Simpan.addActionListener(this::SimpanActionPerformed);

        Ubah.setText("Ubah");
        Ubah.addActionListener(this::UbahActionPerformed);

        hapus.setText("Hapus");
        hapus.addActionListener(this::hapusActionPerformed);

        jLabel5.setText("DATA RESERVASI");

        jLabel6.setText("Status Reservasi");

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Menunggu", "Dikonfirmasi", "Selesai", "Dibatalkan" }));
        cmbStatus.addActionListener(this::cmbStatusActionPerformed);

        Reset.setText("Reset");
        Reset.addActionListener(this::ResetActionPerformed);

        Kembali.setText("Kembali");
        Kembali.addActionListener(this::KembaliActionPerformed);

        tblReservasi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblReservasi.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblReservasiMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblReservasi);

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 482, Short.MAX_VALUE)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel6))
                                    .addGap(31, 31, 31)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(IdPasien, javax.swing.GroupLayout.DEFAULT_SIZE, 357, Short.MAX_VALUE)
                                        .addComponent(TanggalReservasi)
                                        .addComponent(Keluhan))))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Simpan)
                                .addGap(18, 18, 18)
                                .addComponent(Ubah)
                                .addGap(18, 18, 18)
                                .addComponent(hapus)
                                .addGap(18, 18, 18)
                                .addComponent(Reset)
                                .addGap(18, 18, 18)
                                .addComponent(Kembali)
                                .addGap(18, 18, 18)
                                .addComponent(btnCetak))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(317, 317, 317)
                        .addComponent(jLabel5)))
                .addContainerGap(350, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel5)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(IdPasien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(TanggalReservasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(Keluhan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cmbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(37, 37, 37)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Simpan)
                    .addComponent(Ubah)
                    .addComponent(hapus)
                    .addComponent(Reset)
                    .addComponent(Kembali)
                    .addComponent(btnCetak))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_hapusActionPerformed
                                      
    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "DELETE FROM reservasi WHERE id_reservasi='" + idReservasi + "'";
        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Reservasi Berhasil Dihapus");

        IdPasien.setText("");
        TanggalReservasi.setText("");
        Keluhan.setText("");
        cmbStatus.setSelectedIndex(0);

        tampilData();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
        // TODO add your handling code here:
    }//GEN-LAST:event_hapusActionPerformed

    private void IdPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IdPasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_IdPasienActionPerformed

    private void KeluhanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KeluhanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_KeluhanActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cmbStatusActionPerformed

    private void SimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SimpanActionPerformed
                                      
    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "INSERT INTO reservasi (id_pasien, tanggal, keluhan, status_reservasi) VALUES ('"
                + IdPasien.getText() + "','"
                + TanggalReservasi.getText() + "','"
                + Keluhan.getText() + "','"
                + cmbStatus.getSelectedItem().toString() + "')";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Reservasi Berhasil Disimpan");

        IdPasien.setText("");
        TanggalReservasi.setText("");
        Keluhan.setText("");
        cmbStatus.setSelectedIndex(0);

        tampilData();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }        // TODO add your handling code here:
    }//GEN-LAST:event_SimpanActionPerformed

    private void tblReservasiMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblReservasiMouseClicked
                                        
    int baris = tblReservasi.getSelectedRow();

    idReservasi = tblReservasi.getValueAt(baris, 0).toString();

    IdPasien.setText(tblReservasi.getValueAt(baris, 1).toString());
    TanggalReservasi.setText(tblReservasi.getValueAt(baris, 2).toString());
    Keluhan.setText(tblReservasi.getValueAt(baris, 3).toString());

    cmbStatus.setSelectedItem(tblReservasi.getValueAt(baris, 4).toString());
        // TODO add your handling code here:
    }//GEN-LAST:event_tblReservasiMouseClicked

    private void UbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UbahActionPerformed
                                     
    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "UPDATE reservasi SET "
                + "id_pasien='" + IdPasien.getText() + "',"
                + "tanggal='" + TanggalReservasi.getText() + "',"
                + "keluhan='" + Keluhan.getText() + "',"
                + "status_reservasi='" + cmbStatus.getSelectedItem().toString() + "' "
                + "WHERE id_reservasi='" + idReservasi + "'";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Reservasi Berhasil Diubah");

        IdPasien.setText("");
        TanggalReservasi.setText("");
        Keluhan.setText("");
        cmbStatus.setSelectedIndex(0);

        tampilData();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }        // TODO add your handling code here:
    }//GEN-LAST:event_UbahActionPerformed

    private void ResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetActionPerformed
                                      
    IdPasien.setText("");
    TanggalReservasi.setText("");
    Keluhan.setText("");
    cmbStatus.setSelectedIndex(0);
       // TODO add your handling code here:
    }//GEN-LAST:event_ResetActionPerformed

    private void KembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KembaliActionPerformed
     new FormMenuUtama().setVisible(true);
    dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_KembaliActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
                                 
    try {
        boolean selesai = tblReservasi.print();

        if (selesai) {
            JOptionPane.showMessageDialog(null, "Data berhasil dicetak");
        } else {
            JOptionPane.showMessageDialog(null, "Cetak dibatalkan");
        }

    } catch (HeadlessException | PrinterException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }        // TODO add your handling code here:
    }//GEN-LAST:event_btnCetakActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new FormReservasi().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField IdPasien;
    private javax.swing.JTextField Keluhan;
    private javax.swing.JButton Kembali;
    private javax.swing.JButton Reset;
    private javax.swing.JButton Simpan;
    private javax.swing.JTextField TanggalReservasi;
    private javax.swing.JButton Ubah;
    private javax.swing.JButton btnCetak;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JButton hapus;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblReservasi;
    // End of variables declaration//GEN-END:variables
}
