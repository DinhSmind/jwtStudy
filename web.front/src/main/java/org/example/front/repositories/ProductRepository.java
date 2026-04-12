package org.example.front.repositories;

import org.example.common.dto.product.SearchDTO;
import org.example.common.entity.Product;
import org.example.common.form.product.AddForm;
import org.example.common.form.product.DetailForm;
import org.example.front.properties.BaseAppProperties;
import org.example.front.repositories.api.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Repository;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Arrays;
import java.util.List;

@Repository
public class ProductRepository extends BaseRepository{

    private final ApiClient apiClient;


    public ProductRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties,"/api/product");
    }

    public List<Product> list(String token) {
        UriComponentsBuilder builder = apiClient.builder("/list");

        return apiClient.get(builder, new ParameterizedTypeReference<>() {}, token);


    }

    public Product getDetail(Integer id, String token) {
        UriComponentsBuilder builder = apiClient.builder("/" +id);
        return apiClient.get(builder,Product.class,token);
    }

    public void add(AddForm form, String token) {
        UriComponentsBuilder builder = apiClient.builder("/add");
        apiClient.post(builder,form,AddForm.class,token);
    }

    public List<Product> search(SearchDTO dto, String token) {
        UriComponentsBuilder builder = apiClient.builder("/search");
        return apiClient.post(builder,dto, new ParameterizedTypeReference<>() {}, token);

    }

    public void delete(Integer id, String token) {
        UriComponentsBuilder builder = apiClient.builder("/" + id);
        apiClient.delete(builder,Void.class,token);
    }

    public void edit(AddForm form, Integer id, String token) {
        UriComponentsBuilder builder = apiClient.builder("/" + id + "/edit");
         apiClient.post(builder,form,AddForm.class,token);
    }
}
