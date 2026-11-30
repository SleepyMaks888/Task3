package repositories.jdbc;

import database.DatabaseConnection;
import models.Platform;
import repositories.RepositoryInterface;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlatformRepositoryJdbc implements RepositoryInterface<Platform> {

    @Override
    public void create(Platform platform) {
        String sql = "INSERT INTO platforms (name, model, release_year) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, platform.getName());
            ps.setString(2, platform.getModel());
            ps.setInt(3, platform.getReleaseYear());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) platform.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка создания платформы", e);
        }
    }

    @Override
    public Platform getById(int id) {
        String sql = "SELECT * FROM platforms WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapPlatform(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения платформы", e);
        }
        return null;
    }

    @Override
    public List<Platform> getAll() {
        List<Platform> list = new ArrayList<>();
        String sql = "SELECT * FROM platforms ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapPlatform(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения платформ", e);
        }
        return list;
    }

    @Override
    public void update(Platform platform) {
        String sql = "UPDATE platforms SET name=?, model=?, release_year=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, platform.getName());
            ps.setString(2, platform.getModel());
            ps.setInt(3, platform.getReleaseYear());
            ps.setInt(4, platform.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка обновления платформы", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM platforms WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления платформы", e);
        }
    }

    private Platform mapPlatform(ResultSet rs) throws SQLException {
        Platform p = new Platform(
                rs.getString("name"),
                rs.getString("model"),
                rs.getInt("release_year")
        );
        p.setId(rs.getInt("id"));
        return p;
    }
}