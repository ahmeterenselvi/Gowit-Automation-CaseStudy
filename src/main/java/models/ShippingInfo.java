package models;

public class ShippingInfo {
    private int addressId;

    public ShippingInfo() {
    }

    public ShippingInfo(int addressId) {
        this.addressId = addressId;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }
}