package com.jcode.ecomm.service;

import com.jcode.ecomm.entity.Product;
import com.jcode.ecomm.repo.Productrepo;
import com.jcode.ecomm.specification.productspecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class Productservice {


    private Productrepo Productrepo;
    public Productservice(Productrepo productrepo){
        this.Productrepo=productrepo;
    }

    public List<Product> getallthedata() {
        return Productrepo.findAll();
    }

    public Page<Product> gellbypagination(int page, int size) {
        Pageable pageable= PageRequest.of(page,size);
        return Productrepo.findAll(pageable);
    }

    public Product productbyid(Long id) {
      return Productrepo.findById(id).orElseThrow(()->new RuntimeException("product can't find by given id"+id));
    }


    public Page<Product> specification(String catalog, Double minPrice, Double maxPrice,int page,int size) {
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        if (catalog != null && !catalog.isBlank()) {
            spec = spec.and(productspecification.hasCatalog(catalog));
        }

        if (minPrice > 0 || minPrice != null) {
            spec = spec.and(productspecification.minPrice(minPrice));
        }

        if (maxPrice > 0 || maxPrice !=null) {
            spec = spec.and(productspecification.maxPrice(maxPrice));
        }
        Pageable p = PageRequest.of(page,size);
        return Productrepo.findAll(spec,p);
    }

    public Page<Product> productlike(String keyword,int page,int size){
        Specification<Product> spec=(root, query, cb) -> cb.conjunction();
        if(keyword != null || !keyword.isEmpty()){
            spec=spec.and(productspecification.likename(keyword));
        }
        Pageable p=PageRequest.of(page,size);
        return Productrepo.findAll(spec,p);
    }


}
