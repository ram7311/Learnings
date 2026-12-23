package com.ecom.ecom_backend.repository;


import com.ecom.ecom_backend.entity.Cart;
import com.ecom.ecom_backend.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {

    @Query("select sum(c.quantity) from Cart c")
    Object countTotalQuantities();

    @Transactional
    @Modifying
    @Query("update Cart c set c.quantity=:quantity where c.productId = :productId ")
    void updatedQuantityBasedOnProductId(@Param("quantity") int quantity, @Param("productId") int productId);


    Optional<Cart> findByProductId(int productID);


    @Transactional
    @Modifying
    void deleteByProductId(int productId);

}
