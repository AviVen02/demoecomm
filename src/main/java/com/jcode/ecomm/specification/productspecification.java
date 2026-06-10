package com.jcode.ecomm.specification;

import com.jcode.ecomm.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class productspecification {
    public static Specification<Product> hasCatalog(String catalog){
        return (root, query, cb) -> cb.equal(root.get("catalog"), catalog);
    }
    public static Specification<Product> minPrice(Double minPrice) {
        return (root, query, cb) -> cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    public static Specification<Product> maxPrice(Double maxPrice) {
        return (root, query, cb) -> cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    public static Specification<Product> likename(String keyword){
        if(keyword == null || keyword.isEmpty() ){
            return null;
        }
        return ((root, query, criteriaBuilder) -> criteriaBuilder.or(
                criteriaBuilder.like(root.get("name"),"%"+keyword.toLowerCase()+"%"),criteriaBuilder.like(root.get("description"),"%"+keyword.toLowerCase()+"%")
                ));
    }

}
