package com.yunke.whats4b.bean;
public class VerifyInfo {
    private String filename;
    private String md5;
    private String msgSvrId;
    private int type;
    private String wechatId;

    public VerifyInfo()
    {
        return;
    }

    public VerifyInfo(String p1, String p2, String p3, String p4, int p5)
    {
        this.wechatId = p1;
        this.msgSvrId = p2;
        this.md5 = p3;
        this.filename = p4;
        this.type = p5;
        return;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getMd5()
    {
        return this.md5;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public int getType()
    {
        return this.type;
    }

    public String getWechatId()
    {
        return this.wechatId;
    }

    public void setFilename(String p1)
    {
        this.filename = p1;
        return;
    }

    public void setMd5(String p1)
    {
        this.md5 = p1;
        return;
    }

    public void setMsgSvrId(String p1)
    {
        this.msgSvrId = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setWechatId(String p1)
    {
        this.wechatId = p1;
        return;
    }
}
