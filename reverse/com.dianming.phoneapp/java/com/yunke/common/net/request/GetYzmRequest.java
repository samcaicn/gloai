package com.yunke.common.net.request;
public class GetYzmRequest implements com.yunke.common.net.request.Body {
    String phone;
    String security;
    String timestamp;
    String type;

    public GetYzmRequest(String p2, String p3, String p4)
    {
        this.phone = p2;
        this.timestamp = p3;
        this.type = p4;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append(p2);
        v0_1.append("&");
        v0_1.append(p4);
        v0_1.append("&");
        v0_1.append(p3);
        try {
            this.security = com.yunke.common.utils.c.f(v0_1.toString());
        } catch (Exception) {
        }
        return;
    }
}
