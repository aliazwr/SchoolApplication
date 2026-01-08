/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;
import koneksi.koneksi;
/**
 *
 * @author aliazwar
 */
public class Presensi extends javax.swing.JPanel {
    private final Connection conn = new koneksi().connect();

    public Presensi() {
        initComponents();
        setupTableModel();
        populateKelasComboBox();
        t_kalender.setDate(new java.util.Date()); // Set tanggal default ke hari ini (02/06/2025)
        loadSiswaToTable();
        btn_simpan.addActionListener(e -> simpanPresensi());
        btn_batal.addActionListener(e -> resetTable());
        btn_ubah.addActionListener(e -> updatePresensi());
        cb_kelas.addActionListener(e -> loadSiswaToTable());
        // Tambahkan listener untuk t_kalender agar tabel diperbarui saat tanggal berubah
        t_kalender.addPropertyChangeListener("date", evt -> loadSiswaToTable());
    }

    private void setupTableModel() {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return columnIndex >= 3 ? Boolean.class : String.class;
            }

            @Override
            public boolean isCellEditable(int row, int column) {
                return column >= 3;
            }
        };
        model.addColumn("Nomor Induk Siswa");
        model.addColumn("Nama");
        model.addColumn("Kelas");
        model.addColumn("Hadir");
        model.addColumn("Tidak Hadir");
        model.addColumn("Izin");
        model.addColumn("Sakit");
        tbl_presensi.setModel(model);

        // Tambahkan listener untuk memastikan hanya satu opsi yang dipilih
        tbl_presensi.getModel().addTableModelListener(e -> {
            int row = e.getFirstRow();
            int column = e.getColumn();
            if (column >= 3) {
                boolean value = (boolean) tbl_presensi.getValueAt(row, column);
                if (value) {
                    for (int i = 3; i < 7; i++) {
                        if (i != column) {
                            tbl_presensi.setValueAt(false, row, i);
                        }
                    }
                }
            }
        });
    }

    private void populateKelasComboBox() {
        cb_kelas.addItem("Semua Kelas");
        cb_kelas.addItem("Kelas A");
        cb_kelas.addItem("Kelas B");
        cb_kelas.addItem("Kelas C");
        cb_kelas.addItem("Kelas D");
        cb_kelas.setSelectedItem("Semua Kelas");
    }

    private void loadSiswaToTable() {
        try {
            DefaultTableModel model = (DefaultTableModel) tbl_presensi.getModel();
            model.setRowCount(0); // Reset tabel sebelum memuat data

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String selectedDate = dateFormat.format(t_kalender.getDate());
            String selectedKelas = cb_kelas.getSelectedItem().toString();

            // Ambil semua siswa terlebih dahulu
            String sqlSiswa = "SELECT siswa.NIK, siswa.NAMA, kelas.NAMA_KELAS " +
                             "FROM siswa JOIN kelas ON siswa.KELAS = kelas.ID_KELAS";
            if (!selectedKelas.equals("Semua Kelas")) {
                sqlSiswa += " WHERE kelas.NAMA_KELAS = ?";
            }

            PreparedStatement psSiswa = conn.prepareStatement(sqlSiswa);
            if (!selectedKelas.equals("Semua Kelas")) {
                psSiswa.setString(1, selectedKelas);
            }
            ResultSet rsSiswa = psSiswa.executeQuery();

            while (rsSiswa.next()) {
                String nik = rsSiswa.getString("NIK");
                String nama = rsSiswa.getString("NAMA");
                String kelas = rsSiswa.getString("NAMA_KELAS");

                // Cek status presensi untuk tanggal yang dipilih
                String sqlPresensi = "SELECT hadir, tidak_hadir, izin, sakit FROM presensi WHERE NIK = ? AND tanggal = ?";
                PreparedStatement psPresensi = conn.prepareStatement(sqlPresensi);
                psPresensi.setString(1, nik);
                psPresensi.setString(2, selectedDate);
                ResultSet rsPresensi = psPresensi.executeQuery();

                boolean hadir = false;
                boolean tidakHadir = false;
                boolean izin = false;
                boolean sakit = false;

                if (rsPresensi.next()) {
                    hadir = rsPresensi.getInt("hadir") == 1;
                    tidakHadir = rsPresensi.getInt("tidak_hadir") == 1;
                    izin = rsPresensi.getInt("izin") == 1;
                    sakit = rsPresensi.getInt("sakit") == 1;
                } else {
                    // Jika tidak ada data presensi untuk tanggal ini, set default semua false
                    hadir = false;
                    tidakHadir = false;
                    izin = false;
                    sakit = false;
                }

                model.addRow(new Object[]{nik, nama, kelas, hadir, tidakHadir, izin, sakit});

                rsPresensi.close();
                psPresensi.close();
            }

            rsSiswa.close();
            psSiswa.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal load data siswa: " + e.getMessage());
        }
    }

    private void simpanPresensi() {
        try {
            DefaultTableModel model = (DefaultTableModel) tbl_presensi.getModel();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String selectedDate = dateFormat.format(t_kalender.getDate());

            for (int i = 0; i < model.getRowCount(); i++) {
                String nik = model.getValueAt(i, 0).toString();
                String nama = model.getValueAt(i, 1).toString();
                String kelas = model.getValueAt(i, 2).toString();
                boolean hadir = (boolean) model.getValueAt(i, 3);
                boolean tidakHadir = (boolean) model.getValueAt(i, 4);
                boolean izin = (boolean) model.getValueAt(i, 5);
                boolean sakit = (boolean) model.getValueAt(i, 6);

                int hadirVal = hadir ? 1 : 0;
                int tidakHadirVal = tidakHadir ? 1 : 0;
                int izinVal = izin ? 1 : 0;
                int sakitVal = sakit ? 1 : 0;

                // Validasi bahwa hanya satu opsi yang dipilih
                int checkedCount = (hadirVal + tidakHadirVal + izinVal + sakitVal);
                if (checkedCount != 1) {
                    JOptionPane.showMessageDialog(this, "Hanya satu status yang boleh dipilih untuk NIK " + nik);
                    return;
                }

                // Cek apakah NIK sudah ada untuk tanggal tertentu
                String sqlCheck = "SELECT COUNT(*) FROM presensi WHERE NIK = ? AND tanggal = ?";
                PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
                psCheck.setString(1, nik);
                psCheck.setString(2, selectedDate);
                ResultSet rsCheck = psCheck.executeQuery();
                rsCheck.next();
                int count = rsCheck.getInt(1);
                rsCheck.close();
                psCheck.close();

                if (count > 0) {
                    // Jika NIK sudah ada untuk tanggal ini, lakukan UPDATE
                    String sqlUpdate = "UPDATE presensi SET NAMA = ?, KELAS = ?, hadir = ?, tidak_hadir = ?, izin = ?, sakit = ? WHERE NIK = ? AND tanggal = ?";
                    PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
                    psUpdate.setString(1, nama);
                    psUpdate.setString(2, kelas);
                    psUpdate.setInt(3, hadirVal);
                    psUpdate.setInt(4, tidakHadirVal);
                    psUpdate.setInt(5, izinVal);
                    psUpdate.setInt(6, sakitVal);
                    psUpdate.setString(7, nik);
                    psUpdate.setString(8, selectedDate);
                    psUpdate.executeUpdate();
                    psUpdate.close();
                } else {
                    // Jika NIK belum ada untuk tanggal ini, lakukan INSERT
                    String sqlInsert = "INSERT INTO presensi (NIK, NAMA, KELAS, hadir, tidak_hadir, izin, sakit, tanggal) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                    PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
                    psInsert.setString(1, nik);
                    psInsert.setString(2, nama);
                    psInsert.setString(3, kelas);
                    psInsert.setInt(4, hadirVal);
                    psInsert.setInt(5, tidakHadirVal);
                    psInsert.setInt(6, izinVal);
                    psInsert.setInt(7, sakitVal);
                    psInsert.setString(8, selectedDate);
                    psInsert.executeUpdate();
                    psInsert.close();
                }
            }

            JOptionPane.showMessageDialog(this, "Data presensi berhasil disimpan.");
            loadSiswaToTable(); // Refresh tabel setelah simpan
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data presensi: " + e.getMessage());
        }
    }

    private void updatePresensi() {
        try {
            DefaultTableModel model = (DefaultTableModel) tbl_presensi.getModel();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String selectedDate = dateFormat.format(t_kalender.getDate());

            for (int i = 0; i < model.getRowCount(); i++) {
                String nik = model.getValueAt(i, 0).toString();
                String nama = model.getValueAt(i, 1).toString();
                String kelas = model.getValueAt(i, 2).toString();
                boolean hadir = (boolean) model.getValueAt(i, 3);
                boolean tidakHadir = (boolean) model.getValueAt(i, 4);
                boolean izin = (boolean) model.getValueAt(i, 5);
                boolean sakit = (boolean) model.getValueAt(i, 6);

                int hadirVal = hadir ? 1 : 0;
                int tidakHadirVal = tidakHadir ? 1 : 0;
                int izinVal = izin ? 1 : 0;
                int sakitVal = sakit ? 1 : 0;

                // Validasi bahwa hanya satu opsi yang dipilih
                int checkedCount = (hadirVal + tidakHadirVal + izinVal + sakitVal);
                if (checkedCount != 1) {
                    JOptionPane.showMessageDialog(this, "Hanya satu status yang boleh dipilih untuk NIK " + nik);
                    return;
                }

                // Update data
                String sql = "UPDATE presensi SET NAMA = ?, KELAS = ?, hadir = ?, tidak_hadir = ?, izin = ?, sakit = ? WHERE NIK = ? AND tanggal = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nama);
                ps.setString(2, kelas);
                ps.setInt(3, hadirVal);
                ps.setInt(4, tidakHadirVal);
                ps.setInt(5, izinVal);
                ps.setInt(6, sakitVal);
                ps.setString(7, nik);
                ps.setString(8, selectedDate);
                ps.executeUpdate();
                ps.close();
            }

            JOptionPane.showMessageDialog(this, "Data presensi berhasil diperbarui.");
            loadSiswaToTable(); // Refresh tabel setelah update
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui data presensi: " + e.getMessage());
        }
    }

    private void resetTable() {
        loadSiswaToTable();
        JOptionPane.showMessageDialog(this, "Tabel telah direset.");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new aplikasisekolahan.view.RoundedPanel(30);
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_presensi = new javax.swing.JTable();
        btn_simpan = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();
        btn_ubah = new javax.swing.JButton();
        cb_kelas = new javax.swing.JComboBox<>();
        t_kalender = new com.toedter.calendar.JDateChooser();

        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));
        jPanel1.setForeground(new java.awt.Color(204, 204, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 2, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Data Sekolah > Presensi");

        tbl_presensi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Nomor Induk Siswa", "Nama", "Kelas", "Hadir", "Tidak Hadir", "Izin", "Sakit"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class, java.lang.Boolean.class, java.lang.Boolean.class, java.lang.Boolean.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tbl_presensi);

        btn_simpan.setBackground(new java.awt.Color(0, 204, 0));
        btn_simpan.setForeground(new java.awt.Color(255, 255, 255));
        btn_simpan.setText("SIMPAN");
        btn_simpan.setPreferredSize(new java.awt.Dimension(95, 30));
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        btn_batal.setBackground(new java.awt.Color(204, 0, 51));
        btn_batal.setForeground(new java.awt.Color(255, 255, 255));
        btn_batal.setText("BATAL");
        btn_batal.setPreferredSize(new java.awt.Dimension(95, 30));
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        btn_ubah.setBackground(new java.awt.Color(0, 51, 153));
        btn_ubah.setForeground(new java.awt.Color(255, 255, 255));
        btn_ubah.setText("UBAH");
        btn_ubah.setPreferredSize(new java.awt.Dimension(95, 30));
        btn_ubah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ubahActionPerformed(evt);
            }
        });

        cb_kelas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cb_kelasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 975, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(t_kalender, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(cb_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 101, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(16, 16, 16))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addComponent(t_kalender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(cb_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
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

    private void btn_simpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_simpanActionPerformed
     
    }//GEN-LAST:event_btn_simpanActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
    
    }//GEN-LAST:event_btn_batalActionPerformed

    private void btn_ubahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ubahActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_ubahActionPerformed

    private void cb_kelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cb_kelasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cb_kelasActionPerformed
    
        

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_ubah;
    private javax.swing.JComboBox<String> cb_kelas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser t_kalender;
    private javax.swing.JTable tbl_presensi;
    // End of variables declaration//GEN-END:variables
}
