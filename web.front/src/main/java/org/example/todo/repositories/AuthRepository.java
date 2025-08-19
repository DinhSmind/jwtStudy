package org.example.todo.repositories;


import org.example.todo.entity.login.LoginUser;
import org.example.todo.form.login.LoginForm;
import org.example.todo.form.login.LoginResponse;
import org.example.todo.form.login.RegisterForm;
import org.example.todo.properties.BaseAppProperties;
import org.example.todo.repositories.api.ApiClient;
import org.springframework.stereotype.Repository;
import org.springframework.web.util.UriComponentsBuilder;

@Repository
public class AuthRepository extends BaseRepository  {

    private final ApiClient apiClient;


    public AuthRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties,"/api/auth");
    }

    public String login(LoginForm loginForm){
        UriComponentsBuilder builder = apiClient.builder("/login");
        LoginResponse response = apiClient.post(builder, loginForm, LoginResponse.class, null);
        if (response != null && response.getToken() != null) {
            return response.getToken();
        } else {
            return null;
        }
    }

    public String validate(LoginForm form) {
        UriComponentsBuilder builder = apiClient.builder("/validate");
         return apiClient.post(builder, form, String.class, null);
    }


    public LoginUser getUserInfo(String token) {
        UriComponentsBuilder builder = apiClient.builder("/user");
        builder.queryParam("token", token);
        return apiClient.get(builder, LoginUser.class, token);
    }

    public String validateRegister(String username) {
        UriComponentsBuilder builder = apiClient.builder("/validateRegister");
        return apiClient.get(builder.queryParam("username", username), String.class, null);
    }

    public void register(RegisterForm registerForm, String token) {
        UriComponentsBuilder builder = apiClient.builder("/register");
        apiClient.post(builder, registerForm, Void.class, token);
    }
}
