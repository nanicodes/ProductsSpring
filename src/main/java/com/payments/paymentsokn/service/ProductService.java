package com.payments.paymentsokn.service;

import com.payments.paymentsokn.model.Product;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
public class ProductService {
    Product product;
     List<Product> productList=  new ArrayList<>(Arrays.asList(
            new Product(10,"product1",100),
               new Product(11,"product2",100),
               new Product(12,"product2",100)));;

    public List<Product> getProductsList()
   {


     return productList;
   }

    public Product getProductByID(int prodId)
    {
        return productList.stream().filter((p->p.getProductID()==prodId)).findFirst().get();
    }

    public String addProduct(Product newProduct)
    {
        productList.add(new Product(newProduct.getProductID(),newProduct.getProdName(),newProduct.getPrice()));
        return  productList.contains(newProduct)?"addition success":"addition failed";
    }

    public String deleteProductByID(int prodId)
    {
        System.out.println();
     // Product product1= productList.stream().filter(p-> product.getProductID()==prodId).findFirst().get();
      // productList.remove(product1);
        productList.removeIf(p->p.getProductID()==prodId);
       return "success"+prodId;

    }
}
