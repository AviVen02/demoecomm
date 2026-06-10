package com.jcode.ecomm.entity;

import jakarta.persistence.*;

@Entity
public class productImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String publicId;
    private String url;
    @ManyToOne()
    @JoinColumn(name = "product_id")
    private Product product;

    public productImage(Long id, String publicId, String url) {
        this.id = id;
        this.publicId = publicId;
        this.url = url;
    }

    public productImage(String url, Product product) {
        this.url="/uploads"+url;
        this.product=product;
        this.publicId=url;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPublicId() {
        return publicId;
    }

    public void setPublicId(String publicId) {
        this.publicId = publicId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
