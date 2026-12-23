package com.ecom.ecom_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;
    private Float price;
    private String description;
    private Integer ratings;
    private String seller;
    private Integer stock;
    private String imageUrl;

    @Column(name = "number_of_reviews")
    private Integer numberOfReviews;

    @Temporal(TemporalType.DATE)
    private Date createdDate;
}
