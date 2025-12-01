package com.example.product.Controller;

import com.example.product.Entity.Product;
import com.example.product.Dto.ProductRequestDTO;
import com.example.product.Service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class ControllerProduct {

    @Autowired
    ProductService productService;

    @PostMapping("/create")
    public Product createProduct(@Valid @RequestBody Product requestObj) {
        Product product = productService.saveProduct(requestObj);
        requestObj.setCreateDate(new Date());
        requestObj.setActiveStatus(true);

        return product;
    }

    @GetMapping("/getAll")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }


    @GetMapping("/getAllActive")
    public List<Product> getAllActive() {
        return productService.getAllActiveProducts();
    }


    @GetMapping("/getById/{id}")
    public Product getProductById(@PathVariable int id) throws Exception {
        return productService.getProductById(id);
    }
    
    @PutMapping("/update")
    public Product updateProduct(@Valid @RequestBody Product product) throws Exception {
        return productService.updateProduct(product);
    }

    //(soft delete)
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) throws Exception {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}





