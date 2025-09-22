package com.payments.paymentsokn.controller;

import com.payments.paymentsokn.model.*;
import com.payments.paymentsokn.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController

public class ProductController {
    @Autowired
    ProductService productService;

    @GetMapping("/products")
     List<Product> products()
     {
         return  productService.getProductsList();

     }

     @GetMapping("/products/{prodID}")
      Product  getProduct(@PathVariable int prodID)
     {
       return   productService.getProductByID(prodID);
     }

     @PostMapping("/products/addProduct")
    String addProduct(@RequestBody Product product)
     {
       return  productService.addProduct(product);
     }

     @DeleteMapping("/products/deleteProduct/{prodID}")
     String deleteProductByID(@PathVariable int prodID)
     {
         return   productService.deleteProductByID(prodID);
     }

}
