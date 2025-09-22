package com.payments.paymentsokn.model;

import org.springframework.stereotype.Component;


public class Product {
    int productID;
    String prodName;
    long price;

    public Product(int productID, String prodName, long price) {
        this.productID = productID;
        this.prodName = prodName;
        this.price = price;
    }

    public int getProductID() {
        return productID;
    }

    public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProdName() {
        return prodName;
    }

    public void setProdName(String prodName) {
        this.prodName = prodName;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }
}
