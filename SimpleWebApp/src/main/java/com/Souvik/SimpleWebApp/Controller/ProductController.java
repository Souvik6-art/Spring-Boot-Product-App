package com.Souvik.SimpleWebApp.Controller;

import com.Souvik.SimpleWebApp.Model.Product;
import com.Souvik.SimpleWebApp.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/Api")
public class ProductController {
@Autowired
    private ProductService service; // creating the reference of the annotation in productservice

    @RequestMapping("/")
    public String greet (){
        return " Hello Souvik Mondal" ;
    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){

        return service.getAllProducts();
}
public Product getProduct(@PathVariable int id){
        return service.getProductById(id);
}

}
