package com.yunke.common.event;
public class DowloadMaterialResourceEvent implements s2.a {
    private int code;
    private String downloadTaskId;
    private String message;
    private java.util.HashMap urlPathPair;

    public DowloadMaterialResourceEvent(int p1, String p2, String p3, java.util.HashMap p4)
    {
        this.code = p1;
        this.message = p2;
        this.downloadTaskId = p3;
        this.urlPathPair = p4;
        return;
    }

    public int getCode()
    {
        return this.code;
    }

    public String getDownloadTaskId()
    {
        return this.downloadTaskId;
    }

    public String getMessage()
    {
        return this.message;
    }

    public java.util.HashMap getUrlPathPair()
    {
        return this.urlPathPair;
    }

    public void setCode(int p1)
    {
        this.code = p1;
        return;
    }

    public void setDownloadTaskId(String p1)
    {
        this.downloadTaskId = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }

    public void setUrlPathPair(java.util.HashMap p1)
    {
        this.urlPathPair = p1;
        return;
    }
}
