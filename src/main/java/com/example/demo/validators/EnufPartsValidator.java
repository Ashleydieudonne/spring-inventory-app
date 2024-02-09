package com.example.demo.validators;

import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 *
 *
 *
 *
 */
public class EnufPartsValidator implements ConstraintValidator<ValidEnufParts, Product> {
    @Autowired
    private ApplicationContext context;
    public static  ApplicationContext myContext;

    @Override
    public boolean isValid(Product product, ConstraintValidatorContext constraintValidatorContext) {
        if (context == null) {
            return true;
        }
        if (context != null) {
            myContext = context;
        }

        ProductService repo = myContext.getBean(ProductServiceImpl.class);

        if (product.getId() != 0) {
            Product myProduct = repo.findById((int) product.getId());

            for (Part p : myProduct.getParts()) {
                if (p.getInv() < (product.getInv() - myProduct.getInv())) {
                    return false;
                }
            }

            for (Part part : myProduct.getParts()) {
                if (part.getInv() - 1 < part.getMinInv()) {
                    // The condition checks if adding the new product would cause an associated part to fall below its minimum inventory
                    return false;
                }
            }

            return true;
        } else {
            return true;
        }
    }




}
