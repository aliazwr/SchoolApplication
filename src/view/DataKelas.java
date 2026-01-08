package view;

import java.awt.Color;
import java.io.File;
import java.sql.Connection;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.view.JasperViewer;

public class DataKelas extends javax.swing.JPanel {

    private final Connection conn = new koneksi().connect();

    public DataKelas() {
        initComponents();
        btn_cetak.addActionListener(this::btn_cetakActionPerformed);

        tampilDataBerdasarkanKelas("A");
        tampilWaliKelas("A");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pn_utama = new aplikasisekolahan.view.RoundedPanel(30)
        ;
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pn_dasarA = new aplikasisekolahan.view.RoundedPanel(30);
        pn_kelasA = new aplikasisekolahan.view.RoundedPanel(30)
        ;
        pn_line = new aplikasisekolahan.view.RoundedPanel(30);
        btn_KelasA = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        pn_dasarC = new aplikasisekolahan.view.RoundedPanel(30);
        pn_kelasC = new aplikasisekolahan.view.RoundedPanel(30)
        ;
        pn_line1 = new aplikasisekolahan.view.RoundedPanel(30);
        btn_KelasC = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        pn_dasarD = new aplikasisekolahan.view.RoundedPanel(30);
        pn_kelasD = new aplikasisekolahan.view.RoundedPanel(30)
        ;
        pn_line2 = new aplikasisekolahan.view.RoundedPanel(30);
        btn_KelasD = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        pn_dasarB = new aplikasisekolahan.view.RoundedPanel(30);
        pn_kelasB = new aplikasisekolahan.view.RoundedPanel(30)
        ;
        pn_line3 = new aplikasisekolahan.view.RoundedPanel(30);
        btn_KelasB = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tbl_walikelas = new javax.swing.JTable();
        btn_cetak = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(1008, 743));

