package com.jcode.ecomm.controller;

import com.jcode.ecomm.entity.Product;
import com.jcode.ecomm.service.Productservice;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ecomm/product")
public class Productcontroller {

    private Productservice Productservice;
    public Productcontroller(Productservice productservice){
        this.Productservice=productservice;
    }

    @GetMapping("/all")
    public List<Product> getallthedata(){
        return Productservice.getallthedata();
    }

    @GetMapping("/allbypage")
    public Page<Product> pagemethod(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size){
        return Productservice.gellbypagination(page, size);
    }

    @GetMapping("/{id}")
    public Product productbyid(@PathVariable Long id){
        return Productservice.productbyid(id);
    }

    @GetMapping("spec")
    public Page<Product> specification(@RequestParam(required  = false)String catalog,
                                       @RequestParam(required = false)Double minPrice,
                                       @RequestParam(required = false)Double maxPrice,@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "5")int size){
        return Productservice.specification(catalog,minPrice,maxPrice,page,size);

    }
    @GetMapping("like")
    public Page<Product> likename(@RequestParam(required  = false ) String keyword,@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "4")int size){
        return Productservice.productlike(keyword,page,size);
    }
}
