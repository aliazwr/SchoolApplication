package view;

import java.io.File;
import java.sql.Statement;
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
    initComponents(); // Inisialisasi komponen GUI

    // Tombol cetak
    btn_cetak.addActionListener(this::btn_cetakActionPerformed);

    // Atur ComboBox Semester sesuai format yang diinginkan
    t_semester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] {
        "Ganjil (Juli - Desember)",
        "Genap (Januari - Juni)"
    }));

    // Pastikan koneksi database berhasil
    if (conn != null) {
        setupTables();       // Setup tabel database
        loadKelasCombo();    // Load pilihan kelas di comboBox
        loadSiswaTable();    // Load data siswa
        loadTransaksiTable();// Load data transaksi

        // Event listener untuk search realtime di field t_cari
        t_cari.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { searchSiswa(); }
        });

        // Event listener untuk filter berdasarkan kelas
        t_kelas.addActionListener(e -> filterByKelas());

    } else {
        JOptionPane.showMessageDialog(this, "Koneksi ke database gagal!");
    }
}

    
    private String angkaKeTerbilang(long angka) {
    String[] satuan = {"", "Satu", "Dua", "Tiga", "Empat", "Lima", "Enam", "Tujuh", "Delapan", "Sembilan", "Sepuluh", "Sebelas"};
    if (angka < 12)
        return satuan[(int) angka];
    if (angka < 20)
        return angkaKeTerbilang(angka - 10) + " Belas";
    if (angka < 100)
        return angkaKeTerbilang(angka / 10) + " Puluh " + angkaKeTerbilang(angka % 10);
    if (angka < 200)
        return "Seratus " + angkaKeTerbilang(angka - 100);
    if (angka < 1000)
        return angkaKeTerbilang(angka / 100) + " Ratus " + angkaKeTerbilang(angka % 100);
    if (angka < 2000)
        return "Seribu " + angkaKeTerbilang(angka - 1000);
    if (angka < 1000000)
        return angkaKeTerbilang(angka / 1000) + " Ribu " + angkaKeTerbilang(angka % 1000);
    if (angka < 1000000000)
        return angkaKeTerbilang(angka / 1000000) + " Juta " + angkaKeTerbilang(angka % 1000000);
    if (angka < 1000000000000L)
        return angkaKeTerbilang(angka / 1000000000) + " Milyar " + angkaKeTerbilang(angka % 1000000000);
    return "Angka terlalu besar";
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
        modelTransaksi.addColumn("Tagihan");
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
            String sql = "SELECT t.nik, t.kelas, t.bulan, t.tahun, t.tagihan, t.sisa_cicilan, t.status_pembayaran " +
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
                    rs.getInt("tagihan"),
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
    
    private int[] getBulanBySemester(String semester) {
    if (semester.contains("Ganjil")) {
        return new int[]{7, 8, 9, 10, 11, 12}; // Juli - Desember
    } else {
        return new int[]{1, 2, 3, 4, 5, 6}; // Januari - Juni
    }
}
private void generateTagihanSemester(String semester, int tahun, int nominalTagihan) {
    try {
        // Tentukan bulan berdasarkan semester
        int[] bulanSemester = semester.equalsIgnoreCase("Ganjil")
                ? new int[]{7, 8, 9, 10, 11, 12}  // Juli–Desember
                : new int[]{1, 2, 3, 4, 5, 6};     // Januari–Juni

        // Ambil semua siswa
        String sqlSiswa = "SELECT NIK, KELAS FROM siswa";
        Statement stmt = conn.createStatement();
        ResultSet rsSiswa = stmt.executeQuery(sqlSiswa);

        int totalTagihanBaru = 0;

        while (rsSiswa.next()) {
            int nik = rsSiswa.getInt("NIK");
            String kelas = rsSiswa.getString("KELAS");

            for (int bulan : bulanSemester) {
                // Cek apakah tagihan sudah ada
                String checkSql = "SELECT COUNT(*) FROM transaksi WHERE nik = ? AND bulan = ? AND tahun = ?";
                PreparedStatement psCheck = conn.prepareStatement(checkSql);
                psCheck.setInt(1, nik);
                psCheck.setString(2, String.valueOf(bulan));
                psCheck.setInt(3, tahun);
                ResultSet rsCheck = psCheck.executeQuery();
                rsCheck.next();

                if (rsCheck.getInt(1) == 0) {
                    // Belum ada → buat tagihan baru
                    String insertSql = "INSERT INTO transaksi (nik, kelas, bulan, tahun, tagihan, sisa_cicilan, status_pembayaran, bayar, terbilang, tanggal_input) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
                    PreparedStatement psInsert = conn.prepareStatement(insertSql);
                    psInsert.setInt(1, nik);
                    psInsert.setString(2, kelas);
                    psInsert.setString(3, String.valueOf(bulan));
                    psInsert.setInt(4, tahun);
                    psInsert.setInt(5, nominalTagihan);
                    psInsert.setInt(6, nominalTagihan);
                    psInsert.setString(7, "Belum Lunas");
                    psInsert.setInt(8, 0);
                    psInsert.setString(9, null);
                    psInsert.executeUpdate();
                    psInsert.close();

                    totalTagihanBaru++;
                }

                rsCheck.close();
                psCheck.close();
            }
        }

        rsSiswa.close();
        stmt.close();

        JOptionPane.showMessageDialog(this, "Tagihan semester " + semester + " tahun " + tahun +
                " berhasil dibuat untuk " + totalTagihanBaru + " bulan siswa.");

        loadTransaksiTable();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal membuat tagihan semester: " + e.getMessage());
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
        t_semester = new javax.swing.JComboBox<>();
        btn_generateTagihan = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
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
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        jScrollPane2.setViewportView(tbl_transaksi);

        jLabel4.setText("Kelas");

        t_kelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btn_simpan.setBackground(new java.awt.Color(0, 102, 153));
        btn_simpan.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        btn_simpan.setForeground(new java.awt.Color(255, 255, 255));
        btn_simpan.setText("Bayar");
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        btn_edit.setBackground(new java.awt.Color(0, 208, 0));
        btn_edit.setForeground(new java.awt.Color(255, 255, 255));
        btn_edit.setText("Edit");
        btn_edit.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_edit.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_edit.setPreferredSize(new java.awt.Dimension(90, 29));
        btn_edit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_editActionPerformed(evt);
            }
        });

        btn_hapus.setBackground(new java.awt.Color(204, 0, 51));
        btn_hapus.setForeground(new java.awt.Color(255, 255, 255));
        btn_hapus.setText("Hapus");
        btn_hapus.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_hapus.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_hapus.setPreferredSize(new java.awt.Dimension(90, 29));
        btn_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hapusActionPerformed(evt);
            }
        });

        btn_cetak.setBackground(new java.awt.Color(255, 153, 0));
        btn_cetak.setForeground(new java.awt.Color(255, 255, 255));
        btn_cetak.setText("Cetak");
        btn_cetak.setMaximumSize(new java.awt.Dimension(90, 29));
        btn_cetak.setMinimumSize(new java.awt.Dimension(90, 29));
        btn_cetak.setPreferredSize(new java.awt.Dimension(90, 29));

        t_semester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Ganjil", "Genap" }));

        btn_generateTagihan.setText("BUAT TAGIHAN");
        btn_generateTagihan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generateTagihanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(t_cari, javax.swing.GroupLayout.PREFERRED_SIZE, 500, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 258, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(164, 164, 164))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel1))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(t_bulan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(t_tahun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(t_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_generateTagihan, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(jScrollPane2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btn_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(t_semester, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(t_semester, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_generateTagihan))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_edit, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(202, Short.MAX_VALUE))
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
        int tagihan = 150000; // SPP tetap 150.000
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
        int sisa = Math.max(0, tagihan - (pembayaranSebelumnya + nominal));
        String status = sisa > 0 ? "Belum Lunas" : "Lunas";

        String sql = "UPDATE transaksi SET kelas = ?, bulan = ?, tahun = ?, tagihan = ?, sisa_cicilan = ?, status_pembayaran = ? WHERE nik = ? AND bulan = ? AND tahun = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, kelas);
        ps.setString(2, bulan);
        ps.setInt(3, tahun);
        ps.setInt(4, tagihan);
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
    String kelas = t_kelas.getSelectedItem().toString();
    String bulan = String.valueOf(t_bulan.getMonth() + 1);
    int tahun = t_tahun.getYear();
    int tagihan = 150000;
    int transaksiId = -1;
    int sisaTagihan = tagihan; // default sisa

    // Cek apakah transaksi bulan & tahun ini sudah ada
    String checkSql = "SELECT id_transaksi, bayar, sisa_cicilan FROM transaksi WHERE nik = ? AND bulan = ? AND tahun = ?";
    PreparedStatement checkPs = conn.prepareStatement(checkSql);
    checkPs.setInt(1, selectedNik);
    checkPs.setString(2, bulan);
    checkPs.setInt(3, tahun);
    ResultSet rsCheck = checkPs.executeQuery();

    if (rsCheck.next()) {
        sisaTagihan = rsCheck.getInt("sisa_cicilan");
        transaksiId = rsCheck.getInt("id_transaksi");
    }
    rsCheck.close();
    checkPs.close();

    if (sisaTagihan <= 0) {
        JOptionPane.showMessageDialog(this, "Transaksi bulan ini sudah lunas!");
        return;
    }

    // Tampilkan info sisa tagihan sebelum bayar
    String inputMessage = "Sisa tagihan bulan ini: " + sisaTagihan + "\nMasukkan nominal pembayaran:";
    String nominalStr = JOptionPane.showInputDialog(this, inputMessage, "Pembayaran", JOptionPane.QUESTION_MESSAGE);
    if (nominalStr == null || nominalStr.trim().isEmpty()) return;

    int nominal = Integer.parseInt(nominalStr);
    if (nominal <= 0 || nominal > sisaTagihan) {
        JOptionPane.showMessageDialog(this, "Nominal harus lebih dari 0 dan tidak melebihi sisa tagihan (" + sisaTagihan + ")!");
        return;
    }

    int bayarSekarang = nominal;
    int sisaBaru = sisaTagihan - bayarSekarang;
    String status = sisaBaru > 0 ? "Belum Lunas" : "Lunas";
    String nominalTerbilang = angkaKeTerbilang(bayarSekarang) + " Rupiah";

    if (transaksiId > 0) {
        // Update cicilan
        String updateSql = "UPDATE transaksi SET bayar = bayar + ?, sisa_cicilan = ?, status_pembayaran = ?, terbilang = ?, tanggal_input = NOW() WHERE id_transaksi = ?";
        PreparedStatement updatePs = conn.prepareStatement(updateSql);
        updatePs.setInt(1, bayarSekarang);
        updatePs.setInt(2, sisaBaru);
        updatePs.setString(3, status);
        updatePs.setString(4, nominalTerbilang);
        updatePs.setInt(5, transaksiId);
        updatePs.executeUpdate();
        updatePs.close();

        JOptionPane.showMessageDialog(this, "Cicilan berhasil disimpan!\nTerbilang: " + nominalTerbilang);

    } else {
        // Insert transaksi baru
        String insertSql = "INSERT INTO transaksi (nik, kelas, bulan, tahun, tagihan, bayar, sisa_cicilan, status_pembayaran, terbilang, tanggal_input) "
                         + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";
        PreparedStatement ps = conn.prepareStatement(insertSql, PreparedStatement.RETURN_GENERATED_KEYS);
        ps.setInt(1, selectedNik);
        ps.setString(2, kelas.equals("Semua") ? "Item 1" : kelas);
        ps.setString(3, bulan);
        ps.setInt(4, tahun);
        ps.setInt(5, tagihan);
        ps.setInt(6, bayarSekarang);
        ps.setInt(7, sisaBaru);
        ps.setString(8, status);
        ps.setString(9, nominalTerbilang);
        ps.executeUpdate();

        ResultSet rsId = ps.getGeneratedKeys();
        if (rsId.next()) transaksiId = rsId.getInt(1);
        rsId.close();
        ps.close();

        JOptionPane.showMessageDialog(this, "Transaksi berhasil disimpan!\nTerbilang: " + nominalTerbilang);
    }

    loadTransaksiTable();

    // Cetak kwitansi otomatis
    try {
        String reportPath = "src/view/KwitansiPembayaran.jrxml";
        File reportFile = new File(reportPath);
        if (!reportFile.exists()) {
            JOptionPane.showMessageDialog(this, "File laporan kwitansi tidak ditemukan!");
            return;
        }

        JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put("ID_TRANSAKSI", transaksiId);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, conn);
        JasperViewer.viewReport(print, false);

    } catch (JRException e) {
        JOptionPane.showMessageDialog(this, "Gagal mencetak kwitansi: " + e.getMessage());
    }

} catch (NumberFormatException e) {
    JOptionPane.showMessageDialog(this, "Nominal harus berupa angka!");
} catch (SQLException e) {
    JOptionPane.showMessageDialog(this, "Error SQL: " + e.getMessage());
}

    }//GEN-LAST:event_btn_simpanActionPerformed

    private void btn_generateTagihanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generateTagihanActionPerformed
        String semester = t_semester.getSelectedItem().toString();
    int tahun = t_tahun.getYear();
    int nominal = 150000; // nominal per bulan

    generateTagihanSemester(semester, tahun, nominal);
    }//GEN-LAST:event_btn_generateTagihanActionPerformed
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
 
