package org.example.todo.repositories.api;


import org.example.todo.properties.BaseAppProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

public class ApiClient {
    private final Logger logger;
    private final RestTemplate restTemplate ;
    private final BaseAppProperties baseAppProperties;
    private final String rootUrl ;

    public ApiClient(BaseAppProperties baseAppProperties, String rootUrl) {
        this.logger = LoggerFactory.getLogger(ApiClient.class);
        this.restTemplate = new RestTemplate();
        this.baseAppProperties = baseAppProperties;
        this.rootUrl = rootUrl;
    }

    public UriComponentsBuilder builder(String relativeUrl) {
        return UriComponentsBuilder.fromHttpUrl(baseAppProperties.getApi().getHost() + rootUrl + relativeUrl);
    }

    public <TResponse> TResponse get(UriComponentsBuilder builder, Class<TResponse> responseType, String bearerToken) {
        loggingBuilder("GET", builder, bearerToken);
        try {
            HttpHeaders headers = new HttpHeaders();
            if (bearerToken != null && !bearerToken.isEmpty()) {
                headers.setBearerAuth(bearerToken);
            }

            HttpEntity<Void> entity = new HttpEntity<>(headers);
            ResponseEntity<TResponse> response = restTemplate.exchange(
                    builder.toUriString(), HttpMethod.GET, entity, responseType
            );

            HttpStatus status = (HttpStatus) response.getStatusCode();
            if (status.is2xxSuccessful()) {
                return response.getBody();
            } else {
                throw new ApiResponseException(builder, response);
            }
        } catch (ApiResponseException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiResponseException(builder, e);
        }
    }

    public <T,R> T post(UriComponentsBuilder builder, R requestBody, Class<T> responseType, String bearerToken) {
        loggingBuilder("POST", builder, bearerToken);
        try {
            HttpHeaders headers = new HttpHeaders();
            if (bearerToken != null && !bearerToken.isEmpty()) {
                headers.setBearerAuth(bearerToken);
            }
            HttpEntity<R> req = new HttpEntity<>(requestBody, headers);
            ResponseEntity<T> response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.POST,
                    req,
                    responseType
            );
            if(response.getStatusCode().is2xxSuccessful()) {
                return response.getBody();
            }
                else{
                    throw new ApiResponseException(builder, response);
                }
            }catch (ApiResponseException e) {
                throw e;
            } catch (Exception e) {
                throw new ApiResponseException(builder, e);
        }
    }

    public <T> void put(UriComponentsBuilder builder, Object requestBody, Class<T> responseType, String bearerToken) {
        loggingBuilder("PUT", builder, bearerToken);
        HttpHeaders headers = new HttpHeaders();
        if (bearerToken != null && !bearerToken.isEmpty()) {
            headers.setBearerAuth(bearerToken);
        }

        HttpEntity<?> entity = new HttpEntity<>(requestBody, headers);
        restTemplate.exchange(builder.toUriString(), HttpMethod.PUT, entity, responseType);
    }

    public <T> void delete(UriComponentsBuilder builder, Class<T> responseType, String bearerToken) {
        loggingBuilder("DELETE", builder, bearerToken);
        try {
            HttpHeaders headers = new HttpHeaders();
            if (bearerToken != null && !bearerToken.isEmpty()) {
                headers.setBearerAuth(bearerToken);
            }

            HttpEntity<?> entity = new HttpEntity<>(headers);
            ResponseEntity<T> response = restTemplate.exchange(
                    builder.toUriString(),
                    HttpMethod.DELETE,
                    entity,
                    responseType
            );

            HttpStatus status = (HttpStatus) response.getStatusCode();
            if (status.is2xxSuccessful()) {
            } else {
                throw new ApiResponseException(builder, response);
            }
        } catch (ApiResponseException e) {
            throw e;
        } catch (Exception e) {
            throw new ApiResponseException(builder, e);
        }
    }


    public <TResponse> TResponse get(UriComponentsBuilder builder, ParameterizedTypeReference<TResponse> responseType, String bearerToken) {
        loggingBuilder("GET", builder, bearerToken);
        HttpHeaders headers = new HttpHeaders();
        if (bearerToken != null && !bearerToken.isEmpty()) {
            headers.setBearerAuth(bearerToken);
        }
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<TResponse> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                responseType
        );
        HttpStatus status = (HttpStatus) response.getStatusCode();
        if (status.is2xxSuccessful()) {
            return response.getBody();
        } else {
            throw new ApiResponseException(builder, response);
        }
    }


    public <TResponse> TResponse post(UriComponentsBuilder builder, Object requestBody, ParameterizedTypeReference<TResponse> responseType, String bearerToken) {
        loggingBuilder("POST", builder, bearerToken);
        try{
        HttpHeaders headers = new HttpHeaders();
        if (bearerToken != null && !bearerToken.isEmpty()) {
            headers.setBearerAuth(bearerToken);
        }

        HttpEntity<Object> requestEntity = new HttpEntity<>(requestBody, headers);

        ResponseEntity<TResponse> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.POST,
                requestEntity,
                responseType
        );

            HttpStatus status = (HttpStatus) response.getStatusCode();
            if (status.is2xxSuccessful()) {
                return response.getBody();
            } else {
                throw new ApiResponseException(builder, response);
            }
        }catch (ApiResponseException e){
            throw e;
        }catch (Exception e){
            throw new ApiResponseException(builder, e);
        }
    }

    private void loggingBuilder(String method, UriComponentsBuilder builder, String bearerToken) {
        String url = builder.toUriString();
        if (bearerToken != null && !bearerToken.isEmpty()) {
            logger.info("{} request to {} with Bearer token", method, url);
        } else {
            logger.info("{} request to {}", method, url);
        }
    }




}
