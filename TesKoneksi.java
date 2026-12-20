import java.sql.*;/**
 * TesKoneksi
 */
public class TesKoneksi {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/bahan_praktikum";
        String user = "root";
        String password = ""; 

        try (Connection conn = DriverManager.getConnection(url, user, password);
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM pemeriksaan")) {
            
            System.out.println("Koneksi ke MySQL BERHASIL!");
            while (rs.next()){
                System.out.println("ID_Pemeriksaan: " + rs.getString("id_pemeriksaan") + " | Keluhan: " + rs.getString("keluhan"));
            }
        } catch (SQLException e) {
            System.out.println("Gagal koneksi: " + e.getMessage());
        }
    }//javac -cp ".;mysql-connector-j-26.10.0.jar" TesKoneksi.java && java -cp ".;mysql-connector-j-26.10.0.jar" TesKoneksi
}