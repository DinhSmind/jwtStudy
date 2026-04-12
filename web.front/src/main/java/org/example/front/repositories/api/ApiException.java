package org.example.front.repositories.api;

import org.springframework.web.util.UriComponentsBuilder;

public class ApiException extends RuntimeException {

    public ApiException(UriComponentsBuilder builder){
        super("API実行時にエラーが発生しました: " );
        this.builder = builder;
    }

    public ApiException(UriComponentsBuilder builder, Throwable e) {
        super("API実行時にエラーが発生しました: " , e);
        this.builder = builder;
    }

    public ApiException(UriComponentsBuilder builder, Throwable e, String errorMessage) {
        super( errorMessage, e);
        this.builder = builder;
    }

    private UriComponentsBuilder builder;

    public UriComponentsBuilder getBuilder(){
        return builder;
    }
}
