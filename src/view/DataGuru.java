package view;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;


public class DataGuru extends javax.swing.JPanel {
    private final Connection conn = new koneksi().connect();
    private DefaultTableModel tabmode;

    
    public DataGuru() {
        initComponents();
        btn_simpan.addActionListener(this::btn_simpanActionPerformed); 
        btn_ubah.addActionListener(this::btn_ubahActionPerformed);
        btn_hapus.addActionListener(this::btn_hapusActionPerformed);
        btn_cetak.addActionListener(this::btn_cetakActionPerformed);
        
        loadTableData();
        
        
        t_alamat.setLineWrap(true);
        t_alamat.setWrapStyleWord(true);
    }
        private void clearForm() {
        t_nip.setText("");
        t_nama.setText("");
        t_nohp.setText("");
        t_alamat.setText("");
        
        
        
        }
   
    @SuppressWarnings("unchecked")
    
    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {                                           
        int selectedRow = tbl_dataguru.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih baris yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
    // Konfirmasi penghapusan
    int confirm = JOptionPane.showConfirmDialog(this, "Anda yakin ingin menghapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        try {
            // Ambil kode ruangan dari baris yang dipilih
            String kode = tbl_dataguru.getValueAt(selectedRow, 0).toString();

            // Hapus data dari database
            String sql = "DELETE FROM dataguru WHERE NIP = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kode);
            
            
            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");

            // Muat ulang data ke JTable
            loadTableData();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }
    private void btn_ubahActionPerformed(java.awt.event.ActionEvent evt) {                                         
        int selectedRow = tbl_dataguru.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Pilih baris yang ingin diubah!", "Peringatan", JOptionPane.WARNING_MESSAGE);
        return;
    }
        try {
        // Query untuk memperbarui data di database
        String sql = "UPDATE dataguru SET NAMA = ?, NO_HP = ?, ALAMAT = ?, JENIS_KELAMIN =? WHERE NIP = ?";
        PreparedStatement pst = conn.prepareStatement(sql);

        // Set nilai dari form ke query
        pst.setString(1, t_nama.getText());
        pst.setString(2, t_nohp.getText());
        pst.setString(3, t_alamat.getText());
        pst.setString(4, cb_gender.getSelectedItem().toString());
        pst.setString(5, t_nip.getText()); // NIP sebagai WHERE condition

        

        // Eksekusi query
        pst.executeUpdate();
        JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");

        // Reset form
        clearForm();

        // Muat ulang data ke JTable
        loadTableData();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal memperbarui data: " + e.getMessage());
        }
    }
    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {                                        
        try {
            if (t_nip.getText().trim().isEmpty() || t_nama.getText().trim().isEmpty() || t_nohp.getText().trim().isEmpty() || t_alamat.getText().trim().isEmpty() || cb_gender.getSelectedItem().toString().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field harus diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
            }
        // Query untuk memasukkan data ke tabel
        String sql = "INSERT INTO dataguru (NIP, NAMA, ALAMAT, NO_HP,JENIS_KELAMIN) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement pst = conn.prepareStatement(sql);

        // Set nilai dari form ke query
        pst.setString(1, t_nip.getText());
        pst.setString(2, t_nama.getText());
        pst.setString(3, t_alamat.getText());
        pst.setString(4, t_nohp.getText());
        pst.setString(5, cb_gender.getSelectedItem().toString());
        

        // Eksekusi query
        pst.executeUpdate();
        JOptionPane.showMessageDialog(null, "Data berhasil disimpan ke database!");

        // Reset form
        clearForm();
        loadTableData();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Gagal menyimpan data: " + e.getMessage());
        }
     }
    
