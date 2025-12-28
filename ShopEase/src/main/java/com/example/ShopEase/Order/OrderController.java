package com.example.ShopEase.Order;

import com.example.ShopEase.User.UserModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@Controller
public class OrderController {

    @Autowired
    OrderService orderService;

    @RequestMapping(value = "add-order", method = RequestMethod.POST)
    public void placeOrder(@RequestBody long Productid, int userid) {
        orderService.addOrder(Productid, userid);

    }

    @RequestMapping(value = "cancel-order", method = RequestMethod.DELETE)
    public void CancelOrder(@RequestBody int Orderid) {
        orderService.deleteOrder(Orderid);
    }

    @RequestMapping(value = "get-orders", method = RequestMethod.POST)
    public List<OrderModel> getOrders(int userid) {
       List<OrderModel> ordersOfUser =  orderService.getOrders(userid);
       for (OrderModel Order : ordersOfUser){
           Order.toString();
       }
       return ordersOfUser;
    }
}