        pn_utama.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("SansSerif", 2, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Data Sekolah > Data Kelas");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nomor induk Siswa", "Nama", "Alamat", "Jenis Kelamin", "Tempat, Tangal, Lahir", "Kelas"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        pn_dasarA.setBackground(new java.awt.Color(0, 153, 204));

        pn_kelasA.setBackground(new java.awt.Color(255, 255, 255));
        pn_kelasA.setForeground(new java.awt.Color(255, 255, 255));

        pn_line.setBackground(new java.awt.Color(255, 255, 255));

        btn_KelasA.setBackground(new java.awt.Color(0, 0, 0));
        btn_KelasA.setFont(new java.awt.Font("SansSerif", 3, 18)); // NOI18N
        btn_KelasA.setText("KELAS A");
        btn_KelasA.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_KelasAMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KelasAMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KelasAMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_lineLayout = new javax.swing.GroupLayout(pn_line);
        pn_line.setLayout(pn_lineLayout);
        pn_lineLayout.setHorizontalGroup(
            pn_lineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_lineLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btn_KelasA, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        pn_lineLayout.setVerticalGroup(
            pn_lineLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_lineLayout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(btn_KelasA, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jLabel4.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout pn_kelasALayout = new javax.swing.GroupLayout(pn_kelasA);
        pn_kelasA.setLayout(pn_kelasALayout);
        pn_kelasALayout.setHorizontalGroup(
            pn_kelasALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kelasALayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_line, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pn_kelasALayout.setVerticalGroup(
            pn_kelasALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pn_kelasALayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_line, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pn_dasarALayout = new javax.swing.GroupLayout(pn_dasarA);
        pn_dasarA.setLayout(pn_dasarALayout);
        pn_dasarALayout.setHorizontalGroup(
            pn_dasarALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarALayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        pn_dasarALayout.setVerticalGroup(
            pn_dasarALayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarALayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pn_dasarC.setBackground(new java.awt.Color(0, 153, 204));

        pn_kelasC.setBackground(new java.awt.Color(255, 255, 255));
        pn_kelasC.setForeground(new java.awt.Color(255, 255, 255));

        pn_line1.setBackground(new java.awt.Color(255, 255, 255));

        btn_KelasC.setBackground(new java.awt.Color(0, 0, 0));
        btn_KelasC.setFont(new java.awt.Font("SansSerif", 3, 18)); // NOI18N
        btn_KelasC.setText("KELAS C");
        btn_KelasC.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_KelasCMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KelasCMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KelasCMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_line1Layout = new javax.swing.GroupLayout(pn_line1);
        pn_line1.setLayout(pn_line1Layout);
        pn_line1Layout.setHorizontalGroup(
            pn_line1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_line1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btn_KelasC, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        pn_line1Layout.setVerticalGroup(
            pn_line1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_line1Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(btn_KelasC, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jLabel5.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout pn_kelasCLayout = new javax.swing.GroupLayout(pn_kelasC);
        pn_kelasC.setLayout(pn_kelasCLayout);
        pn_kelasCLayout.setHorizontalGroup(
            pn_kelasCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kelasCLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_line1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pn_kelasCLayout.setVerticalGroup(
            pn_kelasCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pn_kelasCLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_line1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pn_dasarCLayout = new javax.swing.GroupLayout(pn_dasarC);
        pn_dasarC.setLayout(pn_dasarCLayout);
        pn_dasarCLayout.setHorizontalGroup(
            pn_dasarCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarCLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        pn_dasarCLayout.setVerticalGroup(
            pn_dasarCLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarCLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pn_dasarD.setBackground(new java.awt.Color(0, 153, 204));

        pn_kelasD.setBackground(new java.awt.Color(255, 255, 255));
        pn_kelasD.setForeground(new java.awt.Color(255, 255, 255));

        pn_line2.setBackground(new java.awt.Color(255, 255, 255));

        btn_KelasD.setBackground(new java.awt.Color(0, 0, 0));
        btn_KelasD.setFont(new java.awt.Font("SansSerif", 3, 18)); // NOI18N
        btn_KelasD.setText("KELAS D");
        btn_KelasD.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_KelasDMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KelasDMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KelasDMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_line2Layout = new javax.swing.GroupLayout(pn_line2);
        pn_line2.setLayout(pn_line2Layout);
        pn_line2Layout.setHorizontalGroup(
            pn_line2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_line2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btn_KelasD, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        pn_line2Layout.setVerticalGroup(
            pn_line2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_line2Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(btn_KelasD, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jLabel6.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout pn_kelasDLayout = new javax.swing.GroupLayout(pn_kelasD);
        pn_kelasD.setLayout(pn_kelasDLayout);
        pn_kelasDLayout.setHorizontalGroup(
            pn_kelasDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kelasDLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_line2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pn_kelasDLayout.setVerticalGroup(
            pn_kelasDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pn_kelasDLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_line2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pn_dasarDLayout = new javax.swing.GroupLayout(pn_dasarD);
        pn_dasarD.setLayout(pn_dasarDLayout);
        pn_dasarDLayout.setHorizontalGroup(
            pn_dasarDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarDLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        pn_dasarDLayout.setVerticalGroup(
            pn_dasarDLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarDLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        pn_dasarB.setBackground(new java.awt.Color(0, 153, 204));

        pn_kelasB.setBackground(new java.awt.Color(255, 255, 255));
        pn_kelasB.setForeground(new java.awt.Color(255, 255, 255));

        pn_line3.setBackground(new java.awt.Color(255, 255, 255));

        btn_KelasB.setBackground(new java.awt.Color(0, 0, 0));
        btn_KelasB.setFont(new java.awt.Font("SansSerif", 3, 18)); // NOI18N
        btn_KelasB.setText("KELAS B");
        btn_KelasB.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_KelasBMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn_KelasBMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn_KelasBMouseExited(evt);
            }
        });

        javax.swing.GroupLayout pn_line3Layout = new javax.swing.GroupLayout(pn_line3);
        pn_line3.setLayout(pn_line3Layout);
        pn_line3Layout.setHorizontalGroup(
            pn_line3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_line3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(btn_KelasB, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        pn_line3Layout.setVerticalGroup(
            pn_line3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_line3Layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addComponent(btn_KelasB, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14))
        );

        jLabel7.setBackground(new java.awt.Color(0, 0, 0));

        javax.swing.GroupLayout pn_kelasBLayout = new javax.swing.GroupLayout(pn_kelasB);
        pn_kelasB.setLayout(pn_kelasBLayout);
        pn_kelasBLayout.setHorizontalGroup(
            pn_kelasBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kelasBLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pn_line3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        pn_kelasBLayout.setVerticalGroup(
            pn_kelasBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(pn_kelasBLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_line3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pn_dasarBLayout = new javax.swing.GroupLayout(pn_dasarB);
        pn_dasarB.setLayout(pn_dasarBLayout);
        pn_dasarBLayout.setHorizontalGroup(
            pn_dasarBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarBLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        pn_dasarBLayout.setVerticalGroup(
            pn_dasarBLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarBLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(pn_kelasB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        tbl_walikelas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null}
            },
            new String [] {
                "Nama Wali Kelas"
            }
        ));
        jScrollPane2.setViewportView(tbl_walikelas);

        btn_cetak.setBackground(new java.awt.Color(255, 153, 0));
        btn_cetak.setFont(new java.awt.Font("Lucida Grande", 0, 18)); // NOI18N
        btn_cetak.setText("CETAK");
        btn_cetak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cetakActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pn_utamaLayout = new javax.swing.GroupLayout(pn_utama);
        pn_utama.setLayout(pn_utamaLayout);
        pn_utamaLayout.setHorizontalGroup(
            pn_utamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_utamaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_utamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane1)
                    .addGroup(pn_utamaLayout.createSequentialGroup()
                        .addComponent(pn_dasarA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(62, 62, 62)
                        .addComponent(pn_dasarB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(52, 52, 52)
                        .addComponent(pn_dasarC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50)
                        .addComponent(pn_dasarD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_utamaLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(pn_utamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btn_cetak, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        pn_utamaLayout.setVerticalGroup(
            pn_utamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_utamaLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(9, 9, 9)
                .addGroup(pn_utamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(pn_dasarB, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_dasarA, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_dasarC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pn_dasarD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_cetak, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pn_utama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pn_utama, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void tampilDataBerdasarkanKelas(String kelas) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Nomor Induk Siswa");
        model.addColumn("Nama");
        model.addColumn("Alamat");
        model.addColumn("Jenis_Kelamin");
        model.addColumn("Tempat, Tanggal Lahir");
        model.addColumn("Kelas");

        try {
            String sql = "SELECT * FROM siswa WHERE KELAS = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kelas);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("NIK"),
                    rs.getString("NAMA"),
                    rs.getString("ALAMAT"),
                    rs.getString("JENIS_KELAMIN"),
                    rs.getString("TTL"),
                    rs.getString("KELAS")
                });
            }

            jTable1.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan data: " + e.getMessage());
        }
    }

    private void tampilWaliKelas(String kelas) {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Wali Kelas");

        try {
            String sql = "SELECT NAMA FROM dataguru WHERE ID_KELAS = ?";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, kelas);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("NAMA"),});
            }

            tbl_walikelas.setModel(model);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal menampilkan wali kelas: " + e.getMessage());
        }
    }

    
    private String kelasDipilih = "A";


    private void btn_KelasAMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasAMouseClicked
        pn_kelasA.setBackground(new Color(240, 240, 240));
        pn_line.setBackground(new Color(65, 105, 225));
        tampilDataBerdasarkanKelas("A");
        tampilWaliKelas("A");
        kelasDipilih = "A"; // 
        tampilDataBerdasarkanKelas(kelasDipilih); 
    }//GEN-LAST:event_btn_KelasAMouseClicked

    private void btn_KelasAMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasAMouseEntered
        pn_kelasA.setBackground(new Color(250, 250, 250));
        pn_line.setBackground(new Color(65, 105, 225));
    }//GEN-LAST:event_btn_KelasAMouseEntered

    private void btn_KelasAMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasAMouseExited
        pn_kelasA.setBackground(new Color(255, 255, 255));
        pn_line.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_KelasAMouseExited

    private void btn_KelasCMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasCMouseClicked
        pn_kelasC.setBackground(new Color(240, 240, 240));
        pn_line1.setBackground(new Color(65, 105, 225));
        tampilDataBerdasarkanKelas("C");
        tampilWaliKelas("C");
        kelasDipilih = "C"; // 
        tampilDataBerdasarkanKelas(kelasDipilih); 
    }//GEN-LAST:event_btn_KelasCMouseClicked

    private void btn_KelasCMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasCMouseEntered
        pn_kelasC.setBackground(new Color(250, 250, 250));
        pn_line1.setBackground(new Color(65, 105, 225));
    }//GEN-LAST:event_btn_KelasCMouseEntered

    private void btn_KelasCMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasCMouseExited
        pn_kelasC.setBackground(new Color(255, 255, 255));
        pn_line1.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_KelasCMouseExited

    private void btn_KelasDMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasDMouseClicked
        pn_kelasD.setBackground(new Color(240, 240, 240));
        pn_line2.setBackground(new Color(65, 105, 225));
        tampilDataBerdasarkanKelas("D");
        tampilWaliKelas("D");
        kelasDipilih = "D"; // 
        tampilDataBerdasarkanKelas(kelasDipilih); 
    }//GEN-LAST:event_btn_KelasDMouseClicked

    private void btn_KelasDMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasDMouseEntered
        pn_kelasD.setBackground(new Color(250, 250, 250));
        pn_line2.setBackground(new Color(65, 105, 225));
    }//GEN-LAST:event_btn_KelasDMouseEntered

    private void btn_KelasDMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasDMouseExited
        pn_kelasD.setBackground(new Color(255, 255, 255));
        pn_line2.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_KelasDMouseExited

    private void btn_KelasBMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasBMouseClicked
        pn_kelasB.setBackground(new Color(240, 240, 240));
        pn_line3.setBackground(new Color(65, 105, 225));
        tampilDataBerdasarkanKelas("B");
        tampilWaliKelas("B");
        kelasDipilih = "B"; // 
        tampilDataBerdasarkanKelas(kelasDipilih); 
    }//GEN-LAST:event_btn_KelasBMouseClicked

    private void btn_KelasBMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasBMouseEntered
        pn_kelasB.setBackground(new Color(250, 250, 250));
        pn_line3.setBackground(new Color(65, 105, 225));
    }//GEN-LAST:event_btn_KelasBMouseEntered

    private void btn_KelasBMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_KelasBMouseExited
        pn_kelasB.setBackground(new Color(255, 255, 255));
        pn_line3.setBackground(new Color(255, 255, 255));
    }//GEN-LAST:event_btn_KelasBMouseExited

    private void btn_cetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cetakActionPerformed
       btn_cetak.setEnabled(false); // Disable button to prevent multiple clicks
    try {
        // Veritifkasi ke data base
        if (conn == null || conn.isClosed()) {
            throw new SQLException("Database connection is null or closed");
        }
        // Path ke file .jrxml
        String reportPath = "src/view/Data Kelas.jrxml";
        File reportFile = new File(reportPath);

        if (!reportFile.exists()) {
            throw new JRException("File jrxml tidak ditemukan: " + reportFile.getAbsolutePath());
        }

        // kompile file jrxl ke jasper
        JasperReport jasperReport = JasperCompileManager.compileReport(reportPath);

        // Parameter jika diperlukan
        HashMap<String, Object> parameters = new HashMap<>();
        parameters.put("KELAS", kelasDipilih);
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
    }//GEN-LAST:event_btn_cetakActionPerformed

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
            new DataSiswa().setVisible(true);
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btn_KelasA;
    private javax.swing.JLabel btn_KelasB;
    private javax.swing.JLabel btn_KelasC;
    private javax.swing.JLabel btn_KelasD;
    private javax.swing.JButton btn_cetak;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JPanel pn_dasarA;
    private javax.swing.JPanel pn_dasarB;
    private javax.swing.JPanel pn_dasarC;
    private javax.swing.JPanel pn_dasarD;
    private javax.swing.JPanel pn_kelasA;
    private javax.swing.JPanel pn_kelasB;
    private javax.swing.JPanel pn_kelasC;
    private javax.swing.JPanel pn_kelasD;
    private javax.swing.JPanel pn_line;
    private javax.swing.JPanel pn_line1;
    private javax.swing.JPanel pn_line2;
    private javax.swing.JPanel pn_line3;
    private javax.swing.JPanel pn_utama;
    private javax.swing.JTable tbl_walikelas;
    // End of variables declaration//GEN-END:variables
}
