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
import java.awt.Color;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import koneksi.koneksi;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;
import static org.codehaus.groovy.ast.tools.GeneralUtils.params;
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
        t_kalender.setDate(new java.util.Date()); 
        loadSiswaToTable();
        btn_simpan.addActionListener(e -> simpanPresensi());
        btn_batal.addActionListener(e -> resetTable());
        btn_ubah.addActionListener(e -> updatePresensi());
        cb_kelas.addActionListener(e -> loadSiswaToTable());
        ListGuruMurid.addActionListener(e -> loadSiswaToTable());
        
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
        model.setRowCount(0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        String selectedDate = dateFormat.format(t_kalender.getDate());

        String tipe = ListGuruMurid.getSelectedItem().toString(); // Siswa/i atau Guru

        String sqlData;
        if (tipe.equals("Guru")) {
            
            sqlData = "SELECT NIP AS ID, NAMA FROM dataguru";
        } else {
            
            if (cb_kelas.getSelectedItem().toString().equals("Semua Kelas")) {
                sqlData = "SELECT siswa.NIK AS ID, siswa.NAMA, kelas.NAMA_KELAS AS ID_KELAS " +
                          "FROM siswa JOIN kelas ON siswa.KELAS = kelas.ID_KELAS";
            } else {
                sqlData = "SELECT siswa.NIK AS ID, siswa.NAMA, kelas.NAMA_KELAS AS ID_KELAS " +
                          "FROM siswa JOIN kelas ON siswa.KELAS = kelas.ID_KELAS " +
                          "WHERE kelas.NAMA_KELAS = ?";
            }
        }

        PreparedStatement psData = conn.prepareStatement(sqlData);

        
        if (!tipe.equals("Guru") && !cb_kelas.getSelectedItem().toString().equals("Semua Kelas")) {
            psData.setString(1, cb_kelas.getSelectedItem().toString());
        }

        ResultSet rsData = psData.executeQuery();

        while (rsData.next()) {
            String id = rsData.getString("ID");
            String nama = rsData.getString("NAMA");
            String kelas = tipe.equals("Guru") ? "-" : rsData.getString("ID_KELAS");

            String sqlCheck = "SELECT hadir, tidak_hadir, izin, sakit FROM presensi WHERE NIK = ? AND tanggal = ? AND TIPE = ?";
            PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
            psCheck.setString(1, id);
            psCheck.setString(2, selectedDate);
            psCheck.setString(3, tipe.equals("Guru") ? "guru" : "siswa");
            ResultSet rsCheck = psCheck.executeQuery();

            boolean hadir = false, tidakHadir = false, izin = false, sakit = false;
            if (rsCheck.next()) {
                hadir = rsCheck.getInt("hadir") == 1;
                tidakHadir = rsCheck.getInt("tidak_hadir") == 1;
                izin = rsCheck.getInt("izin") == 1;
                sakit = rsCheck.getInt("sakit") == 1;
            }

            model.addRow(new Object[]{id, nama, kelas, hadir, tidakHadir, izin, sakit});

            rsCheck.close();
            psCheck.close();
        }

        rsData.close();
        psData.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
    }
}



    private void simpanPresensi() {
        try {
            DefaultTableModel model = (DefaultTableModel) tbl_presensi.getModel();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            String selectedDate = dateFormat.format(t_kalender.getDate());
            
            String tipe = ListGuruMurid.getSelectedItem().toString().equals("Guru") ? "guru" : "siswa";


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
                // UPDATE
                String sqlUpdate = "UPDATE presensi SET NAMA = ?, KELAS = ?, hadir = ?, tidak_hadir = ?, izin = ?, sakit = ?, TIPE = ? WHERE NIK = ? AND tanggal = ?";
                PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
                psUpdate.setString(1, nama);
                psUpdate.setString(2, kelas);
                psUpdate.setInt(3, hadirVal);
                psUpdate.setInt(4, tidakHadirVal);
                psUpdate.setInt(5, izinVal);
                psUpdate.setInt(6, sakitVal);
                psUpdate.setString(7, tipe);
                psUpdate.setString(8, nik);
                psUpdate.setString(9, selectedDate);
                psUpdate.executeUpdate();
                psUpdate.close();
            } else {
                // INSERT
                String sqlInsert = "INSERT INTO presensi (NIK, NAMA, KELAS, hadir, tidak_hadir, izin, sakit, tanggal, TIPE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement psInsert = conn.prepareStatement(sqlInsert);
                psInsert.setString(1, nik);
                psInsert.setString(2, nama);
                psInsert.setString(3, kelas);
                psInsert.setInt(4, hadirVal);
                psInsert.setInt(5, tidakHadirVal);
                psInsert.setInt(6, izinVal);
                psInsert.setInt(7, sakitVal);
                psInsert.setString(8, selectedDate);
                psInsert.setString(9, tipe); 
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
            
            String tipe = ListGuruMurid.getSelectedItem().toString().equals("Guru") ? "guru" : "siswa";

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
               String sql = "UPDATE presensi SET NAMA = ?, KELAS = ?, hadir = ?, tidak_hadir = ?, izin = ?, sakit = ?, TIPE = ? WHERE NIK = ? AND tanggal = ?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, nama);
                ps.setString(2, kelas);
                ps.setInt(3, hadirVal);
                ps.setInt(4, tidakHadirVal);
                ps.setInt(5, izinVal);
                ps.setInt(6, sakitVal);
                ps.setString(7, tipe);
                ps.setString(8, nik);
                ps.setString(9, selectedDate);

            }

            JOptionPane.showMessageDialog(this, "Data presensi berhasil diperbarui.");
            loadSiswaToTable(); // Refresh tabel setelah update
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui data presensi: " + e.getMessage());
        }
    }
  
    private void btn_cetakActionPerformed(java.awt.event.ActionEvent evt) {
    btn_cetak.setEnabled(false);
    try {
        if (conn == null || conn.isClosed()) {
            throw new SQLException("Database connection is null or closed");
        }

        String reportPath = "src/view/Data Presensi.jrxml";
        File reportFile = new File(reportPath);

        if (!reportFile.exists()) {
            throw new JRException("File jrxml tidak ditemukan: " + reportFile.getAbsolutePath());
        }

        String tipe = ListGuruMurid.getSelectedItem().toString().equals("Guru") ? "guru" : "siswa";

        String kelasInput = cb_kelas.getSelectedItem().toString();
        String kelas;

        if (tipe.equals("guru") || kelasInput.equals("Semua Kelas")) {
            kelas = "-";
        } else {
            kelas = kelasInput.replace("Kelas ", "");  // "Kelas A" -> "A"
        }

        System.out.println("=== DEBUG LAPORAN PRESENSI ===");
        System.out.println("Tipe: " + tipe);
        System.out.println("Kelas input: " + kelasInput);
        System.out.println("kelas_param yg dikirim: " + kelas);
        System.out.println("===============================");

        JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);

        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put("tipe_param", tipe);
        parameters.put("kelas_param", kelas);

        JasperPrint print = JasperFillManager.fillReport(jasperReport, parameters, conn);

        JasperViewer viewer = new JasperViewer(print, false);
        viewer.setVisible(true);
        viewer.toFront();
        viewer.requestFocus();

        System.out.println("Report generated successfully.");

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        e.printStackTrace();
    } finally {
        btn_cetak.setEnabled(true);
    }
}




    private void resetTable() {
        loadSiswaToTable();
        JOptionPane.showMessageDialog(this, "Tabel telah direset.");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pn_presensi = new aplikasisekolahan.view.RoundedPanel(30);
        t_kalender = new com.toedter.calendar.JDateChooser();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_presensi = new javax.swing.JTable();
        btn_ubah = new javax.swing.JButton();
        cb_kelas = new javax.swing.JComboBox<>();
        btn_batal = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btn_simpan = new javax.swing.JButton();
        ListGuruMurid = new javax.swing.JComboBox<>();
        btn_cetak = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new java.awt.BorderLayout());

        pn_presensi.setBackground(new java.awt.Color(255, 255, 255));
        pn_presensi.setForeground(new java.awt.Color(255, 255, 255));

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

        btn_batal.setBackground(new java.awt.Color(204, 0, 51));
        btn_batal.setForeground(new java.awt.Color(255, 255, 255));
        btn_batal.setText("BATAL");
        btn_batal.setPreferredSize(new java.awt.Dimension(95, 30));
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("SansSerif", 2, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Data Sekolah > Presensi");

        btn_simpan.setBackground(new java.awt.Color(0, 204, 0));
        btn_simpan.setForeground(new java.awt.Color(255, 255, 255));
        btn_simpan.setText("SIMPAN");
        btn_simpan.setPreferredSize(new java.awt.Dimension(95, 30));
        btn_simpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_simpanActionPerformed(evt);
            }
        });

        ListGuruMurid.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "siswa", "guru", " " }));

        btn_cetak.setBackground(new java.awt.Color(255, 153, 0));
        btn_cetak.setForeground(new java.awt.Color(255, 255, 255));
        btn_cetak.setText("CETAK");

        javax.swing.GroupLayout pn_presensiLayout = new javax.swing.GroupLayout(pn_presensi);
        pn_presensi.setLayout(pn_presensiLayout);
        pn_presensiLayout.setHorizontalGroup(
            pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_presensiLayout.createSequentialGroup()
                .addGroup(pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_presensiLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1))
                    .addGroup(pn_presensiLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(pn_presensiLayout.createSequentialGroup()
                                .addComponent(t_kalender, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cb_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 213, Short.MAX_VALUE)
                                .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
            .addGroup(pn_presensiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ListGuruMurid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pn_presensiLayout.setVerticalGroup(
            pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_presensiLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(52, 52, 52)
                .addComponent(ListGuruMurid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(t_kalender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pn_presensiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cb_kelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_ubah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_simpan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_cetak)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 507, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(pn_presensi, java.awt.BorderLayout.CENTER);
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
    private javax.swing.JComboBox<String> ListGuruMurid;
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_cetak;
    private javax.swing.JButton btn_simpan;
    private javax.swing.JButton btn_ubah;
    private javax.swing.JComboBox<String> cb_kelas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel pn_presensi;
    private com.toedter.calendar.JDateChooser t_kalender;
    private javax.swing.JTable tbl_presensi;
    // End of variables declaration//GEN-END:variables
}
