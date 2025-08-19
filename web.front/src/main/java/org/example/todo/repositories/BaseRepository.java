package org.example.todo.repositories;


import org.example.todo.properties.BaseAppProperties;
import org.springframework.web.client.RestTemplate;

public abstract class BaseRepository {

    protected final RestTemplate restTemplate;
    protected final BaseAppProperties baseAppProperties;

    public BaseRepository(BaseAppProperties baseAppProperties) {
        this.restTemplate = new RestTemplate();
        this.baseAppProperties = baseAppProperties;
    }


}
