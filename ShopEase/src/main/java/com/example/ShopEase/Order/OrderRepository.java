package com.example.ShopEase.Order;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface OrderRepository extends CrudRepository<OrderModel,Integer> {
    public List<OrderModel> findByUserid(int Userid);
}
