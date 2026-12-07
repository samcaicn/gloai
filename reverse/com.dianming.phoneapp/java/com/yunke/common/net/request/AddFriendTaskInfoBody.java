package com.yunke.common.net.request;
public class AddFriendTaskInfoBody implements com.yunke.common.net.request.Body {
    private String friendKey;
    private String message;
    private String remark;

    public AddFriendTaskInfoBody()
    {
        return;
    }

    public String getFriendKey()
    {
        return this.friendKey;
    }

    public String getMessage()
    {
        return this.message;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public void setFriendKey(String p1)
    {
        this.friendKey = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setRemark(String p1)
    {
        this.remark = p1;
        return;
    }
}
