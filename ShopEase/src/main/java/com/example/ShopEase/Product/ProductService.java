package com.example.ShopEase.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public boolean addNewProduct(ProductModel productModel){
        productRepository.save(productModel);
        return true;
    }
    public boolean deleteProduct(ProductModel productModel){
        productRepository.deleteById(productModel.id);
        return true;
    }
    public boolean updateProduct(ProductModel productModel){
        productRepository.deleteById(productModel.getId());
        productRepository.save(productModel);
        return true;
    }
    public List<ProductModel> getAllProducts(){
        List<ProductModel> model = new ArrayList<>();
        for (ProductModel productModel : productRepository.findAll()) {
            model.add(productModel);
        }
        return  model;
    }
    public Optional<ProductModel> getProduct(long id){
        Optional<ProductModel> productModel = productRepository.findById(id);
        return productModel;
    }
}
