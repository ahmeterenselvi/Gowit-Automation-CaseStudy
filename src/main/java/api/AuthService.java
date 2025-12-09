package api;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import models.LoginRequest;

public class AuthService extends BaseService {

    public AuthService(APIRequestContext api) {
        super(api);
    }

    /**
     * Kullanıcı girişi için POST isteği gönderir.
     * Endpoint: /auth/login
     *
     * @param loginRequest Kullanıcı adı ve şifre içeren istek gövdesi.
     * @return APIResponse nesnesi (Status code, body vb. içerir).
     */
    public APIResponse login(LoginRequest loginRequest) {
        return api.post(BASE_URL + "/auth/login",
                RequestOptions.create().setData(loginRequest));
    }
}