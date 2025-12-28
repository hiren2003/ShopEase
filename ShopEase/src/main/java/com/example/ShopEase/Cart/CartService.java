package com.example.ShopEase.Cart;


import com.example.ShopEase.Product.ProductModel;
import com.example.ShopEase.Product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    CartRepository cartRepository;
    @Autowired
    ProductRepository productRepository;

    public boolean addToCart(long productId,int uid, int quantity) {
        cartRepository.save(new CartModel(productId,uid,quantity));
        return true;
    }

    public boolean removeFromCart(int id) {
        cartRepository.deleteById(id);
        return true;
    }

    public List<Optional<ProductModel>> getCartList(int uid) {
        List<CartModel> cartitems = cartRepository.findByUid(uid);
        List<Optional<ProductModel>> cartProductList = new ArrayList<>();
        for(CartModel cartModel:cartitems){
            Optional<ProductModel> productModel= productRepository.findById(cartModel.getProductId());
            cartProductList.add(productModel);
        }
        return cartProductList;
    }
}
