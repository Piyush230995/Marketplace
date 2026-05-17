package com.Marketplace.Marketplace.Controller;

import com.Marketplace.Marketplace.Model.Product;
import com.Marketplace.Marketplace.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>>  getProducts() {

        List<Product> products = productService.getProducts();

        if (products.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(products, HttpStatus.OK);
        }
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id) {

        Product product = productService.getProduct(id);

        if (product != null) {
            return new ResponseEntity<>(product,  HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping(value = "/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(@RequestPart ("product") Product product, @RequestPart ("imageFile") MultipartFile imageFile) {
        try{
            Product saved = productService.addProduct(product, imageFile);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);

        }catch (Exception e){
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int id) {

        Product product =  productService.getProduct(id);
        byte[] image = product.getImageData();
        return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(image);
    }



    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart  Product product, @RequestPart MultipartFile imageFile) {
        try{
            Product prod = productService.updateProduct(product, imageFile);
            return new ResponseEntity<>("Updated", HttpStatus.CREATED);

        }catch (Exception e){
            return new ResponseEntity<>("Failed to Update", HttpStatus.BAD_REQUEST);
        }

    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity <String> deleteProduct(@PathVariable int id) {

        Product prod = productService.getProduct(id);

        if (prod != null) {
            productService.deleteProduct(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Failed to Delete", HttpStatus.BAD_REQUEST);
        }

    }

    @PostMapping("/test")
    public String test(@RequestBody Product product) {
        return "OK";
    }

}
