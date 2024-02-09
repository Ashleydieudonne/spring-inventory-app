package com.example.demo.bootstrap;

import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if(outsourcedPartRepository.count()==0){
            OutsourcedPart choc= new OutsourcedPart();
            choc.setCompanyName("Whole Foods");
            choc.setName("Chocolate Chips");
            choc.setInv(15);
            choc.setMinInv(0);
            choc.setMaxInv(150);
            choc.setPrice(3.25);
            choc.setId(100L);
            outsourcedPartRepository.save(choc);

            OutsourcedPart banana= new OutsourcedPart();
            banana.setCompanyName("Whole Foods");
            banana.setName("Sliced Bananas");
            banana.setInv(15);
            banana.setMinInv(0);
            banana.setMaxInv(150);
            banana.setPrice(3.25);
            banana.setId(101L);
            outsourcedPartRepository.save(banana);

            OutsourcedPart sprinkles= new OutsourcedPart();
            sprinkles.setCompanyName("Whole Foods");
            sprinkles.setName("Sprinkles");
            sprinkles.setInv(15);
            sprinkles.setMinInv(0);
            sprinkles.setMaxInv(150);
            sprinkles.setPrice(3.25);
            sprinkles.setId(102L);
            outsourcedPartRepository.save(sprinkles);

            OutsourcedPart caramel= new OutsourcedPart();
            caramel.setCompanyName("Whole Foods");
            caramel.setName("Caramel Drizzle");
            caramel.setInv(15);
            caramel.setMinInv(0);
            caramel.setMaxInv(150);
            caramel.setPrice(3.25);
            caramel.setId(103L);
            outsourcedPartRepository.save(caramel);

            OutsourcedPart cookies= new OutsourcedPart();
            cookies.setCompanyName("Whole Foods");
            cookies.setName("Cookies");
            cookies.setInv(15);
            cookies.setMinInv(0);
            cookies.setMaxInv(150);
            cookies.setPrice(3.25);
            cookies.setId(104L);
            outsourcedPartRepository.save(cookies);


        }

        /*OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */


        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        if(productRepository.count()==0){
            Product birthday= new Product("Birthday Cake",10.0,15);
            Product mint= new Product("Mint Chocolate Chip",10.0,15);
            Product split= new Product("Banana Split",10.0,15);
            Product coffee= new Product("Coffee",10.0,15);
            Product oreo= new Product("Oreo",10.0,15);
            productRepository.save(birthday);
            productRepository.save(mint);
            productRepository.save(split);
            productRepository.save(coffee);
            productRepository.save(oreo);}





        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
