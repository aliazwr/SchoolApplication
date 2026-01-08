package view;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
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


public class Transaksi extends javax.swing.JPanel {
    private final Connection conn = new koneksi().connect();
    private DefaultTableModel modelSiswa;
    private DefaultTableModel modelTransaksi;
    private int selectedNik = -1;
    /**
     * Creates new form PresensiGuru
     */

    public Transaksi() {
        initComponents();
        
        btn_cetak.addActionListener(this::btn_cetakActionPerformed);
        
        if (conn != null) {
            setupTables();
            loadKelasCombo();
            loadSiswaTable();
            loadTransaksiTable();
            t_cari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
                public void insertUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
                public void removeUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
                public void changedUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
            });
            t_kelas.addActionListener(e -> filterByKelas());
        } else {
            JOptionPane.showMessageDialog(this, "Koneksi ke database gagal!");
        }
    }

    private void setupTables() {
        modelSiswa = new DefaultTableModel();
        modelSiswa.addColumn("NIK");
        modelSiswa.addColumn("Nama");
        modelSiswa.addColumn("Kelas");
        tbl_siswa.setModel(modelSiswa);

        modelTransaksi = new DefaultTableModel();
        modelTransaksi.addColumn("NIK");
        modelTransaksi.addColumn("Kelas");
        modelTransaksi.addColumn("Bulan");
        modelTransaksi.addColumn("Tahun");
        modelTransaksi.addColumn("Jumlah");
        modelTransaksi.addColumn("Sisa Cicilan");
        modelTransaksi.addColumn("Status");
        tbl_transaksi.setModel(modelTransaksi);
    }

    private void loadKelasCombo() {
        try {
            String sql = "SELECT ID_KELAS FROM kelas";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            t_kelas.removeAllItems();
            t_kelas.addItem("Semua");
            while (rs.next()) {
                t_kelas.addItem(rs.getString("ID_KELAS"));
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void loadSiswaTable() {
        try {
            String sql = "SELECT NIK, NAMA, KELAS FROM siswa";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            modelSiswa.setRowCount(0);
            while (rs.next()) {
                modelSiswa.addRow(new Object[]{
                    rs.getInt("NIK"),
                    rs.getString("NAMA"),
                    rs.getString("KELAS")
                });
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void loadTransaksiTable() {
        try {
            String sql = "SELECT t.nik, t.kelas, t.bulan, t.tahun, t.jumlah, t.sisa_cicilan, t.status_pembayaran " +
                        "FROM transaksi t WHERE t.nik = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, selectedNik == -1 ? 0 : selectedNik); // Tampilkan transaksi untuk NIK yang dipilih
            ResultSet rs = ps.executeQuery();
            modelTransaksi.setRowCount(0);
            while (rs.next()) {
                modelTransaksi.addRow(new Object[]{
                    rs.getInt("nik"),
                    rs.getString("kelas"),
                    rs.getString("bulan"),
                    rs.getInt("tahun"),
                    rs.getInt("jumlah"),
                    rs.getInt("sisa_cicilan"),
                    rs.getString("status_pembayaran")
                });
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void searchSiswa() {
        String cari = t_cari.getText();
        try {
            String sql = "SELECT NIK, NAMA, KELAS FROM siswa WHERE NIK LIKE ? OR NAMA LIKE ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, "%" + cari + "%");
            ps.setString(2, "%" + cari + "%");
            ResultSet rs = ps.executeQuery();
            modelSiswa.setRowCount(0);
            while (rs.next()) {
                modelSiswa.addRow(new Object[]{
                    rs.getInt("NIK"),
                    rs.getString("NAMA"),
                    rs.getString("KELAS")
                });
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void filterByKelas() {
        String kelas = t_kelas.getSelectedItem().toString();
        try {
            String sql = "SELECT NIK, NAMA, KELAS FROM siswa WHERE KELAS = ? OR ? = 'Semua'";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, kelas.equals("Semua") ? "" : kelas);
            ps.setString(2, kelas);
            ResultSet rs = ps.executeQuery();
            modelSiswa.setRowCount(0);
            while (rs.next()) {
                modelSiswa.addRow(new Object[]{
                    rs.getInt("NIK"),
                    rs.getString("NAMA"),
                    rs.getString("KELAS")
                });
            }
            rs.close();
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new aplikasisekolahan.view.RoundedPanel(30);
        jLabel1 = new javax.swing.JLabel();
        t_cari = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_siswa = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_transaksi = new javax.swing.JTable();
        jLabel4 = new javax.swing.JLabel();
        t_kelas = new javax.swing.JComboBox<>();
        t_bulan = new com.toedter.calendar.JMonthChooser();
        t_tahun = new com.toedter.calendar.JYearChooser();
        btn_simpan = new javax.swing.JButton();
        btn_edit = new javax.swing.JButton();
        btn_hapus = new javax.swing.JButton();
        btn_cetak = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(102, 102, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(983, 669));

        jLabel1.setFont(new java.awt.Font("SansSerif", 2, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Data Sekolah > Transaksi");

        jLabel3.setText("Cari Data ");

        tbl_siswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null}
            },
            new String [] {
                "Title 1"
            }
        ));
        tbl_siswa.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_siswaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_siswa);

        tbl_transaksi.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tbl_transaksi);

        jLabel4.setText("Kelas");

        t_kelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btn_simpan.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        btn_simpan.setText("Bayar");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        btn_edit.setText("Edit");
        btn_edit.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_edit.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_edit.setPreferredSize(new java.awt.Dimension(90, 29));
        btn_edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editActionPerformed(evt);
            }
        });

        btn_hapus.setBackground(new java.awt.Color(255, 255, 255));
        btn_hapus.setText("Hapus");
        btn_hapus.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_hapus.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_hapus.setPreferredSize(new java.awt.Dimension(90, 29));
        btn_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hapusActionPerformed(evt);
            }
        });

        btn_cetak.setText("Cetak");
        btn_cetak.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_cetak.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_cetak.setPreferredSize(new java.awt.Dimension(90, 29));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel1))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(t_bulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(t_tahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(t_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(t_cari, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 258, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(164, 164, 164))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1))
                        .addContainerGap())
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(btn_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(24, 24, 24)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(2, 2, 2)
                        .addComponent(t_cari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(t_bulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(t_tahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(t_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(246, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 961, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 696, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tbl_siswaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_siswaMouseClicked
        int row = tbl_siswa.getSelectedRow();
        if (row != -1) {
            selectedNik = (int) modelSiswa.getValueAt(row, 0);
            t_kelas.setSelectedItem(modelSiswa.getValueAt(row, 2));
            filterByKelas();
            loadTransaksiTable(); // Perbarui tabel transaksi berdasarkan NIK yang dipilih
        }
    }//GEN-LAST:event_tbl_siswaMouseClicked

    private void btn_editActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_editActionPerformed
        int row = tbl_transaksi.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data untuk diedit!");
        return;
    }

    try {
        int nik = (int) modelTransaksi.getValueAt(row, 0);
        String kelas = (String) modelTransaksi.getValueAt(row, 1);
        String bulan = JOptionPane.showInputDialog("Bulan Baru:", modelTransaksi.getValueAt(row, 2));
        int tahun = Integer.parseInt(JOptionPane.showInputDialog("Tahun Baru:", modelTransaksi.getValueAt(row, 3)));
        int jumlah = 150000; // SPP tetap 150.000
        String nominalStr = JOptionPane.showInputDialog("Masukkan nominal pembayaran (maksimum 150.000):", 
            (int) modelTransaksi.getValueAt(row, 4) - (int) modelTransaksi.getValueAt(row, 5));
        if (nominalStr == null || nominalStr.trim().isEmpty()) return;
        int nominal = Integer.parseInt(nominalStr);
        if (nominal > 150000 || nominal < 0) {
            JOptionPane.showMessageDialog(this, "Nominal harus antara 0 dan 150.000!");
            return;
        }

        // Hitung sisa berdasarkan pembayaran baru
        int pembayaranSebelumnya = (int) modelTransaksi.getValueAt(row, 4) - (int) modelTransaksi.getValueAt(row, 5);
        int sisa = Math.max(0, jumlah - (pembayaranSebelumnya + nominal));
        String status = sisa > 0 ? "Belum Lunas" : "Lunas";

        String sql = "UPDATE transaksi SET kelas = ?, bulan = ?, tahun = ?, jumlah = ?, sisa_cicilan = ?, status_pembayaran = ? WHERE nik = ? AND bulan = ? AND tahun = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kelas);
        ps.setString(2, bulan);
        ps.setInt(3, tahun);
        ps.setInt(4, jumlah);
        ps.setInt(5, sisa);
        ps.setString(6, status);
        ps.setInt(7, nik);
        ps.setString(8, (String) modelTransaksi.getValueAt(row, 2));
        ps.setInt(9, (int) modelTransaksi.getValueAt(row, 3));
        ps.executeUpdate();
        ps.close();

        JOptionPane.showMessageDialog(this, "Data Diperbarui!");
        loadTransaksiTable();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Input harus angka!");
    }
    }//GEN-LAST:event_btn_editActionPerformed

    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hapusActionPerformed
        int row = tbl_transaksi.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data untuk dihapus!");
            return;
        }

        if (JOptionPane.showConfirmDialog(this, "Yakin hapus data?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                int nik = (int) modelTransaksi.getValueAt(row, 0);
                String bulan = (String) modelTransaksi.getValueAt(row, 2);
                int tahun = (int) modelTransaksi.getValueAt(row, 3);

                String sql = "DELETE FROM transaksi WHERE nik = ? AND bulan = ? AND tahun = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setInt(1, nik);
                ps.setString(2, bulan);
                ps.setInt(3, tahun);
                ps.executeUpdate();
                ps.close();

                JOptionPane.showMessageDialog(this, "Data Dihapus!");
                loadTransaksiTable();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        
        
    }//GEN-LAST:event_btn_hapusActionPerformed
    }
    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
        if (selectedNik == -1) {
            JOptionPane.showMessageDialog(this, "Pilih siswa terlebih dahulu!");
            return;
        }
        try {
            String nominalStr = JOptionPane.showInputDialog(this, "Masukkan nominal pembayaran (maksimum 150.000):", "Pembayaran", JOptionPane.QUESTION_MESSAGE);
            if (nominalStr == null || nominalStr.trim().isEmpty()) return;
            int nominal = Integer.parseInt(nominalStr);
            if (nominal > 150000 || nominal < 0) {
                JOptionPane.showMessageDialog(this, "Nominal harus antara 0 dan 150.000!");
                return;
            }

            String kelas = t_kelas.getSelectedItem().toString();
            String bulan = String.valueOf(t_bulan.getMonth() + 1); // 1-12
            int tahun = t_tahun.getYear();
            int jumlah = 150000; // SPP tetap 150.000 per bulan
            int sisa = jumlah - nominal;
            String status = sisa > 0 ? "Belum Lunas" : "Lunas";

            // Validasi NIK ada di tabel siswa (sudah dipilih)
            String checkSql = "SELECT COUNT(*) FROM transaksi WHERE nik = ? AND bulan = ? AND tahun = ?";
            PreparedStatement checkPs = conn.prepareStatement(checkSql);
            checkPs.setInt(1, selectedNik);
            checkPs.setString(2, bulan);
            checkPs.setInt(3, tahun);
            ResultSet rs = checkPs.executeQuery();
            rs.next();
            if (rs.getInt(1) > 0) {
                JOptionPane.showMessageDialog(this, "Transaksi untuk bulan ini sudah ada!");
                rs.close();
                checkPs.close();
                return;
            }
            rs.close();
            checkPs.close();

            String sql = "INSERT INTO transaksi (nik, kelas, bulan, tahun, jumlah, sisa_cicilan, status_pembayaran) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, selectedNik);
            ps.setString(2, kelas.equals("Semua") ? "Item 1" : kelas);
            ps.setString(3, bulan);
            ps.setInt(4, tahun);
            ps.setInt(5, jumlah);
            ps.setInt(6, sisa);
            ps.setString(7, status);
            ps.executeUpdate();
            ps.close();

            JOptionPane.showMessageDialog(this, "Transaksi Disimpan!");
            loadTransaksiTable();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nominal harus berupa angka!");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btn_simpanActionPerformed
    private void btn_cetakActionPerformed(java.awt.event.ActionEvent evt) {                                          
    btn_cetak.setEnabled(false); // Disable button to prevent multiple clicks
    try {
        // Verify the database connection
        if (conn == null || conn.isClosed()) {
            throw new SQLException("Database connection is null or closed");
        }

        // Path ke file .jrxml
        String reportPath = "src/view/Data Transaksi.jrxml";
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
        
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cetak;
    private javax.swing.JButton btn_edit;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private com.toedter.calendar.JMonthChooser t_bulan;
    private javax.swing.JTextField t_cari;
    private javax.swing.JComboBox<String> t_kelas;
    private com.toedter.calendar.JYearChooser t_tahun;
    private javax.swing.JTable tbl_siswa;
    private javax.swing.JTable tbl_transaksi;
    // End of variables declaration//GEN-END:variables
}
