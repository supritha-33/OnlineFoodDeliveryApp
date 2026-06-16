<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>
<%@ page import="com.tap.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Food Delivery - Order Food Online</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.4/css/all.min.css">
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: ProximaNova,arial,Helvetica Neue,sans-serif;
        }

        body {
            background: #fff;
            color: #333;
        }

        /* Header Styles */
        .header {
            position: sticky;
            top: 0;
            background: #fff;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            padding: 15px 0;
            z-index: 1000;
        }

        .header-content {
            max-width: 1200px;
            margin: 0 auto;
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 0 20px;
        }

        .logo {
            font-size: 24px;
            font-weight: bold;
            color: #fc8019;
        }

        .nav-links {
            display: flex;
            align-items: center;
            gap: 30px;
        }

        .nav-links a {
            text-decoration: none;
            color: #3d4152;
            font-size: 16px;
            display: flex;
            align-items: center;
            gap: 8px;
        }

        .nav-links a:hover {
            color: #fc8019;
        }

        /* Search Bar */
        .search-section {
            background: #f1f1f6;
            padding: 20px 0;
        }

        .search-container {
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
        }

        .search-bar {
            display: flex;
            align-items: center;
            background: #fff;
            border: 1px solid #d4d5d9;
            border-radius: 4px;
            padding: 10px 20px;
            max-width: 600px;
        }

        .search-bar input {
            border: none;
            outline: none;
            width: 100%;
            font-size: 16px;
            padding: 5px 10px;
        }

        /* Main Content */
        .main-content {
            max-width: 1200px;
            margin: 30px auto;
            padding: 0 20px;
        }

        .section-title {
            font-size: 28px;
            font-weight: 600;
            color: #282c3f;
            margin-bottom: 20px;
        }

        /* Restaurant Grid and Card Styles */
        .restaurants-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
            gap: 32px;
            padding: 20px 0;
        }

        .restaurant-card {
            background: #fff;
            border: 1px solid #e9e9eb;
            padding: 12px;
            border-radius: 8px;
            transition: transform 0.3s ease;
        }

        .restaurant-card:hover {
            transform: scale(0.98);
            box-shadow: 0 2px 8px rgba(0,0,0,0.1);
        }

        .restaurant-image {
            width: 100%;
            height: 200px;
            object-fit: cover;
            border-radius: 8px;
            margin-bottom: 12px;
        }

        .restaurant-info {
            padding: 8px 0;
        }

        .restaurant-name {
            font-size: 17px;
            font-weight: 600;
            color: #282c3f;
            margin-bottom: 4px;
        }

        .restaurant-cuisine {
            font-size: 13px;
            color: #686b78;
            margin-bottom: 8px;
        }

        .restaurant-metadata {
            display: flex;
            align-items: center;
            justify-content: space-between;
            padding-top: 8px;
            border-top: 1px solid #e9e9eb;
            font-size: 12px;
            color: #535665;
        }

        .rating {
            display: flex;
            align-items: center;
            gap: 4px;
            background-color: #48c479;
            color: #fff;
            padding: 2px 5px;
            border-radius: 3px;
        }

        .rating i {
            font-size: 10px;
        }

        /* Footer Styles */
        .footer {
            background: #f1f1f6;
            padding: 40px 0;
            margin-top: 40px;
        }

        .footer-content {
            max-width: 1200px;
            margin: 0 auto;
            padding: 0 20px;
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 30px;
        }

        .footer-section h3 {
            color: #282c3f;
            font-size: 15px;
            font-weight: 600;
            margin-bottom: 20px;
            text-transform: uppercase;
        }

        .footer-section ul {
            list-style: none;
        }

        .footer-section ul li {
            margin-bottom: 10px;
        }

        .footer-section ul li a {
            color: #686b78;
            text-decoration: none;
            font-size: 14px;
        }

        .footer-section ul li a:hover {
            color: #fc8019;
        }

        @media (max-width: 768px) {
            .footer-content {
                grid-template-columns: repeat(2, 1fr);
            }
            
            .restaurants-grid {
                grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
            }
        }

        @media (max-width: 480px) {
            .footer-content {
                grid-template-columns: 1fr;
            }
            
            .nav-links {
                gap: 15px;
            }
            
            .section-title {
                font-size: 24px;
            }
        }
    </style>
