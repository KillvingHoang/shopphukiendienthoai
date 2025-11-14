package com.hutech.phoneaccessories.repository;

import com.hutech.phoneaccessories.model.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class DataStore {
    private static final List<Category> categories = new ArrayList<>();
    private static final List<Product> products = new ArrayList<>();
    private static final List<User> users = new ArrayList<>();
    private static final List<Order> orders = new ArrayList<>();

    private static final AtomicInteger categorySeq = new AtomicInteger(1);
    private static final AtomicInteger productSeq = new AtomicInteger(1);
    private static final AtomicInteger userSeq = new AtomicInteger(1);
    private static final AtomicInteger orderSeq = new AtomicInteger(1);

    static {
        seedData();
    }

    private static void seedData() {
        // Categories
        Category caseCat = new Category(categorySeq.getAndIncrement(), "Ốp lưng");
        Category earCat = new Category(categorySeq.getAndIncrement(), "Tai nghe");
        Category chargerCat = new Category(categorySeq.getAndIncrement(), "Sạc & Cáp");
        Category otherCat = new Category(categorySeq.getAndIncrement(), "Phụ kiện khác");

        categories.add(caseCat);
        categories.add(earCat);
        categories.add(chargerCat);
        categories.add(otherCat);

        // Products
        products.add(new Product(productSeq.getAndIncrement(), "Ốp lưng iPhone 14",
                "Ốp lưng silicon trong suốt, chống sốc tốt cho iPhone 14.",
                150000, 20, "case-iphone14.jpg", caseCat.getId()));
        products.add(new Product(productSeq.getAndIncrement(), "Ốp lưng Samsung S23",
                "Ốp lưng nhám chống bám vân tay, bảo vệ camera.",
                180000, 15, "case-s23.jpg", caseCat.getId()));
        products.add(new Product(productSeq.getAndIncrement(), "Tai nghe Bluetooth TWS",
                "Tai nghe không dây, pin 4 giờ, hộp sạc nhỏ gọn.",
                350000, 10, "tws-basic.jpg", earCat.getId()));
        products.add(new Product(productSeq.getAndIncrement(), "Tai nghe chụp tai Gaming",
                "Tai nghe gaming có micro, âm thanh vòm ảo 7.1.",
                590000, 8, "gaming-headset.jpg", earCat.getId()));
        products.add(new Product(productSeq.getAndIncrement(), "Cáp sạc Lightning 1m",
                "Cáp sạc nhanh tương thích iPhone, iPad.",
                120000, 50, "cable-lightning.jpg", chargerCat.getId()));
        products.add(new Product(productSeq.getAndIncrement(), "Adapter sạc nhanh 20W",
                "Cốc sạc nhanh 20W chân Type-C, an toàn, ổn định.",
                220000, 30, "adapter-20w.jpg", chargerCat.getId()));

        // Users: 1 admin, 1 normal user
        users.add(new User(userSeq.getAndIncrement(), "admin", "123456", "Quản trị viên", "ADMIN"));
        users.add(new User(userSeq.getAndIncrement(), "khanh", "123456", "Hoàng Ngọc Khánh", "USER"));
    }

    // Category operations
    public static List<Category> getAllCategories() {
        return new ArrayList<>(categories);
    }

    public static Category getCategoryById(int id) {
        return categories.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public static void addCategory(Category category) {
        category.setId(categorySeq.getAndIncrement());
        categories.add(category);
    }

    // Product operations
    public static List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public static Product getProductById(int id) {
        return products.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public static List<Product> getProductsByCategory(int categoryId) {
        return products.stream()
                .filter(p -> p.getCategoryId() == categoryId)
                .collect(Collectors.toList());
    }

    public static List<Product> searchProducts(String keyword) {
        if (keyword == null || keyword.isBlank()) return getAllProducts();
        String lower = keyword.toLowerCase();
        return products.stream()
                .filter(p -> p.getName().toLowerCase().contains(lower)
                        || p.getDescription().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public static void addProduct(Product product) {
        product.setId(productSeq.getAndIncrement());
        products.add(product);
    }

    public static void updateProduct(Product product) {
        Product existing = getProductById(product.getId());
        if (existing != null) {
            existing.setName(product.getName());
            existing.setDescription(product.getDescription());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            existing.setImage(product.getImage());
            existing.setCategoryId(product.getCategoryId());
        }
    }

    public static void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    // User operations
    public static User findUserByUsername(String username) {
        if (username == null) return null;
        return users.stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

    public static User registerUser(String username, String password, String fullName) {
        if (findUserByUsername(username) != null) {
            return null; // username existed
        }
        User user = new User(userSeq.getAndIncrement(), username, password, fullName, "USER");
        users.add(user);
        return user;
    }

    public static List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    // Order operations
    public static List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public static void addOrder(Order order) {
        order.setId(orderSeq.getAndIncrement());
        orders.add(order);
    }
}
