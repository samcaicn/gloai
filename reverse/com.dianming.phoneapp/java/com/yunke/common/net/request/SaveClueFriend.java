package com.yunke.common.net.request;
public class SaveClueFriend implements com.yunke.common.net.request.Body {
    private String clueId;
    private String phone;
    private String region;
    private String userName;

    public SaveClueFriend()
    {
        return;
    }

    public String getClueId()
    {
        return this.clueId;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getRegion()
    {
        return this.region;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public void setClueId(String p1)
    {
        this.clueId = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setRegion(String p1)
    {
        this.region = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }
}
