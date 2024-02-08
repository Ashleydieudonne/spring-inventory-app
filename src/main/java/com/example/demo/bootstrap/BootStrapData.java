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

        if(partRepository.count()==0){
            OutsourcedPart pool= new OutsourcedPart();
            pool.setCompanyName("Amazon");
            pool.setName("Pool Top");
            pool.setInv(0);
            pool.setMinInv(0);
            pool.setMaxInv(150);
            pool.setPrice(80.0);
            pool.setId(100L);
            outsourcedPartRepository.save(pool);

            OutsourcedPart tableTennis= new OutsourcedPart();
            tableTennis.setCompanyName("Amazon");
            tableTennis.setName("Table Tennis Top");
            tableTennis.setInv(15);
            tableTennis.setMinInv(0);
            tableTennis.setMaxInv(150);
            tableTennis.setPrice(80.0);
            tableTennis.setId(101L);
            outsourcedPartRepository.save(tableTennis);

            OutsourcedPart chess= new OutsourcedPart();
            chess.setCompanyName("Amazon");
            chess.setName("Chess Top");
            chess.setInv(15);
            chess.setMinInv(0);
            chess.setMaxInv(150);
            chess.setPrice(60.0);
            chess.setId(102L);
            outsourcedPartRepository.save(chess);

            OutsourcedPart hockey= new OutsourcedPart();
            hockey.setCompanyName("Amazon");
            hockey.setName("Glide Hockey Top");
            hockey.setInv(15);
            hockey.setMinInv(0);
            hockey.setMaxInv(150);
            hockey.setPrice(120.0);
            hockey.setId(103L);
            outsourcedPartRepository.save(hockey);

            OutsourcedPart foosball= new OutsourcedPart();
            foosball.setCompanyName("Amazon");
            foosball.setName("Glide Hockey Top");
            foosball.setInv(15);
            foosball.setMinInv(0);
            foosball.setMaxInv(150);
            foosball.setPrice(120.0);
            foosball.setId(103L);
            outsourcedPartRepository.save(foosball);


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
            Product steel= new Product("Steel",1000.0,15);
            Product wood= new Product("Wood",800.0,15);
            Product stone= new Product("Stone",1000.0,15);
            Product acrylic= new Product("Acrylic",600.0,15);
            Product glass= new Product("Glass",800.0,15);
            productRepository.save(steel);
            productRepository.save(wood);
            productRepository.save(stone);
            productRepository.save(acrylic);
            productRepository.save(glass);}





        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
