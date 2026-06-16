package com.tap.daoimp;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;

public class MenuDAOImpl implements MenuDAO {
    private Connection connection;

    public MenuDAOImpl() throws ClassNotFoundException, SQLException {
    	Class.forName("com.mysql.cj.jdbc.Driver");
    	connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/onlinefooddeliveryapp", "root", "root");
    }
    

  

    @Override
    public Menu getMenu(int menuId) {
        String sql = "SELECT * FROM Menu WHERE MenuID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, menuId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToMenu(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving menu item", e);
        }
        return null;
    }

    @Override
    public void updateMenu(Menu menu) {
        String sql = "UPDATE Menu SET RestaurantID = ?, ItemName = ?, Description = ?, " +
                    "Price = ?, IsAvailable = ? WHERE MenuID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, menu.getRestaurantId());
            stmt.setString(2, menu.getItemName());
            stmt.setString(3, menu.getDescription());
            stmt.setDouble(4, menu.getPrice());
            stmt.setBoolean(5, menu.isAvailable());
            stmt.setInt(6, menu.getMenuId());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Updating menu item failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error updating menu item", e);
        }
    }

    @Override
    public void deleteMenu(int menuId) {
        String sql = "DELETE FROM Menu WHERE MenuID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, menuId);
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Deleting menu item failed, no rows affected.");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting menu item", e);
        }
    }

    @Override
    public List<Menu> getAllMenusByRestaurant(int restaurantId) {
        List<Menu> menus = new ArrayList<>();
        String sql = "SELECT * FROM Menu WHERE RestaurantID = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, restaurantId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                menus.add(mapResultSetToMenu(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving menu items", e);
        }
        return menus;
    }

    private Menu mapResultSetToMenu(ResultSet rs) throws SQLException {
        Menu menu = new Menu();
        menu.setMenuId(rs.getInt("MenuID"));
        menu.setRestaurantId(rs.getInt("RestaurantID"));
        menu.setItemName(rs.getString("ItemName"));
        menu.setDescription(rs.getString("Description"));
        menu.setPrice(rs.getDouble("Price"));
        menu.setAvailable(rs.getBoolean("IsAvailable"));
        return menu;
    }

	



	@Override
	public void addMenu(Menu menu) {
		// TODO Auto-generated method stub
		String sql = "INSERT INTO Menu (RestaurantID, ItemName, Description, Price, IsAvailable) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, menu.getRestaurantId());
            stmt.setString(2, menu.getItemName());
            stmt.setString(3, menu.getDescription());
            stmt.setDouble(4, menu.getPrice());
            stmt.setBoolean(5, menu.isAvailable());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) {
                throw new SQLException("Creating menu item failed, no rows affected.");
            }

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    menu.setMenuId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating menu item failed, no ID obtained.");
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error adding menu item", e);
        }
		
	}



	
}