    private void loadTableData() {
    Object[] kolom = {"NIP", "NAMA", "ALAMAT", "NO_HP", "JENIS_KELAMIN"};
    tabmode = new DefaultTableModel(null, kolom);
    tbl_dataguru.setModel(tabmode);
    
    try {
        String sql = "SELECT * FROM dataguru";
        Statement stat = conn.createStatement();
        ResultSet rs = stat.executeQuery(sql);
        while (rs.next()) {
            String NIP = rs.getString("NIP");
            String NAMA = rs.getString("NAMA");
            String ALAMAT = rs.getString("ALAMAT");
            String NO_HP = rs.getString("NO_HP");
            String JENIS_KELAMIN = rs.getString("JENIS_KELAMIN");
            String[] data = {NIP, NAMA, ALAMAT, NO_HP, JENIS_KELAMIN};
            tabmode.addRow(data);
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
    }
}
    public static void main(String args[]) {
      
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DataSiswa.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        
        java.awt.EventQueue.invokeLater(() -> {
            new DataGuru().setVisible(true);
        });
    }
    private void btn_cetakActionPerformed(java.awt.event.ActionEvent evt) {                                          
    btn_cetak.setEnabled(false); // Disable button to prevent multiple clicks
    try {
        // Verify the database connection
        if (conn == null || conn.isClosed()) {
            throw new SQLException("Database connection is null or closed");
        }

        // Path ke file .jrxml
        String reportPath = "src/view/Data Guru.jrxml";
        File reportFile = new File(reportPath);

        if (!reportFile.exists()) {
            throw new JRException("File jrxml tidak ditemukan: " + reportFile.getAbsolutePath());
        }

        // Kompilasi file .jrxml menjadi JasperReport
        JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);

        // Parameter jika diperlukan
        HashMap<String, Object> parameters = new HashMap<>();
        // parameters.put("parameter_name", value); // Tambahkan jika ada

        // Isi laporan dengan data dari database
        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, conn);

        // Tampilkan laporan
        JasperViewer viewer = new JasperViewer(print, false);
        viewer.setVisible(true);
        System.out.println("Report generated successfully.");

    } catch (JRException e) {
        JOptionPane.showMessageDialog(this, "JasperReport Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Unexpected Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        e.printStackTrace();
    } finally {
        btn_cetak.setEnabled(true); // Re-enable button
        }
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new aplikasisekolahan.view.RoundedPanel(30);
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_dataguru = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        t_nip = new javax.swing.JTextField();
        t_nama = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        t_nohp = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        t_alamat = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        cb_gender = new javax.swing.JComboBox<>();
        btn_simpan = new javax.swing.JButton();
        btn_hapus = new javax.swing.JButton();
        btn_ubah = new javax.swing.JButton();
        btn_cetak = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 2, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Data Sekolah > Data Guru");

        tbl_dataguru.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Nomor Induk Pegawai", "Nama", "Nomor Telepon", "Alamat", "Jenis Kelamin"
            }
        ));
        jScrollPane1.setViewportView(tbl_dataguru);

        jLabel2.setText("Nomor Induk Pegawai");

        jLabel3.setText("Nama");

        jLabel4.setText("Nomor Telepon");

        jLabel5.setText("Alamat");

        t_alamat.setColumns(20);
        t_alamat.setRows(5);
        jScrollPane2.setViewportView(t_alamat);

        jLabel6.setText("Jenis Kelamin");

        cb_gender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Laki-laki", "Perempuan" }));

        btn_simpan.setBackground(new java.awt.Color(51, 153, 0));
        btn_simpan.setForeground(new java.awt.Color(255, 255, 255));
        btn_simpan.setText("SIMPAN");

        btn_hapus.setBackground(new java.awt.Color(204, 0, 51));
        btn_hapus.setForeground(new java.awt.Color(255, 255, 255));
        btn_hapus.setText("HAPUS");

        btn_ubah.setBackground(new java.awt.Color(0, 102, 153));
        btn_ubah.setForeground(new java.awt.Color(255, 255, 255));
        btn_ubah.setText("UBAH");

        btn_cetak.setBackground(new java.awt.Color(255, 153, 0));
        btn_cetak.setForeground(new java.awt.Color(255, 255, 255));
        btn_cetak.setText("CETAK");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 996, Short.MAX_VALUE)
                    .addComponent(t_nip)
                    .addComponent(t_nama)
                    .addComponent(t_nohp)
                    .addComponent(jScrollPane2)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(cb_gender, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(t_nip, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(t_nama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(t_nohp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cb_gender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_simpan)
                    .addComponent(btn_hapus)
                    .addComponent(btn_ubah)
                    .addComponent(btn_cetak))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents
   


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cetak;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_ubah;
    private javax.swing.JComboBox<String> cb_gender;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea t_alamat;
    private javax.swing.JTextField t_nama;
    private javax.swing.JTextField t_nip;
    private javax.swing.JTextField t_nohp;
    private javax.swing.JTable tbl_dataguru;
    // End of variables declaration//GEN-END:variables
}
