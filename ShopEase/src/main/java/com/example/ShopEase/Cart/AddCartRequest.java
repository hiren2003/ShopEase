package com.example.ShopEase.Cart;

public class AddCartRequest {
    private long productId;
    private int uid;
    private int quantity;

    public long getProductId() { return productId; }
    public void setProductId(long productId) { this.productId = productId; }
    public int getUid() { return uid; }
    public void setUid(int uid) { this.uid = uid; }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
