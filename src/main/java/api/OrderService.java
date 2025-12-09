package api;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import models.CreateOrderRequest;
import models.UpdateOrderRequest;
import models.UpdateStatusRequest;

public class OrderService extends BaseService {

    public OrderService(APIRequestContext api) {
        super(api);
    }

    /**
     * Yeni bir sipariş oluşturur. (POST)
     */
    public APIResponse createOrder(CreateOrderRequest orderRequest) {
        return api.post(BASE_URL + "/orders",
                RequestOptions.create().setData(orderRequest));
    }

    /**
     * Sipariş detaylarını getirir. (GET)
     */
    public APIResponse getOrder(String orderId) {
        return api.get(BASE_URL + "/orders/" + orderId);
    }

    /**
     * Siparişi tamamen günceller. (PUT)
     */
    public APIResponse updateOrder(String orderId, UpdateOrderRequest updateRequest) {
        return api.put(BASE_URL + "/orders/" + orderId,
                RequestOptions.create().setData(updateRequest));
    }

    /**
     * Sipariş durumunu kısmi olarak günceller. (PATCH)
     */
    public APIResponse updateOrderStatus(UpdateStatusRequest statusRequest) {
        return api.patch(BASE_URL + "/orders/status",
                RequestOptions.create().setData(statusRequest));
    }
}