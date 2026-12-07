package com.yunke.common.event;
public class OnBindWechatUserInfoEvent implements s2.a {
    private String body;

    public OnBindWechatUserInfoEvent()
    {
        return;
    }

    public com.yunke.common.event.OnBindWechatUserInfoEvent body(String p1)
    {
        this.body = p1;
        return this;
    }

    public String getBody()
    {
        return this.body;
    }
}
