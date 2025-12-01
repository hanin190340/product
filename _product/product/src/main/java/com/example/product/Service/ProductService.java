package com.example.product.Service;

import com.example.product.Dto.ProductRequest;
import com.example.product.Entity.Product;
import com.example.product.Repository.RepositoryProduct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    RepositoryProduct repositoryProduct;

    public List<Product> getAllProducts() {
        return repositoryProduct.findAll();
    }

    public Product saveProduct(ProductRequest productRequest) {
        Product product = ProductRequest.toEntity(productRequest);
        product.setCreateDate(new java.util.Date());
        product.setActiveStatus(Boolean.TRUE);
        return repositoryProduct.save(product);
    }
    public List<Product> getAllActiveProducts() {
        List<Product> allProducts = repositoryProduct.findAll();
        List<Product> activeProducts = new ArrayList<>();
        for (Product p : allProducts) {
            if (Boolean.TRUE.equals(p.getActiveStatus())) {
                activeProducts.add(p);
            }
        }

        return activeProducts;
    }



    public Product updateProduct(ProductRequest productRequest) throws Exception {
        Product product = ProductRequest.toEntity(productRequest);
        Product existingProduct = repositoryProduct.findById(product.getId()).get();
        if (!Boolean.TRUE.equals(existingProduct.getActiveStatus())) {
            throw new Exception("Product is not active");
        }

        if (existingProduct.getActiveStatus()) {
            product.setUpdatedDate(new Date());
            product.setCreateDate(existingProduct.getCreateDate());
            product.setActiveStatus(existingProduct.getActiveStatus());

            return repositoryProduct.save(product);
        } else {
            throw new Exception("Product not found");
        }
    }

    public void deleteProduct(Integer id) throws Exception {
        Product existingProduct = repositoryProduct.findById(id).get();
        System.out.println(existingProduct.getActiveStatus());
        if (existingProduct != null && existingProduct.getActiveStatus()) {
            existingProduct.setUpdatedDate(new java.util.Date());
            existingProduct.setActiveStatus(false);
            repositoryProduct.save(existingProduct);
        } else {
            throw new Exception("Product not found");
        }
    }

    public Product getProductById(Integer id) throws Exception {
        Product existingProduct = repositoryProduct.findById(id).get();
        System.out.println(existingProduct);
        if (existingProduct != null && existingProduct.getActiveStatus()) {
            return existingProduct;
        } else {
            throw new Exception("Product not found");
        }
    }

}
