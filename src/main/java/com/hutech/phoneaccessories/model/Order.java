package com.hutech.phoneaccessories.model;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private int id;
    private User user;
    private String customerName;
    private String phone;
    private String address;
    private LocalDateTime createdAt;
    private List<CartItem> items;
    private double totalAmount;

    public Order() {}

    public Order(int id, User user, String customerName, String phone, String address, LocalDateTime createdAt, List<CartItem> items, double totalAmount) {
        this.id = id;
        this.user = user;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.createdAt = createdAt;
        this.items = items;
        this.totalAmount = totalAmount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }    

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }    

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }    

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }    

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }    

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }    

    public List<CartItem> getItems() {
        return items;
    }

    public void setItems(List<CartItem> items) {
        this.items = items;
    }    

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
