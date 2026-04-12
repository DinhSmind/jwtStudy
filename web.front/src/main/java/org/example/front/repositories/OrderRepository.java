package org.example.front.repositories;

import org.example.common.entity.Order;
import org.example.front.properties.BaseAppProperties;
import org.example.front.repositories.api.ApiClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Repository;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@Repository
public class OrderRepository extends BaseRepository {

    private final ApiClient apiClient;

    public OrderRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties,"/api/order");
    }

    public List<Order> getList(String token) {
        UriComponentsBuilder builder = apiClient.builder("/list");

        return apiClient.get(builder, new ParameterizedTypeReference<>() {}, token);
    }

    public Order getDetail(Integer id, String token) {
        UriComponentsBuilder builder = apiClient.builder("/" + id);

        return apiClient.get(builder,Order.class,token);
    }

    public void update(Integer id, String token, Integer statusId) {
        UriComponentsBuilder builder = apiClient.builder("/" + id);
        builder.queryParam("statusId", statusId);
         apiClient.post(builder,null, Void.class,token);
    }
}