private void loadTagihanSemester() {
    try {
        String pilih = (String) t_semester.getSelectedItem();
        String semester = pilih.contains("Ganjil") ? "Ganjil" : "Genap";
        int tahun = t_tahun.getYear();
        int bulanMulai = semester.equals("Ganjil") ? 7 : 1;
        int bulanSelesai = semester.equals("Ganjil") ? 12 : 6;
        int tagihan = 150000;

        // Cek apakah data semester sudah ada
        String cekSql = "SELECT COUNT(*) FROM transaksi WHERE SEMESTER=? AND TAHUN=?";
        PreparedStatement psCek = conn.prepareStatement(cekSql);
        psCek.setString(1, semester);
        psCek.setInt(2, tahun);
        ResultSet rsCek = psCek.executeQuery();
        rsCek.next();

        if (rsCek.getInt(1) == 0) {
            // Generate otomatis kalau belum ada
            String sqlSiswa = "SELECT NIK, KELAS FROM siswa";
            PreparedStatement psSiswa = conn.prepareStatement(sqlSiswa);
            ResultSet rsSiswa = psSiswa.executeQuery();

            while (rsSiswa.next()) {
                int nik = rsSiswa.getInt("NIK");
                String kelas = rsSiswa.getString("KELAS");

                for (int bulan = bulanMulai; bulan <= bulanSelesai; bulan++) {
                    String insertSql = "INSERT INTO transaksi (NIK, KELAS, BULAN, TAHUN, SEMESTER, TAGIHAN, BAYAR, SISA_CICILAN, STATUS_PEMBAYARAN) "
                                     + "VALUES (?, ?, ?, ?, ?, ?, 0, ?, 'Belum Lunas')";
                    PreparedStatement psInsert = conn.prepareStatement(insertSql);
                    psInsert.setInt(1, nik);
                    psInsert.setString(2, kelas);
                    psInsert.setString(3, String.valueOf(bulan));
                    psInsert.setInt(4, tahun);
                    psInsert.setString(5, semester);
                    psInsert.setInt(6, tagihan);
                    psInsert.setInt(7, tagihan);
                    psInsert.executeUpdate();
                    psInsert.close();
                }
            }

            rsSiswa.close();
            psSiswa.close();
            JOptionPane.showMessageDialog(this, "✅ Tagihan semester " + semester + " " + tahun + " berhasil dibuat!");
        } else {
            JOptionPane.showMessageDialog(this, "Tagihan semester " + semester + " " + tahun + " sudah ada, menampilkan data...");
        }

        // Muat data ke tabel transaksi
        String sqlLoad = "SELECT NIK, KELAS, BULAN, TAHUN, SEMESTER, TAGIHAN, BAYAR, SISA_CICILAN, STATUS_PEMBAYARAN FROM transaksi WHERE SEMESTER=? AND TAHUN=?";
        PreparedStatement psLoad = conn.prepareStatement(sqlLoad);
        psLoad.setString(1, semester);
        psLoad.setInt(2, tahun);
        ResultSet rsLoad = psLoad.executeQuery();

        modelTransaksi.setRowCount(0);
        while (rsLoad.next()) {
            modelTransaksi.addRow(new Object[]{
                rsLoad.getInt("NIK"),
                rsLoad.getString("KELAS"),
                rsLoad.getString("BULAN"),
                rsLoad.getInt("TAHUN"),
                rsLoad.getString("SEMESTER"),
                rsLoad.getInt("TAGIHAN"),
                rsLoad.getInt("BAYAR"),
                rsLoad.getInt("SISA_CICILAN"),
                rsLoad.getString("STATUS_PEMBAYARAN")
            });
        }

        rsLoad.close();
        psLoad.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        e.printStackTrace();
    }
}



        
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_cetak;
    private javax.swing.JButton btn_edit;
    private javax.swing.JButton btn_generateTagihan;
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
    private javax.swing.JComboBox<String> t_semester;
    private com.toedter.calendar.JYearChooser t_tahun;
    private javax.swing.JTable tbl_siswa;
    private javax.swing.JTable tbl_transaksi;
    // End of variables declaration//GEN-END:variables
}
