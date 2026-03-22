package com.javawebservice_session01.service;

import com.javawebservice_session01.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductService {
    private List<Product>products = new ArrayList<>();
    public ProductService(){
        products.add(new Product(1,"Laptop Asus",1500));
        products.add(new Product(2,"Iphone 17",2000));
        products.add(new Product(3,"Mouse Asus",200));
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product addProduct(Product product){
        products.add(product);
        return product;
    }

    public Product updateProduct(int id, Product newInfo){
        for (Product p : products){
            if (p.getId() == id) {
                p.setName(newInfo.getName());
                p.setPrice(newInfo.getPrice());
                return p;
            }
        }
        return null;
    }

    public boolean deleteProduct(int id){
        return products.removeIf(p->p.getId()==id);
    }

    public List<Product> getAllProduct() {
        return products;
    }
}
