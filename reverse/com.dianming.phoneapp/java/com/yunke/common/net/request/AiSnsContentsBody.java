package com.yunke.common.net.request;
public class AiSnsContentsBody implements com.yunke.common.net.request.Body {
    private String content;
    private String cusWxNickName;
    private String otherId;
    private String sendTime;
    private String wxAvatar;
    private String wxId;
    private String wxNickName;

    public AiSnsContentsBody()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getCusWxNickName()
    {
        return this.cusWxNickName;
    }

    public String getOtherId()
    {
        return this.otherId;
    }

    public String getSendTime()
    {
        return this.sendTime;
    }

    public String getWxAvatar()
    {
        return this.wxAvatar;
    }

    public String getWxId()
    {
        return this.wxId;
    }

    public String getWxNickName()
    {
        return this.wxNickName;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCusWxNickName(String p1)
    {
        this.cusWxNickName = p1;
        return;
    }

    public void setOtherId(String p1)
    {
        this.otherId = p1;
        return;
    }

    public void setSendTime(String p1)
    {
        this.sendTime = p1;
        return;
    }

    public void setWxAvatar(String p1)
    {
        this.wxAvatar = p1;
        return;
    }

    public void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }

    public void setWxNickName(String p1)
    {
        this.wxNickName = p1;
        return;
    }
}
