package com.yunke.common.net.request;
public class CheckCodeRequest implements com.yunke.common.net.request.Body {
    String code;
    String phone;
    String security;
    String timestamp;
    String type;

    public CheckCodeRequest(String p1, String p2, String p3, String p4)
    {
        this.phone = p1;
        this.timestamp = p2;
        this.type = p3;
        this.code = p4;
        StringBuilder v4_2 = new StringBuilder();
        v4_2.append(p1);
        v4_2.append("&");
        v4_2.append(p3);
        v4_2.append("&");
        v4_2.append(p2);
        try {
            this.security = com.yunke.common.utils.c.f(v4_2.toString());
        } catch (Exception) {
        }
        return;
    }
}
