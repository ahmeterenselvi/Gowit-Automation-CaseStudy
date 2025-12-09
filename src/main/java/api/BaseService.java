package api;

import com.google.gson.Gson;
import com.microsoft.playwright.APIRequestContext;

public class BaseService {
    protected final APIRequestContext api;
    protected final Gson gson;

    protected static final String BASE_URL = "http://mock-server";

    public BaseService(APIRequestContext api) {
        this.api = api;
        this.gson = new Gson();
    }
}