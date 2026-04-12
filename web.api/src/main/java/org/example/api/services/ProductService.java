package org.example.api.services;

import org.example.api.repositories.ProductRepository;
import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.jooq.tools.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.util.ObjectUtils.isEmpty;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> productList(){
        List<Product> list =  productRepository.productList();
        return list;
    }

    public Product getDetail(Integer id) {
        return productRepository.getDetail(id);
    }

    public void add(AddForm form) {
        productRepository.addProduct(form);
    }

    public List<Product> search(SearchDTO dto) {
        if(StringUtils.isBlank(dto.getName())){
            return productRepository.productList();
        }
        return productRepository.search(dto);
    }

    public void delete(Integer id) {
        productRepository.delete(id);
    }

    public void edit(AddForm form) {
        productRepository.edit(form);
    }
}
