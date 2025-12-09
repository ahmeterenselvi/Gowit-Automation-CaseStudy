package models;

public class CreateOrderRequest {
    private int userId;
    private int addressId;
    private ProductDetailsRequest productDetails;

    public CreateOrderRequest() {
    }

    public CreateOrderRequest(int userId, int addressId, ProductDetailsRequest productDetails) {
        this.userId = userId;
        this.addressId = addressId;
        this.productDetails = productDetails;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public ProductDetailsRequest getProductDetails() {
        return productDetails;
    }

    public void setProductDetails(ProductDetailsRequest productDetails) {
        this.productDetails = productDetails;
    }
}