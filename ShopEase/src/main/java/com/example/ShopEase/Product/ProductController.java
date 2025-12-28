package com.example.ShopEase.Product;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductController {

    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping()
    @RequestMapping(value = "/add-product",method = RequestMethod.POST)
    public String addProduct(@RequestBody ProductModel productModel){
        productService.addNewProduct(productModel);
        return "redirect:sucess";
    }

    @RequestMapping(value = "/update-product",method = RequestMethod.POST)
    public String updateProduct(@RequestBody ProductModel productModel){
        productService.updateProduct(productModel);
        return "redirect:sucess";
    }
    @RequestMapping(value = "/delete-product",method = RequestMethod.DELETE)
    public String delete(@RequestBody ProductModel productModel){
        productService.deleteProduct(productModel);
        return "redirect:sucess";
    }

    @RequestMapping(value = "/get-products",method = RequestMethod.GET)
    public String getProducts(@RequestBody ProductModel productModel){
        List<ProductModel> productModelList =  productService.getAllProducts();
        for(ProductModel productModels : productModelList){
            System.out.println(productModels.toString());
        }
        return "redirect:sucess";
    }

    @RequestMapping(value = "/sucess")
    @ResponseBody
    public String Sucesss(){
        return "Transaction is Sucessful";
    }

}
