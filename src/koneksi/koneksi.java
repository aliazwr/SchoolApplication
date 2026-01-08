package koneksi;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class koneksi {
    
    private Connection Koneksi;

    
    public Connection connect() {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            Koneksi = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/datasekolah1", 
                "root", 
                ""      
            );
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Koneksi Database Gagal: " + e.getMessage());
        }
        return Koneksi;
    }
    

public static void main(String[] args) {
        koneksi Koneksi = new koneksi();
        Connection conn = Koneksi.connect();

        if (conn != null) {
            System.out.println("Koneksi ke database berhasil!");
        } else {
            System.out.println("Koneksi ke database gagal!");
        }
    }
}
    
