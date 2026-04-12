package org.example.front.services;

import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.example.common.form.product.DetailForm;
import org.example.front.repositories.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product getDetail(Integer id, String token) {
        return productRepository.getDetail(id,token);
    }

    public List<Product> list(String token){
        return productRepository.list(token);
    }

    public void add(AddForm form, String token) {
        productRepository.add(form,token);
    }

    public List<Product> search(SearchDTO dto, String token) {
        return productRepository.search(dto, token);
    }

    public void delete(Integer id, String token) {
        productRepository.delete(id,token);

    }

    public void edit(AddForm form, Integer id, String token) {
        productRepository.edit(form,id,token);
    }
}
