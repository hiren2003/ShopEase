package com.example.ShopEase.Cart;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class CartModel {

    @Id
    @GeneratedValue
    int id;
    long ProductId;
    int uid;
    int quantity;

    public CartModel() {
    }

    public CartModel(int id, long productId, int uid, int quantity) {
        this.id = id;
        ProductId = productId;
        this.uid = uid;
        this.quantity = quantity;
    }

    public CartModel(long productId, int uid, int quantity) {
        ProductId = productId;
        this.uid = uid;
        this.quantity = quantity;
    }

    public int getUid() {
        return uid;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public long getProductId() {
        return ProductId;
    }

    public void setProductId(long productId) {
        ProductId = productId;
    }

}
