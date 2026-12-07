package com.yunke.common.net.request;
public class AppLoginRequest implements com.yunke.common.net.request.Body {
    String channelId;
    String companyCode;
    String device;
    String loginType;
    String password;
    String phone;
    String platform;
    String version;
    String yCode;

    public AppLoginRequest(String p2, String p3, String p4, String p5)
    {
        this.channelId = com.yunke.common.i.c().l();
        this.device = com.yunke.common.utils.g.h();
        this.platform = "android";
        this.version = com.yunke.common.utils.g.g();
        this.loginType = com.yunke.common.i.c().l();
        this.password = p2;
        this.phone = p3;
        this.yCode = p4;
        this.companyCode = p5;
        return;
    }
}
