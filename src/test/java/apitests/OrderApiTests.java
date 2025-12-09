package apitests;

import api.OrderService;
import base.BaseApiTest;
import com.google.gson.Gson;
import com.microsoft.playwright.APIResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import models.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderApiTests extends BaseApiTest {

    private OrderService orderService;
    private final Gson gson = new Gson();
    private static final String MOCK_ORDER_ID = "MOCK-ORDER-001";

    @BeforeEach
    void initService() {
        orderService = new OrderService(api);
    }

    // ====================================================================
    //                    1) CREATE ORDER TESTS (POST)
    // ====================================================================

    @Test
    void createOrder_positive_shouldReturnCreatedOrder() {
        mockApiRoute("*/orders", 201, """
                {
                  "orderId": "MOCK-ORDER-001",
                  "status": "CREATED",
                  "quantity": 2
                }
                """);

        ProductDetailsRequest productDetails = new ProductDetailsRequest(555, 2);
        CreateOrderRequest request = new CreateOrderRequest(1001, 3001, productDetails);

        APIResponse response = orderService.createOrder(request);

        assertEquals(201, response.status());
        CreateOrderResponse responseBody = gson.fromJson(response.text(), CreateOrderResponse.class);

        assertEquals(MOCK_ORDER_ID, responseBody.getOrderId());
        assertEquals("CREATED", responseBody.getStatus());
        assertEquals(2, responseBody.getQuantity());
    }

    @Test
    void createOrder_negative_400_missingUserId() {
        mockApiRoute("*/orders", 400, "{\"message\": \"userId is mandatory\"}");

        ProductDetailsRequest productDetails = new ProductDetailsRequest(555, 2);
        CreateOrderRequest request = new CreateOrderRequest(0, 3001, productDetails);

        APIResponse response = orderService.createOrder(request);

        assertEquals(400, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("userId is mandatory", error.getMessage());
    }

    @Test
    void createOrder_negative_400_invalidQuantity() {
        mockApiRoute("*/orders", 400, "{\"message\": \"quantity must be greater than 0\"}");

        ProductDetailsRequest productDetails = new ProductDetailsRequest(555, -1);
        CreateOrderRequest request = new CreateOrderRequest(1001, 3001, productDetails);

        APIResponse response = orderService.createOrder(request);

        assertEquals(400, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("quantity must be greater than 0", error.getMessage());
    }

    @Test
    void createOrder_negative_404_productNotFound() {
        mockApiRoute("*/orders", 404, "{\"message\": \"Product not found\"}");

        ProductDetailsRequest productDetails = new ProductDetailsRequest(9999, 1);
        CreateOrderRequest request = new CreateOrderRequest(1001, 3001, productDetails);

        APIResponse response = orderService.createOrder(request);

        assertEquals(404, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("Product not found", error.getMessage());
    }

    // ====================================================================
    //                    2) GET ORDER TESTS (GET)
    // ====================================================================

    @Test
    void getOrder_positive_shouldReturnOrderDetails() {
        mockApiRoute("*/orders/" + MOCK_ORDER_ID, 200, """
                {
                  "order": { "id": "MOCK-ORDER-001", "status": "CREATED" },
                  "item": { "productId": 555, "quantity": 2 },
                  "shipping": { "addressId": 3001 }
                }
                """);

        APIResponse response = orderService.getOrder(MOCK_ORDER_ID);

        assertEquals(200, response.status());
        GetOrderResponse responseBody = gson.fromJson(response.text(), GetOrderResponse.class);

        assertEquals(MOCK_ORDER_ID, responseBody.getOrder().getId());
        assertEquals("CREATED", responseBody.getOrder().getStatus());
        assertEquals(555, responseBody.getItem().getProductId());
    }

    @Test
    void getOrder_negative_404_orderNotFound() {
        mockApiRoute("*/orders/UNKNOWN", 404, "{\"message\": \"Order not found\"}");

        APIResponse response = orderService.getOrder("UNKNOWN");

        assertEquals(404, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("Order not found", error.getMessage());
    }

    // ====================================================================
    //                    3) UPDATE ORDER TESTS (PUT)
    // ====================================================================

    @Test
    void updateOrder_put_positive_shouldReturnUpdatedOrder() {
        mockApiRoute("*/orders/" + MOCK_ORDER_ID, 200, """
                {
                  "orderId": "MOCK-ORDER-001",
                  "status": "UPDATED",
                  "quantity": 5
                }
                """);

        UpdateOrderRequest request = new UpdateOrderRequest("UPDATED", 5);
        APIResponse response = orderService.updateOrder(MOCK_ORDER_ID, request);

        assertEquals(200, response.status());
        UpdateOrderResponse responseBody = gson.fromJson(response.text(), UpdateOrderResponse.class);

        assertEquals("UPDATED", responseBody.getStatus());
        assertEquals(5, responseBody.getQuantity());
    }

    @Test
    void updateOrder_put_negative_400_invalidQuantity() {
        mockApiRoute("*/orders/" + MOCK_ORDER_ID, 400, "{\"message\": \"quantity must be greater than 0\"}");

        UpdateOrderRequest request = new UpdateOrderRequest("UPDATED", -5);
        APIResponse response = orderService.updateOrder(MOCK_ORDER_ID, request);

        assertEquals(400, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("quantity must be greater than 0", error.getMessage());
    }

    // ====================================================================
    //                    4) UPDATE STATUS TESTS (PATCH)
    // ====================================================================

    @Test
    void updateStatus_patch_positive_shouldReturnNewStatus() {
        mockApiRoute("*/orders/status", 200, """
                {
                  "orderId": "MOCK-ORDER-001",
                  "status": "SHIPPED"
                }
                """);

        UpdateStatusRequest request = new UpdateStatusRequest(MOCK_ORDER_ID, "SHIPPED");
        APIResponse response = orderService.updateOrderStatus(request);

        assertEquals(200, response.status());
        UpdateStatusResponse responseBody = gson.fromJson(response.text(), UpdateStatusResponse.class);

        assertEquals("SHIPPED", responseBody.getStatus());
    }

    @Test
    void updateStatus_patch_negative_400_invalidStatus() {
        mockApiRoute("*/orders/status", 400, "{\"message\": \"Invalid status\"}");

        UpdateStatusRequest request = new UpdateStatusRequest(MOCK_ORDER_ID, "UNKNOWN_STATUS");
        APIResponse response = orderService.updateOrderStatus(request);

        assertEquals(400, response.status());
        ErrorResponse error = gson.fromJson(response.text(), ErrorResponse.class);
        assertEquals("Invalid status", error.getMessage());
    }
}