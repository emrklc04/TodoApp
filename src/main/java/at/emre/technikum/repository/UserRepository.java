package at.emre.technikum.repository;
import at.emre.technikum.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import at.emre.technikum.util.DbConfig;

public class UserRepository {
    public User create(User u) {
        String sql = """
                INSERT INTO users (name, age, email) 
                VALUES (?, ?, ?)
                """;

        try (
                Connection con = DbConfig.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setString(1, u.getName());
            ps.setInt(2, u.getAge());
            ps.setString(3, u.getEmail());

            ps.executeUpdate();
            return u;

        } catch (SQLException e) {
            throw new RuntimeException("DB insert failed", e);
        }
    }
}