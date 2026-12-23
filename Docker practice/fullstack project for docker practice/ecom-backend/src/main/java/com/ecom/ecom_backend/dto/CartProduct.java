package com.ecom.ecom_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartProduct {

    private Integer id;
    private String name;
    private Float price;
    private String imageUrl;
    private int quantity;
}
