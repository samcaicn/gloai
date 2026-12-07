package com.yunke.common.net.request;
public class OrderBody implements com.yunke.common.net.request.Body {
    private String orderId;

    public OrderBody()
    {
        return;
    }

    public com.yunke.common.net.request.OrderBody orderId(String p1)
    {
        this.orderId = p1;
        return this;
    }
}
