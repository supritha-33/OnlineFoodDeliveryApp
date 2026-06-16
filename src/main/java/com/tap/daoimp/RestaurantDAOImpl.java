package com.tap.daoimp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;



public class RestaurantDAOImpl implements RestaurantDAO {
    private Connection connection;
    
    public RestaurantDAOImpl() throws ClassNotFoundException, SQLException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlinefooddeliveryapp", "root", "root");
    }
    
    

    @Override
    public void addRestaurant(Restaurant restaurant) {
        String sql = "INSERT INTO Restaurant (Name, CuisineType, DeliveryTime, Address, " +
                    "AdminUserID, Rating, IsActive) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Set parameters
            stmt.setString(1, restaurant.getName());
            stmt.setString(2, restaurant.getCuisineType());
            stmt.setInt(3, restaurant.getDeliveryTime());
            stmt.setString(4, restaurant.getAddress());
            stmt.setInt(5, restaurant.getAdminUserId());
            stmt.setDouble(6, restaurant.getRating());
            stmt.setBoolean(7, restaurant.isActive());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating restaurant failed, no rows affected.");
            }

            // Get the generated ID
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    restaurant.setRestaurantId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating restaurant failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error adding restaurant", e);
        }
    }

    @Override
    public Restaurant getRestaurant(int restaurantId) {
        String sql = "SELECT * FROM Restaurant WHERE RestaurantID = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, restaurantId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRestaurant(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving restaurant with ID: " + restaurantId, e);
        }
        return null;
    }

    @Override
    public void updateRestaurant(Restaurant restaurant) {
        String sql = "UPDATE Restaurant SET Name = ?, CuisineType = ?, DeliveryTime = ?, " +
                    "Address = ?, AdminUserID = ?, Rating = ?, IsActive = ? " +
                    "WHERE RestaurantID = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            // Set parameters
            stmt.setString(1, restaurant.getName());
            stmt.setString(2, restaurant.getCuisineType());
            stmt.setInt(3, restaurant.getDeliveryTime());
            stmt.setString(4, restaurant.getAddress());
            stmt.setInt(5, restaurant.getAdminUserId());
            stmt.setDouble(6, restaurant.getRating());
            stmt.setBoolean(7, restaurant.isActive());
            stmt.setInt(8, restaurant.getRestaurantId());

            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Updating restaurant failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error updating restaurant", e);
        }
    }

    @Override
    public void deleteRestaurant(int restaurantId) {
        String sql = "DELETE FROM Restaurant WHERE RestaurantID = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, restaurantId);

            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Deleting restaurant failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting restaurant", e);
        }
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM Restaurant";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Restaurant restaurant = new Restaurant();
                restaurant.setRestaurantId(rs.getInt("RestaurantID"));
                restaurant.setName(rs.getString("Name"));
                restaurant.setCuisine(rs.getString("CuisineType"));
                restaurant.setAddress(rs.getString("Address"));
                restaurant.setImageUrl(rs.getString("ImageUrl"));
                restaurant.setRating(rs.getDouble("Rating"));
                restaurants.add(restaurant);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching restaurants", e);
        }
        
        return restaurants;
    }

    // Additional useful methods that might be needed
    public List<Restaurant> getRestaurantsByCuisine(String cuisineType) {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM Restaurant WHERE CuisineType = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cuisineType);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    restaurants.add(mapResultSetToRestaurant(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving restaurants by cuisine type", e);
        }
        return restaurants;
    }

    public List<Restaurant> getActiveRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM Restaurant WHERE IsActive = TRUE";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                restaurants.add(mapResultSetToRestaurant(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving active restaurants", e);
        }
        return restaurants;
    }

    public List<Restaurant> getRestaurantsByRating(double minRating) {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM Restaurant WHERE Rating >= ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDouble(1, minRating);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    restaurants.add(mapResultSetToRestaurant(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving restaurants by rating", e);
        }
        return restaurants;
    }

    // Helper method to map ResultSet to Restaurant object
    private Restaurant mapResultSetToRestaurant(ResultSet rs) throws SQLException {
        Restaurant restaurant = new Restaurant();
        restaurant.setRestaurantId(rs.getInt("RestaurantID"));
        restaurant.setName(rs.getString("Name"));
        restaurant.setCuisine(rs.getString("CuisineType"));
        restaurant.setDeliveryTime(rs.getInt("DeliveryTime"));
        restaurant.setAddress(rs.getString("Address"));
        restaurant.setAdminUserId(rs.getInt("AdminUserID"));
        restaurant.setRating(rs.getDouble("Rating"));
        restaurant.setActive(rs.getBoolean("IsActive"));
        return restaurant;
    }

    // Method to handle batch operations
    public void addRestaurants(List<Restaurant> restaurants) {
        String sql = "INSERT INTO Restaurant (Name, CuisineType, DeliveryTime, Address, " +
                    "AdminUserID, Rating, IsActive) VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            connection.setAutoCommit(false);
            
            for (Restaurant restaurant : restaurants) {
                stmt.setString(1, restaurant.getName());
                stmt.setString(2, restaurant.getCuisineType());
                stmt.setInt(3, restaurant.getDeliveryTime());
                stmt.setString(4, restaurant.getAddress());
                stmt.setInt(5, restaurant.getAdminUserId());
                stmt.setDouble(6, restaurant.getRating());
                stmt.setBoolean(7, restaurant.isActive());
                stmt.addBatch();
            }

            stmt.executeBatch();
            connection.commit();
            
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                throw new RuntimeException("Error rolling back transaction", ex);
            }
            throw new RuntimeException("Error adding restaurants in batch", e);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                throw new RuntimeException("Error resetting auto-commit", e);
            }
        }
    }

    // Method to search restaurants by name
    public List<Restaurant> searchRestaurantsByName(String searchTerm) {
        List<Restaurant> restaurants = new ArrayList<>();
        String sql = "SELECT * FROM Restaurant WHERE Name LIKE ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + searchTerm + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    restaurants.add(mapResultSetToRestaurant(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error searching restaurants by name", e);
        }
        return restaurants;
    }
}