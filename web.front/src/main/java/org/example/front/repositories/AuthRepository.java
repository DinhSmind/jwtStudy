package org.example.front.repositories;



import org.example.common.form.login.LoginForm;
import org.example.common.form.login.LoginResponse;
import org.example.common.form.login.RegisterForm;
import org.example.front.properties.BaseAppProperties;
import org.example.front.repositories.api.ApiClient;
import org.springframework.stereotype.Repository;
import org.springframework.web.util.UriComponentsBuilder;

@Repository
public class AuthRepository extends BaseRepository  {

    private final ApiClient apiClient;


    public AuthRepository(BaseAppProperties baseAppProperties) {
        super(baseAppProperties);
        this.apiClient = new ApiClient(baseAppProperties,"/api/auth");
    }

    public LoginResponse login(LoginForm loginForm){
        UriComponentsBuilder builder = apiClient.builder("/login");
        LoginResponse response = apiClient.post(builder, loginForm, LoginResponse.class, null);
        return response;
    }

    public String validate(LoginForm form) {
        UriComponentsBuilder builder = apiClient.builder("/validate");
         return apiClient.post(builder, form, String.class, null);
    }


    public String validateRegister(String username) {
        UriComponentsBuilder builder = apiClient.builder("/validateRegister");
        return apiClient.get(builder.queryParam("username", username), String.class, null);
    }

    public void register(RegisterForm registerForm) {
        UriComponentsBuilder builder = apiClient.builder("/register");
        apiClient.post(builder, registerForm, Void.class, null);
    }
}
