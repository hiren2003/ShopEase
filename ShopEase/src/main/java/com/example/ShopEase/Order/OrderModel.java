package com.example.ShopEase.Order;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class OrderModel {
    @Id
    @GeneratedValue
    int Orderid;
    long Productid;
    int Userid;
    String status;
    long time;

    public OrderModel() {
    }

    public OrderModel(int orderid, long productid, int userid, String status, long time) {
        Orderid = orderid;
        Productid = productid;
        Userid = userid;
        this.status = status;
        this.time = time;
    }
    public OrderModel(long productid, int userid, String status, long time) {
        Productid = productid;
        Userid = userid;
        this.status = status;
        this.time = time;
    }

    public int getOrderid() {
        return Orderid;
    }

    public void setOrderid(int orderid) {
        Orderid = orderid;
    }

    public long getProductid() {
        return Productid;
    }

    public void setProductid(long productid) {
        Productid = productid;
    }

    public int getUserid() {
        return Userid;
    }

    public void setUserid(int userid) {
        Userid = userid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "OrderModel{" +
                "Orderid=" + Orderid +
                ", Productid=" + Productid +
                ", Userid=" + Userid +
                ", status='" + status + '\'' +
                ", time=" + time +
                '}';
    }
}
