package com.yunke.common.net.request;
public class AutoReplySendMsgsBody implements com.yunke.common.net.request.Body {
    private String content;
    private String id;
    private String reason;
    private int status;
    private int type;

    public AutoReplySendMsgsBody()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getId()
    {
        return this.id;
    }

    public String getReason()
    {
        return this.reason;
    }

    public int getStatus()
    {
        return this.status;
    }

    public int getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setReason(String p1)
    {
        this.reason = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
