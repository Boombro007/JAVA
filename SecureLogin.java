import java.sql.*;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SecureLogin {
    public static boolean authenticate(Connection con, String username, String password) {
        String query = "SELECT password_hash FROM users WHERE username = ?";
        
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, username);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    return verifyPassword(password, storedHash);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Example SHA-256 verification (use bcrypt/Argon2 in production)
    private static boolean verifyPassword(String password, String storedHash) {
        return hashPassword(password).equals(storedHash);
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
}