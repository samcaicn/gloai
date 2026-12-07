package com.yunke.common.net.request;
public class WechatDeleteMessageBody implements com.yunke.common.net.request.Body {
    private java.util.HashMap data;
    private String talker;
    private long timeMillim;
    private String type;
    private String wxId;

    public WechatDeleteMessageBody()
    {
        return;
    }

    public com.yunke.common.net.request.WechatDeleteMessageBody data(java.util.HashMap p1)
    {
        this.data = p1;
        return this;
    }

    public com.yunke.common.net.request.WechatDeleteMessageBody talker(String p1)
    {
        this.talker = p1;
        return this;
    }

    public com.yunke.common.net.request.WechatDeleteMessageBody timeMillim(long p1)
    {
        this.timeMillim = p1;
        return this;
    }

    public com.yunke.common.net.request.WechatDeleteMessageBody type(String p1)
    {
        this.type = p1;
        return this;
    }

    public com.yunke.common.net.request.WechatDeleteMessageBody wxId(String p1)
    {
        this.wxId = p1;
        return this;
    }
}
