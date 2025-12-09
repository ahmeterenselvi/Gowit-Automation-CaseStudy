package models;

public class CreateOrderResponse {
    private String orderId;
    private String status;
    private int quantity;

    public CreateOrderResponse() {
    }

    public CreateOrderResponse(String orderId, String status, int quantity) {
        this.orderId = orderId;
        this.status = status;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}