package org.example.front.repositories.api;

import org.springframework.web.util.UriComponentsBuilder;

public class ApiResponseException extends RuntimeException{
    private UriComponentsBuilder builder;
    private Object response;

    public ApiResponseException(UriComponentsBuilder builder, Object response) {
        super("API実行時にエラーが発生しました。 ");
        this.builder = builder;
        this.response = response;
    }

    public UriComponentsBuilder getBuilder() {
        return builder;
    }

    public Object getResponse() {
        return response;
    }
}
