package com.yunke.common.net.request;
public class MyVoiceListBody implements com.yunke.common.net.request.Body {
    private String isCollect;
    private int pageNum;
    private int pageSize;
    private String voiceType;

    public MyVoiceListBody()
    {
        return;
    }

    public com.yunke.common.net.request.MyVoiceListBody isCollect(String p1)
    {
        this.isCollect = p1;
        return this;
    }

    public com.yunke.common.net.request.MyVoiceListBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.MyVoiceListBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.MyVoiceListBody voiceType(String p1)
    {
        this.voiceType = p1;
        return this;
    }
}
