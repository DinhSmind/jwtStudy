package org.example.front.repositories;

import org.example.common.entity.Customer;
import org.example.front.properties.BaseAppProperties;
import org.example.front.repositories.api.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Repository;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Repository
public class CustomerRepository extends BaseRepository {

    private final ApiClient apiClient;

    public CustomerRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties,"/api/customer");
    }


    public List<Customer> getList(String token) {
        UriComponentsBuilder builder = apiClient.builder("/list");
        return apiClient.get(builder, new ParameterizedTypeReference<>() {},token);
    }

    public Customer getDetail(String token, Integer id) {
        UriComponentsBuilder builder = apiClient.builder("/id");
        return apiClient.get(builder,Customer.class,token);
    }
}
