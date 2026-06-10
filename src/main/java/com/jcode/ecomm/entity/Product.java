package com.jcode.ecomm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;
import java.util.stream.Collectors;


@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @NotBlank(message ="required field")
    private String name;

    @Column(nullable = false)
    @NotNull(message = "price field is required")
    @PositiveOrZero(message = "price must be zero or more than zero")
    private Double price;


    @NotBlank(message ="required field")
    private String description;
    private String catalog;


    private Double ratings = 0.0;

    @NotBlank(message ="required field")
    private String seller;
    @NotNull(message = "stock field is required")
    private Integer stock;
    private Integer numOfRating=0;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<productImage> images;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<productReview> reviews;



    public Product(Long id, String name, Double price, String description,String catalog, Double ratings, String seller, Integer stock, Integer numOfRating,List<String> productImages) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.catalog=catalog;
        this.ratings = ratings;
        this.seller = seller;
        this.stock = stock;
        this.numOfRating = numOfRating;
        this.images=productImages.stream().map( url -> new productImage(url,this)).collect(Collectors.toList());
    }

    public Product() {
    }

    public String getCatalog() {
        return catalog;
    }

    public void setCatalog(String catalog) {
        this.catalog = catalog;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRatings() {
        return ratings;
    }

    public void setRatings(Double ratings) {
        this.ratings = ratings;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getNumOfRating() {
        return numOfRating;
    }

    public void setNumOfRating(Integer numOfRating) {
        this.numOfRating = numOfRating;
    }
}
