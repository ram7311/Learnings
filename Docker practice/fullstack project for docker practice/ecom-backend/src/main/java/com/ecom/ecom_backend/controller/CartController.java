package com.ecom.ecom_backend.controller;

import com.ecom.ecom_backend.dto.CartProduct;
import com.ecom.ecom_backend.entity.Cart;
import com.ecom.ecom_backend.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService service) {
        cartService = service;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Cart request) {
        Optional<Cart> existingCart = cartService.getByProductId(request.getProductId());
        if(existingCart.isPresent()){
            cartService.updatedQuantityBasedOnProductId(existingCart.get().getQuantity()+1, existingCart.get().getProductId());
        } else {
            cartService.save(request);
        }
        return ResponseEntity.ok("Product added/updated to cart");
    }

    @GetMapping("/count")
    public Map<String, Long> countQuantities(){
        return cartService.countQuantities();
    }

    @GetMapping("/cartProducts")
    public List<CartProduct> getCartContainedProducts(){
       return cartService.getCartContainedProducts();
    }

    @PutMapping("/updateQuantity")
    public void updateQuantity(@RequestBody Cart request){
        System.out.println("--------------1100.---> "+request.getQuantity()+" ---- "+ request.getProductId());
        cartService.updatedQuantityBasedOnProductId(request.getQuantity(), request.getProductId());
    }

    @DeleteMapping("/delete/{productId}")
    public void removeProduct(@PathVariable int productId){
        cartService.removeProductFromCart(productId);
    }

}