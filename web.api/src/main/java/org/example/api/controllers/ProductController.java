package org.example.api.controllers;

import org.example.api.services.ProductService;
import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/list")
    public List<Product> productList(){
        return productService.productList();
    }

    @GetMapping("/{id}")
    public Product detail(@PathVariable Integer id){
        return productService.getDetail(id);
    }

    @PostMapping("/add")
    public void add(@RequestBody AddForm form){
        productService.add(form);
    }

    @PostMapping("/search")
    public List<Product> searchList(@RequestBody SearchDTO dto){
        return productService.search(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        productService.delete(id);
    }

    @PostMapping("/{id}/edit")
    public void edit(@RequestBody AddForm form){
        productService.edit(form);
    }
}
