package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import java.sql.PreparedStatement;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import koneksi.koneksi;



public class MenuDashboard extends javax.swing.JPanel {
     private final Connection conn = new koneksi().connect();
   
    public MenuDashboard(String username) {
        
        initComponents();
        
        tampilkanData();
        tampilkanChartTransaksi();
        tampilkanChartKelas();
        
        p_UserName.setText(username);
    } 
    
    @SuppressWarnings("unchecked")
   
    private void tampilkanData() {
    Connection conn = new koneksi().connect(); 

    
    try {
        // Total Siswa
        String sqlSiswa = "SELECT COUNT(*) FROM Siswa";
        PreparedStatement psSiswa = conn.prepareStatement(sqlSiswa);
        ResultSet rsSiswa = psSiswa.executeQuery();
        if (rsSiswa.next()) {
            DataSiswa.setText(rsSiswa.getString(1));
        }

        // Total Guru
        String sqlGuru = "SELECT COUNT(*) FROM DataGuru";
        PreparedStatement psGuru = conn.prepareStatement(sqlGuru);
        ResultSet rsGuru = psGuru.executeQuery();
        if (rsGuru.next()) {
            DataGuru.setText(rsGuru.getString(1));
        }

        // Total Transaksi
        String sqlTransaksi = "SELECT SUM(TAGIHAN) FROM transaksi";
        PreparedStatement psTransaksi = conn.prepareStatement(sqlTransaksi);
        ResultSet rsTransaksi = psTransaksi.executeQuery();
        if (rsTransaksi.next()) {
            DataTransaksi.setText(rsTransaksi.getString(1));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

private void tampilkanChartTransaksi() {
    try {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // Inisialisasi nama bulan dan map default 0
        String[] namaBulan = {
            "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
            "Jul", "Agu", "Sept", "Okt", "Nov", "Des"
        };
        int[] totalPerBulan = new int[12]; // index 0 untuk Januari

        // Ambil data dari database
        String sql = "SELECT BULAN, SUM(TAGIHAN) AS total FROM transaksi GROUP BY BULAN";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            int nomorBulan = rs.getInt("BULAN");
            int jumlah = rs.getInt("total");

            if (nomorBulan >= 1 && nomorBulan <= 12) {
                totalPerBulan[nomorBulan - 1] = jumlah;
            }
        }

        // Tambahkan ke dataset sesuai urutan bulan
        for (int i = 0; i < 12; i++) {
            dataset.addValue(totalPerBulan[i], "Jumlah Transaksi", namaBulan[i]);
        }

        JFreeChart lineChart = ChartFactory.createLineChart(
                "Grafik Transaksi Bulanan",
                "Bulan",
                "Tagihan",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(lineChart);
        chartPanel.setPreferredSize(p_charttransaksi.getPreferredSize());
        p_charttransaksi.removeAll();
        p_charttransaksi.setLayout(new BorderLayout());
        p_charttransaksi.add(chartPanel, BorderLayout.CENTER);
        p_charttransaksi.revalidate();
        p_charttransaksi.repaint();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal menampilkan chart: " + e.getMessage());
    }
}


private String getNamaBulan(int nomorBulan) {
    String[] namaBulan = {
        "Jan", "Feb", "Mar", "Apr", "Mei", "Jun",
        "Jul", "Agu", "Sept", "Okt", "Nov", "Des"
    };
    if (nomorBulan >= 1 && nomorBulan <= 12) {
        return namaBulan[nomorBulan - 1];
    } else {
        return "Bulan Tidak Valid";
    }
}


private void tampilkanChartKelas() {
    try {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        String sql = "SELECT KELAS, COUNT(*) AS jumlah_siswa FROM siswa GROUP BY KELAS ORDER BY KELAS ASC";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            String kelas = rs.getString("KELAS");
            int jumlah = rs.getInt("jumlah_siswa");

            dataset.addValue(jumlah, "Jumlah Siswa", kelas);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Jumlah Siswa per Kelas",
                "Kelas",
                "Jumlah Siswa",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(barChart);
        chartPanel.setPreferredSize(p_chartkelas.getPreferredSize());

        p_chartkelas.removeAll();
        p_chartkelas.setLayout(new BorderLayout());
        p_chartkelas.add(chartPanel, BorderLayout.CENTER);
        p_chartkelas.revalidate();
        p_chartkelas.repaint();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Gagal menampilkan chart kelas: " + e.getMessage());
    }
}

    

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pn_dasar = new aplikasisekolahan.view.RoundedPanel(30);
        pn_kanan = new javax.swing.JPanel();
        txt_selamatdatang = new javax.swing.JLabel();
        p_UserName = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        DataSiswa = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        DataGuru = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        DataTransaksi = new javax.swing.JLabel();
        pn_kanan1 = new javax.swing.JPanel();
        p_charttransaksi = new javax.swing.JPanel();
        pn_kanan2 = new javax.swing.JPanel();
        p_chartkelas = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setPreferredSize(new java.awt.Dimension(716, 635));
        setLayout(new java.awt.CardLayout());

        pn_dasar.setBackground(new java.awt.Color(255, 255, 255));

        pn_kanan.setBackground(new java.awt.Color(20, 136, 204));

        txt_selamatdatang.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        txt_selamatdatang.setText("Selamat Datang,");

        p_UserName.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        p_UserName.setText("P");

        javax.swing.GroupLayout pn_kananLayout = new javax.swing.GroupLayout(pn_kanan);
        pn_kanan.setLayout(pn_kananLayout);
        pn_kananLayout.setHorizontalGroup(
            pn_kananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pn_kananLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txt_selamatdatang, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(p_UserName)
                .addContainerGap())
        );
        pn_kananLayout.setVerticalGroup(
            pn_kananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kananLayout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(pn_kananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_selamatdatang)
                    .addComponent(p_UserName))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(20, 136, 204));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-Student Male-32.png"))); // NOI18N

        DataSiswa.setFont(new java.awt.Font("Lucida Grande", 1, 30)); // NOI18N
        DataSiswa.setText("P");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1)
                .addGap(43, 43, 43)
                .addComponent(DataSiswa)
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DataSiswa))
                .addGap(26, 26, 26))
        );

        jPanel2.setBackground(new java.awt.Color(20, 136, 204));
        jPanel2.setPreferredSize(new java.awt.Dimension(199, 52));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-Training-32_1.png"))); // NOI18N

        DataGuru.setFont(new java.awt.Font("Lucida Grande", 1, 30)); // NOI18N
        DataGuru.setText("P");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addGap(45, 45, 45)
                .addComponent(DataGuru)
                .addContainerGap(80, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(28, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(DataGuru, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26))
        );

        jPanel3.setBackground(new java.awt.Color(20, 136, 204));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/icons8-Wallet-32.png"))); // NOI18N

        DataTransaksi.setFont(new java.awt.Font("Lucida Grande", 1, 30)); // NOI18N
        DataTransaksi.setText("P");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel3)
                .addGap(50, 50, 50)
                .addComponent(DataTransaksi)
                .addContainerGap(86, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(DataTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pn_kanan1.setBackground(new java.awt.Color(20, 136, 204));

        javax.swing.GroupLayout p_charttransaksiLayout = new javax.swing.GroupLayout(p_charttransaksi);
        p_charttransaksi.setLayout(p_charttransaksiLayout);
        p_charttransaksiLayout.setHorizontalGroup(
            p_charttransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 549, Short.MAX_VALUE)
        );
        p_charttransaksiLayout.setVerticalGroup(
            p_charttransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 491, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout pn_kanan1Layout = new javax.swing.GroupLayout(pn_kanan1);
        pn_kanan1.setLayout(pn_kanan1Layout);
        pn_kanan1Layout.setHorizontalGroup(
            pn_kanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kanan1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(p_charttransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pn_kanan1Layout.setVerticalGroup(
            pn_kanan1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kanan1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(p_charttransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pn_kanan2.setBackground(new java.awt.Color(20, 136, 204));

        javax.swing.GroupLayout p_chartkelasLayout = new javax.swing.GroupLayout(p_chartkelas);
        p_chartkelas.setLayout(p_chartkelasLayout);
        p_chartkelasLayout.setHorizontalGroup(
            p_chartkelasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        p_chartkelasLayout.setVerticalGroup(
            p_chartkelasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout pn_kanan2Layout = new javax.swing.GroupLayout(pn_kanan2);
        pn_kanan2.setLayout(pn_kanan2Layout);
        pn_kanan2Layout.setHorizontalGroup(
            pn_kanan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kanan2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(p_chartkelas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pn_kanan2Layout.setVerticalGroup(
            pn_kanan2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_kanan2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(p_chartkelas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout pn_dasarLayout = new javax.swing.GroupLayout(pn_dasar);
        pn_dasar.setLayout(pn_dasarLayout);
        pn_dasarLayout.setHorizontalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pn_dasarLayout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(pn_kanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(pn_dasarLayout.createSequentialGroup()
                        .addComponent(pn_kanan1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pn_kanan2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        pn_dasarLayout.setVerticalGroup(
            pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pn_dasarLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 90, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pn_kanan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(22, 22, 22)
                .addGroup(pn_dasarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pn_kanan1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(pn_kanan2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        add(pn_dasar, "card2");
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel DataGuru;
    private javax.swing.JLabel DataSiswa;
    private javax.swing.JLabel DataTransaksi;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JLabel p_UserName;
    private javax.swing.JPanel p_chartkelas;
    private javax.swing.JPanel p_charttransaksi;
    private javax.swing.JPanel pn_dasar;
    private javax.swing.JPanel pn_kanan;
    private javax.swing.JPanel pn_kanan1;
    private javax.swing.JPanel pn_kanan2;
    private javax.swing.JLabel txt_selamatdatang;
    // End of variables declaration//GEN-END:variables
}
