package Form;
import java.awt.HeadlessException;
import java.awt.print.PrinterException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import koneksi.KoneksiDB;

public class FormPasien extends javax.swing.JFrame {

    DefaultTableModel model;
    String idPasien;

    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(FormPasien.class.getName());

    public FormPasien() {
        initComponents();
        tampilData();
    }
private void tampilData() {
    model = new DefaultTableModel();
    tblPasien.setModel(model);
    model.setRowCount(0);
    
    model.addColumn("ID");
    model.addColumn("Nama Pasien");
    model.addColumn("Alamat");
    model.addColumn("No HP");

    tblPasien.setModel(model);

    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();
        String sql = "SELECT * FROM pasien";
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("id_pasien"),
                rs.getString("nama_pasien"),
                rs.getString("alamat"),
                rs.getString("no_hp")
            });
        }

    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        NamaPasien = new javax.swing.JTextField();
        NomorTelepon = new javax.swing.JTextField();
        Alamat = new javax.swing.JTextField();
        Simpan = new javax.swing.JButton();
        Ubah = new javax.swing.JButton();
        Hapus = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        Reset = new javax.swing.JButton();
        Kembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPasien = new javax.swing.JTable();
        btnCetak = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("Nama pasien");

        jLabel4.setText("Nomor telepon");

        jLabel5.setText("Alamat");

        NamaPasien.addActionListener(this::NamaPasienActionPerformed);

        NomorTelepon.addActionListener(this::NomorTeleponActionPerformed);

        Alamat.addActionListener(this::AlamatActionPerformed);

        Simpan.setText("Simpan");
        Simpan.addActionListener(this::SimpanActionPerformed);

        Ubah.setText("Ubah");
        Ubah.addActionListener(this::UbahActionPerformed);

        Hapus.setText("Hapus");
        Hapus.addActionListener(this::HapusActionPerformed);

        jLabel6.setText("DATA PASIEN");

        Reset.setText("Reset");
        Reset.addActionListener(this::ResetActionPerformed);

        Kembali.setText("Kembali");
        Kembali.addActionListener(this::KembaliActionPerformed);

        tblPasien.setModel(new javax.swing.table.DefaultTableModel(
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
        tblPasien.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPasienMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPasien);

        btnCetak.setText("Cetak");
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 105, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(95, 95, 95))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(69, 69, 69)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addGap(73, 73, 73)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(NamaPasien, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                                    .addComponent(Alamat)
                                    .addComponent(NomorTelepon)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(Simpan)
                                .addGap(18, 18, 18)
                                .addComponent(Ubah)
                                .addGap(18, 18, 18)
                                .addComponent(Hapus)
                                .addGap(18, 18, 18)
                                .addComponent(Reset)
                                .addGap(18, 18, 18)
                                .addComponent(Kembali)
                                .addGap(18, 18, 18)
                                .addComponent(btnCetak))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(265, 265, 265)
                        .addComponent(jLabel6)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel6)
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(NamaPasien, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Alamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(NomorTelepon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(47, 47, 47)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Hapus)
                    .addComponent(Reset)
                    .addComponent(Kembali)
                    .addComponent(Simpan)
                    .addComponent(Ubah)
                    .addComponent(btnCetak))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(232, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NamaPasienActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NamaPasienActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NamaPasienActionPerformed

    private void UbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UbahActionPerformed

    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "UPDATE pasien SET "
                + "nama_pasien='" + NamaPasien.getText() + "', "
                + "alamat='" + Alamat.getText() + "', "
                + "no_hp='" + NomorTelepon.getText() + "' "
                + "WHERE id_pasien='" + idPasien + "'";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Berhasil Diubah");

        NamaPasien.setText("");
        Alamat.setText("");
        NomorTelepon.setText("");

        tampilData();

    } catch (HeadlessException | SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }//GEN-LAST:event_UbahActionPerformed

    private void SimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SimpanActionPerformed

    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "INSERT INTO pasien (nama_pasien, alamat, no_hp) VALUES ('"
                + NamaPasien.getText() + "','"
                + Alamat.getText() + "','"
                + NomorTelepon.getText() + "')";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Berhasil Disimpan");
        NamaPasien.setText("");
        Alamat.setText("");
        NomorTelepon.setText("");

        tampilData();

    } catch (HeadlessException | SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
    }//GEN-LAST:event_SimpanActionPerformed

    private void ResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetActionPerformed
    NamaPasien.setText("");
    Alamat.setText("");
    NomorTelepon.setText("");        
    }//GEN-LAST:event_ResetActionPerformed

    private void tblPasienMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPasienMouseClicked
    int baris = tblPasien.getSelectedRow();
    idPasien = tblPasien.getValueAt(baris, 0).toString();
    NamaPasien.setText(tblPasien.getValueAt(baris, 1).toString());
    Alamat.setText(tblPasien.getValueAt(baris, 2).toString());
    NomorTelepon.setText(tblPasien.getValueAt(baris, 3).toString());        
    }//GEN-LAST:event_tblPasienMouseClicked

    private void HapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HapusActionPerformed

    try {
        Connection conn = KoneksiDB.getKoneksi();
        Statement st = conn.createStatement();

        String sql = "DELETE FROM pasien WHERE id_pasien='" + idPasien + "'";

        st.executeUpdate(sql);

        JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus");

        NamaPasien.setText("");
        Alamat.setText("");
        NomorTelepon.setText("");

        tampilData();

    } catch (HeadlessException | SQLException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }        // TODO add your handling code here:
    }//GEN-LAST:event_HapusActionPerformed

    private void KembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_KembaliActionPerformed
     new FormMenuUtama().setVisible(true);
    dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_KembaliActionPerformed

    private void AlamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AlamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_AlamatActionPerformed

    private void NomorTeleponActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NomorTeleponActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NomorTeleponActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
                                     
    try {
        boolean selesai = tblPasien.print();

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
        java.awt.EventQueue.invokeLater(() -> new FormPasien().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Alamat;
    private javax.swing.JButton Hapus;
    private javax.swing.JButton Kembali;
    private javax.swing.JTextField NamaPasien;
    private javax.swing.JTextField NomorTelepon;
    private javax.swing.JButton Reset;
    private javax.swing.JButton Simpan;
    private javax.swing.JButton Ubah;
    private javax.swing.JButton btnCetak;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPasien;
    // End of variables declaration//GEN-END:variables
}
