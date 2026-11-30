package repositories.jdbc;

import database.DatabaseConnection;
import models.Game;
import repositories.RepositoryInterface;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GameRepositoryJdbc implements RepositoryInterface<Game> {

    @Override
    public void create(Game game) {
        String sql = "INSERT INTO games (title, genre, release_year, edition_type, price, in_stock) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, game.getTitle());
            ps.setString(2, game.getGenre());
            ps.setInt(3, game.getReleaseYear());
            ps.setString(4, game.getEditionType());
            ps.setDouble(5, game.getPrice());
            ps.setBoolean(6, game.getInStock());
            ps.executeUpdate();

            int gameId;
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("No generated id");
                gameId = keys.getInt(1);
                game.setId(gameId);
            }
            saveGamePlatforms(conn, gameId, game.getPlatformIds());
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка создания игры", e);
        }
    }

    private void saveGamePlatforms(Connection conn, int gameId, List<Integer> platformIds) throws SQLException {
        if (platformIds == null || platformIds.isEmpty()) return;
        String sql = "INSERT INTO game_platforms (game_id, platform_id) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Integer pid : platformIds) {
                ps.setInt(1, gameId);
                ps.setInt(2, pid);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    @Override
    public Game getById(int id) {
        String sql = "SELECT * FROM games WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Game game = mapGame(rs);
                    game.setPlatformIds(loadPlatformIds(conn, id));
                    return game;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения игры", e);
        }
        return null;
    }

    @Override
    public List<Game> getAll() {
        List<Game> list = new ArrayList<>();
        String sql = "SELECT * FROM games ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Game game = mapGame(rs);
                game.setPlatformIds(loadPlatformIds(conn, game.getId()));
                list.add(game);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения игр", e);
        }
        return list;
    }

    private List<Integer> loadPlatformIds(Connection conn, int gameId) throws SQLException {
        List<Integer> ids = new ArrayList<>();
        String sql = "SELECT platform_id FROM game_platforms WHERE game_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, gameId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) ids.add(rs.getInt("platform_id"));
            }
        }
        return ids;
    }

    @Override
    public void update(Game game) {
        String sql = "UPDATE games SET title=?, genre=?, release_year=?, edition_type=?, price=?, in_stock=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, game.getTitle());
            ps.setString(2, game.getGenre());
            ps.setInt(3, game.getReleaseYear());
            ps.setString(4, game.getEditionType());
            ps.setDouble(5, game.getPrice());
            ps.setBoolean(6, game.getInStock());
            ps.setInt(7, game.getId());
            ps.executeUpdate();

            try (PreparedStatement del = conn.prepareStatement("DELETE FROM game_platforms WHERE game_id=?")) {
                del.setInt(1, game.getId());
                del.executeUpdate();
            }
            saveGamePlatforms(conn, game.getId(), game.getPlatformIds());
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка обновления игры", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM games WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления игры", e);
        }
    }

    private Game mapGame(ResultSet rs) throws SQLException {
        Game g = new Game(
                rs.getString("title"),
                rs.getString("genre"),
                rs.getInt("release_year"),
                rs.getString("edition_type"),
                rs.getDouble("price"),
                rs.getBoolean("in_stock")
        );
        g.setId(rs.getInt("id"));
        return g;
    }
}