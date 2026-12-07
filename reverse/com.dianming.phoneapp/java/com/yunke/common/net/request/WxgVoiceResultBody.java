package com.yunke.common.net.request;
public class WxgVoiceResultBody implements com.yunke.common.net.request.Body {
    private String id;
    private String taskResultInfo;
    private String taskStatus;

    public WxgVoiceResultBody()
    {
        return;
    }

    public com.yunke.common.net.request.WxgVoiceResultBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.WxgVoiceResultBody taskResultInfo(String p1)
    {
        this.taskResultInfo = p1;
        return this;
    }

    public com.yunke.common.net.request.WxgVoiceResultBody taskStatus(String p1)
    {
        this.taskStatus = p1;
        return this;
    }
}
