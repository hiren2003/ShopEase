package com.example.ShopEase.Cart;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface CartRepository extends CrudRepository<CartModel,Integer> {
    public List<CartModel> findByUid(int uid);
}
