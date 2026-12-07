package com.yunke.whats4b.bean;
public class FileSql1 {
    private String filename;
    private String msgSvrId;
    private String owner;

    public FileSql1()
    {
        return;
    }

    public FileSql1(String p1, String p2, String p3)
    {
        this.owner = p1;
        this.filename = p2;
        this.msgSvrId = p3;
        return;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public void setFilename(String p1)
    {
        this.filename = p1;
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
}
