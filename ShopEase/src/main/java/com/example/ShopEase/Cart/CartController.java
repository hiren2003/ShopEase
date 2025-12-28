    package com.example.ShopEase.Cart;

    import com.example.ShopEase.Product.ProductModel;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RequestMethod;
    import org.springframework.web.bind.annotation.RestController;

    import java.util.List;
    import java.util.Optional;

    @RestController
    public class CartController {

        @Autowired
        CartService cartService;

        @RequestMapping(value = "add-to-cart", method = RequestMethod.POST)
        public boolean addToCart(@RequestBody AddCartRequest addCartRequest){
            cartService.addToCart(addCartRequest.getProductId(),addCartRequest.getUid(),addCartRequest.getQuantity());
            return true;
        }
        @RequestMapping(value = "remove-from-cart", method = RequestMethod.DELETE)
        public boolean removeFromCart(@RequestBody int id){
            cartService.removeFromCart(id);
            return true;
        }

        @RequestMapping(value = "getCartList", method = RequestMethod.POST)
        public void getCartList(@RequestBody int uid){
            List<Optional<ProductModel>> Cartlist = cartService.getCartList(uid);
            return;
        }

    }
