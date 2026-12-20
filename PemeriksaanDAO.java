import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PemeriksaanDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/bahan_praktikum";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public List<String> ambilSemua() throws SQLException {
        String sql = "SELECT id_pemeriksaan, keluhan FROM pemeriksaan ORDER BY id_pemeriksaan DESC";
        List<String> hasil = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String baris = "#" + rs.getString("id_pemeriksaan") + " | " + rs.getString("keluhan");
                hasil.add(baris);
            }
        }
        return hasil;
    }

    public void tambahDenganTransaksi(String keluhan) throws SQLException {
        String sql = "INSERT INTO pemeriksaan (keluhan) VALUES (?)";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, keluhan);
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void ubahKeluhan(String idPemeriksaan, String keluhanBaru) throws SQLException {
        String sql = "UPDATE pemeriksaan SET keluhan = ? WHERE id_pemeriksaan = ?";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, keluhanBaru);
                ps.setString(2, idPemeriksaan);
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    public void hapusById(String idPemeriksaan) throws SQLException {
        String sql = "DELETE FROM pemeriksaan WHERE id_pemeriksaan = ?";

        try (Connection conn = getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, idPemeriksaan);
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }
}