package com.jcode.ecomm.seeding;
import com.jcode.ecomm.entity.Product;
import com.jcode.ecomm.repo.Productrepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class Productseeding implements CommandLineRunner{

    private Productrepo Productrepo;
    public Productseeding(Productrepo productrepo){
        this.Productrepo=productrepo;
    }

    @Override
    public void run(String... args) throws Exception {
        if(Productrepo.count()==0){
            List<Product> demoproduct;
            demoproduct = List.of(new Product(null, "Apple iPhone 15", 799.0, "SmartPhone with A16 Chip","apple", 5.0, "oppo", 99, 5 ,List.of("/products/1.png")),
                    new Product(null, "Samsung Galaxy S23", 749.0, "Flagship Android with Snapdragon 8 Gen 2","ios", 5.0 , "Phones", 100, 8,List.of("/products/2.png")));
            Productrepo.saveAll(demoproduct);
            System.out.println("seeding product has been added");
        }else{
            System.out.println("seeding product has already added");
        }

    }
}
