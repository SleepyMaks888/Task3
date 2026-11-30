package repositories.jdbc;

import database.DatabaseConnection;
import models.Purchase;
import repositories.RepositoryInterface;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseRepositoryJdbc implements RepositoryInterface<Purchase> {

    @Override
    public void create(Purchase purchase) {
        String sql = "INSERT INTO purchases (customer_id, game_id, platform_id, purchase_date, amount) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, purchase.getCustomerId());
            ps.setInt(2, purchase.getGameId());
            ps.setInt(3, purchase.getPlatformId());
            ps.setString(4, purchase.getPurchaseDate());
            ps.setDouble(5, purchase.getAmount());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) purchase.setId(keys.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка создания покупки", e);
        }
    }

    @Override
    public Purchase getById(int id) {
        String sql = "SELECT * FROM purchases WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapPurchase(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения покупки", e);
        }
        return null;
    }

    @Override
    public List<Purchase> getAll() {
        List<Purchase> list = new ArrayList<>();
        String sql = "SELECT * FROM purchases ORDER BY id";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapPurchase(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка чтения покупок", e);
        }
        return list;
    }

    @Override
    public void update(Purchase purchase) {
        String sql = "UPDATE purchases SET customer_id=?, game_id=?, platform_id=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, purchase.getCustomerId());
            ps.setInt(2, purchase.getGameId());
            ps.setInt(3, purchase.getPlatformId());
            ps.setInt(4, purchase.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка обновления покупки", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM purchases WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка удаления покупки", e);
        }
    }

    private Purchase mapPurchase(ResultSet rs) throws SQLException {
        Purchase p = new Purchase(
                rs.getInt("customer_id"),
                rs.getInt("game_id"),
                rs.getInt("platform_id"),
                rs.getString("purchase_date"),
                rs.getDouble("amount")
        );
        p.setId(rs.getInt("id"));
        return p;
    }
}