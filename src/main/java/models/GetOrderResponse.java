package models;

public class GetOrderResponse {
    private OrderInfo order;
    private ItemInfo item;
    private ShippingInfo shipping;

    public GetOrderResponse() {
    }

    public GetOrderResponse(OrderInfo order, ItemInfo item, ShippingInfo shipping) {
        this.order = order;
        this.item = item;
        this.shipping = shipping;
    }

    public OrderInfo getOrder() {
        return order;
    }

    public void setOrder(OrderInfo order) {
        this.order = order;
    }

    public ItemInfo getItem() {
        return item;
    }

    public void setItem(ItemInfo item) {
        this.item = item;
    }

    public ShippingInfo getShipping() {
        return shipping;
    }

    public void setShipping(ShippingInfo shipping) {
        this.shipping = shipping;
    }
}