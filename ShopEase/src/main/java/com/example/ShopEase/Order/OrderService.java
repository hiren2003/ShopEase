package com.example.ShopEase.Order;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    public void addOrder(long productid, int userid) {
        OrderModel orderModel = new OrderModel(productid, userid, "Ordered", 0);
        orderRepository.save(orderModel);
    }

    public void deleteOrder(int Orderid) {
        orderRepository.deleteById(Orderid);
    }


    public List<OrderModel> getOrders(int userid) {
        List<OrderModel> ordersOfUser = orderRepository.findByUserid(userid);
        return ordersOfUser;
    }
}
