package com.tap.daoimp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderHistoryDAO;
import com.tap.model.OrderHistory;

public class OrderHistoryDAOImpl implements OrderHistoryDAO {
    private Connection connection;

    public OrderHistoryDAOImpl() throws ClassNotFoundException, SQLException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlinefooddeliveryapp", "root", "root");
    }
    

    @Override
    public void addOrderHistory(OrderHistory orderHistory) {
        String sql = "INSERT INTO OrderHistory (UserID, OrderID, OrderDate, TotalAmount, Status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, orderHistory.getUserId());
            stmt.setInt(2, orderHistory.getOrderId());
            stmt.setTimestamp(3, orderHistory.getOrderDate());
            stmt.setDouble(4, orderHistory.getTotalAmount());
            stmt.setString(5, orderHistory.getStatus());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating order history failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    orderHistory.setOrderHistoryId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating order history failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error adding order history", e);
        }
    }

    @Override
    public OrderHistory getOrderHistory(int orderHistoryId) {
        String sql = "SELECT * FROM OrderHistory WHERE OrderHistoryID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, orderHistoryId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToOrderHistory(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving order history", e);
        }
        return null;
    }

    @Override
    public void updateOrderHistory(OrderHistory orderHistory) {
        String sql = "UPDATE OrderHistory SET UserID = ?, OrderID = ?, OrderDate = ?, TotalAmount = ?, Status = ? " +
                    "WHERE OrderHistoryID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, orderHistory.getUserId());
            stmt.setInt(2, orderHistory.getOrderId());
            stmt.setTimestamp(3, orderHistory.getOrderDate());
            stmt.setDouble(4, orderHistory.getTotalAmount());
            stmt.setString(5, orderHistory.getStatus());
            stmt.setInt(6, orderHistory.getOrderHistoryId());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Updating order history failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error updating order history", e);
        }
    }

    @Override
    public void deleteOrderHistory(int orderHistoryId) {
        String sql = "DELETE FROM OrderHistory WHERE OrderHistoryID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, orderHistoryId);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Deleting order history failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting order history", e);
        }
    }

    @Override
    public List<OrderHistory> getOrderHistoriesByUser(int userId) {
        List<OrderHistory> histories = new ArrayList<>();
        String sql = "SELECT * FROM OrderHistory WHERE UserID = ? ORDER BY OrderDate DESC";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                histories.add(mapResultSetToOrderHistory(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving order histories", e);
        }
        return histories;
    }

    private OrderHistory mapResultSetToOrderHistory(ResultSet rs) throws SQLException {
        OrderHistory history = new OrderHistory();
        history.setOrderHistoryId(rs.getInt("OrderHistoryID"));
        history.setUserId(rs.getInt("UserID"));
        history.setOrderId(rs.getInt("OrderID"));
        history.setOrderDate(rs.getTimestamp("OrderDate"));
        history.setTotalAmount(rs.getDouble("TotalAmount"));
        history.setStatus(rs.getString("Status"));
        return history;
    }

    // Additional method for date range queries
    public List<OrderHistory> getOrderHistoryByDateRange(int userId, Timestamp startDate, Timestamp endDate) {
        List<OrderHistory> histories = new ArrayList<>();
        String sql = "SELECT * FROM OrderHistory WHERE UserID = ? AND OrderDate BETWEEN ? AND ? ORDER BY OrderDate DESC";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setTimestamp(2, startDate);
            stmt.setTimestamp(3, endDate);
            
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                histories.add(mapResultSetToOrderHistory(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving order history by date range", e);
        }
        return histories;
    }
}