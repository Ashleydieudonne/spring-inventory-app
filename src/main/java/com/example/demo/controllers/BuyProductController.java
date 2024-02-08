package com.example.demo.controllers;

import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

@Controller
public class BuyProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/productpurchasesuccess")
    public String displayPurchaseSuccess(@RequestParam("productID") int theId, Model theModel) {
        Product product = productService.findById(theId);

        if (product.getInv() != 0) {
            product.setInv(product.getInv() - 1);
            productService.save(product);

            return "productpurchasesuccess";
        }

        else {
            return "productpurchasefailure";
        }
    }
}
