package com.example.demo.controllers;

import com.example.demo.domain.Part;
import com.example.demo.service.PartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.validation.Valid;

@Controller
public class BuyPartController {

    @Autowired
    private PartService partService;

    @GetMapping("/partpurchasesuccess")
    public String displayPurchaseSuccess(@Valid @RequestParam("partID") int theId, Model theModel) {
        Part part = partService.findById(theId);

        if (part.getInv() != 0) {

            part.setInv(part.getInv() - 1);
            partService.save(part);

            return "partpurchasesuccess";
        }
        else {

            return "partpurchasefailure";
        }
    }
}
