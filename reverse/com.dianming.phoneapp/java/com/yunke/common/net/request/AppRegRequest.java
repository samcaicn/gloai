package com.yunke.common.net.request;
public class AppRegRequest implements com.yunke.common.net.request.Body {
    String channelId;
    String company;
    String companyCode;
    String device;
    String loginType;
    String password;
    String phone;
    String platform;
    String realName;
    String type;
    String version;
    String ycode;

    public AppRegRequest(String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.channelId = com.yunke.common.i.c().l();
        this.device = com.yunke.common.utils.g.h();
        this.platform = "android";
        this.version = com.yunke.common.utils.g.g();
        this.loginType = com.yunke.common.i.c().l();
        this.password = p2;
        this.phone = p3;
        this.type = p4;
        this.company = p5;
        this.realName = p6;
        this.companyCode = p7;
        this.ycode = p8;
        return;
    }
}
