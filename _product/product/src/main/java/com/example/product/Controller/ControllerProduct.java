package com.example.product.Controller;

import com.example.product.Entity.Product;
import com.example.product.Entity.ProductRequestDTO;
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
    public Product createProduct(@RequestBody Product requestObj) {
        Product product = productService.saveProduct(requestObj);
        requestObj.setCreateDate(new Date());
        requestObj.setActiveStatus(true);

        return product;
    }
    @PostMapping("createProduct")
    public String createProduct(@Valid @RequestBody ProductRequestDTO request) {
        Product product = Product.builder()
                .name(request.getName())
                .category(request.getCategory())
                .price(request.getPrice())
                .availableQuantity(request.getAvailableQuantity())
                .build();
        productService.saveProduct(product);
        return "Added Product with ID: " + product.getId();
    }
    @GetMapping("/getAll")
    public List<Product> getAllProducts() {
        List<Product> responseList = productService.getAllProducts();
        return responseList;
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
    public Product updateProduct(@RequestBody Product updateObjFromUser) throws Exception {
        return productService.updateProduct(updateObjFromUser);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) throws Exception {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}
