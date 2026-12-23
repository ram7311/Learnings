package com.ecom.ecom_backend.service;

import com.ecom.ecom_backend.dto.CartProduct;
import com.ecom.ecom_backend.entity.Cart;
import com.ecom.ecom_backend.entity.Product;
import com.ecom.ecom_backend.repository.CartRepository;
import com.ecom.ecom_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class CartService {

    private final CartRepository repo;
    private final ProductService productService;

    public CartService(CartRepository repo, ProductService productService) {
        this.repo = repo;
        this.productService = productService;
    }

    public List<Cart> getAll() {
        return repo.findAll();
    }

    public Optional<Cart> getById(Integer id) {
        return repo.findById(id);
    }

    public Optional<Cart> getByProductId(Integer id) {
        return repo.findByProductId(id);
    }

    public Cart save(Cart cart) {
        return repo.save(cart);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public Map<String, Long> countQuantities() {
      Object count =repo.countTotalQuantities();
      if(count != null ){
         return Map.of("quantity_count",Long.parseLong(count.toString()));
      }
      return Map.of("quantity_count",0L);
    }


    public List<CartProduct> getCartContainedProducts() {
        List<Cart> cartList = getAll();
        List<Integer> productIds = cartList.stream().map(Cart::getProductId).toList();
        System.out.println("productIds -->"+productIds);
        List<Product> productList = productService.findProductsByIds(productIds);
        return mapProductAndQuantity(cartList, productList);
    }

    public List<CartProduct> mapProductAndQuantity(List<Cart> cartList, List<Product> productList){
        List<CartProduct> cartProductList = new ArrayList<>();
        for (Product product : productList){
            CartProduct cartProduct = new CartProduct();
            cartProduct.setId(product.getId());
            cartProduct.setName(product.getName());
            cartProduct.setPrice(product.getPrice());
            cartProduct.setImageUrl(product.getImageUrl());
            Optional<Cart> cartOptional = cartList.stream().filter(i->i.getProductId()==product.getId()).findFirst();
            if(cartOptional.isPresent()){
                cartProduct.setQuantity( cartOptional.get().getQuantity() );
            }
            cartProductList.add(cartProduct);
        }
        System.out.println("cartProductList --> "+cartProductList);
        return cartProductList;
    }

    public void updatedQuantityBasedOnProductId(int quantity, int productId){
       repo.updatedQuantityBasedOnProductId(quantity,productId);
    }

    public void removeProductFromCart(int productId){
        repo.deleteByProductId(productId);
    }

}
