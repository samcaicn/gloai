package com.yunke.whats4b.bean;
public class PictureSql {
    private String bigImgPath;
    private String createTime;
    private String msgSvrId;
    private String owner;
    private String thumbImgPath;
    private String totalLen;
    private String url;

    public PictureSql()
    {
        return;
    }

    public PictureSql(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.owner = p1;
        this.msgSvrId = p2;
        this.totalLen = p3;
        this.bigImgPath = p4;
        this.thumbImgPath = p5;
        this.createTime = p6;
        this.url = p7;
        return;
    }

    public String getBigImgPath()
    {
        return this.bigImgPath;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getThumbImgPath()
    {
        return this.thumbImgPath;
    }

    public String getTotalLen()
    {
        return this.totalLen;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setBigImgPath(String p1)
    {
        this.bigImgPath = p1;
        return;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setMsgSvrId(String p1)
    {
        this.msgSvrId = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setThumbImgPath(String p1)
    {
        this.thumbImgPath = p1;
        return;
    }

    public void setTotalLen(String p1)
    {
        this.totalLen = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
