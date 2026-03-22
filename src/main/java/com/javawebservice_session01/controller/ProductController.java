package com.javawebservice_session01.controller;

import com.javawebservice_session01.entity.Product;
import com.javawebservice_session01.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/produsts")

public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getProducts(){
        return productService.getAllProduct();
    }

    @PostMapping
    public  Product createProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id,@RequestBody Product product){
        return productService.updateProduct(id,product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id){
        boolean isDeleted = productService.deleteProduct(id);
        if (isDeleted){
            return "Xóa thành công sản phẩm ID: "+ id;
        }else {
            return "Không tìm thấy sản phẩm để xóa";
        }
    }
}