</head>
<body>
    <!-- Header -->
    <header class="header">
        <div class="header-content">
            <div class="logo">FoodDelivery</div>
            <nav class="nav-links">
                <a href="#"><i class="fas fa-search"></i> Search</a>
                <a href="#"><i class="fas fa-percent"></i> Offers</a>
                <a href="#"><i class="fas fa-user"></i> 
                    <%
                        User user = (User) session.getAttribute("user");
                        if(user != null) {
                            out.println(user.getUsername());
                        }
                    %>
                </a>
                <a href="#"><i class="fas fa-shopping-cart"></i> Cart</a>
                <a href="logout" class="logout-btn"><i class="fas fa-sign-out-alt"></i> Logout</a>
            </nav>
        </div>
    </header>

    <!-- Search Section -->
    <section class="search-section">
        <div class="search-container">
            <div class="search-bar">
                <i class="fas fa-search"></i>
                <input type="text" placeholder="Search for restaurants and food">
            </div>
        </div>
    </section>

    <!-- Main Content -->
    <main class="main-content">
        <h1 class="section-title">Restaurants near you</h1>
        <div class="restaurants-grid">
            <%
                List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
                if(restaurants != null && !restaurants.isEmpty()) {
                    for(Restaurant restaurant : restaurants) {
            %>
                <div class="restaurant-card">
                    <img src="<%= restaurant.getImageUrl() %>" 
                         alt="<%= restaurant.getName() %>" 
                         class="restaurant-image"
                         onerror="this.src='https://via.placeholder.com/300x200?text=Restaurant'">
                    
                    <div class="restaurant-info">
                        <h2 class="restaurant-name"><%= restaurant.getName() %></h2>
                        <p class="restaurant-cuisine"><%= restaurant.getCuisine() %></p>
                        <div class="restaurant-metadata">
                            <span class="rating">
                                <i class="fas fa-star"></i> 
                                <%= restaurant.getRating() %>
                            </span>
                            <span>30-40 mins</span>
                            <span>₹200 for two</span>
                        </div>
                    </div>
                </div>
            <%
                    }
                } else {
            %>
                <div class="no-restaurants">
                    <p>No restaurants available at the moment.</p>
                </div>
            <%
                }
            %>
        </div>
    </main>

    <!-- Footer -->
    <footer class="footer">
        <div class="footer-content">
            <div class="footer-section">
                <h3>Company</h3>
                <ul>
                    <li><a href="#">About us</a></li>
                    <li><a href="#">Team</a></li>
                    <li><a href="#">Careers</a></li>
                    <li><a href="#">Blog</a></li>
                </ul>
            </div>
            <div class="footer-section">
                <h3>Contact</h3>
                <ul>
                    <li><a href="#">Help & Support</a></li>
                    <li><a href="#">Partner with us</a></li>
                    <li><a href="#">Ride with us</a></li>
                </ul>
            </div>
            <div class="footer-section">
                <h3>Legal</h3>
                <ul>
                    <li><a href="#">Terms & Conditions</a></li>
                    <li><a href="#">Refund & Cancellation</a></li>
                    <li><a href="#">Privacy Policy</a></li>
                    <li><a href="#">Cookie Policy</a></li>
                </ul>
            </div>
            <div class="footer-section">
                <h3>Social Links</h3>
                <ul>
                    <li><a href="#"><i class="fab fa-facebook"></i> Facebook</a></li>
                    <li><a href="#"><i class="fab fa-twitter"></i> Twitter</a></li>
                    <li><a href="#"><i class="fab fa-instagram"></i> Instagram</a></li>
                    <li><a href="#"><i class="fab fa-youtube"></i> YouTube</a></li>
                </ul>
            </div>
        </div>
    </footer>
</body>
</html>