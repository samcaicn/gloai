package com.yunke.whats4b.bean;
public class FileSql {
    private String msgSvrId;
    private String owner;

    public FileSql()
    {
        return;
    }

    public FileSql(String p1, String p2)
    {
        this.owner = p1;
        this.msgSvrId = p2;
        return;
    }

    public String getMsgSvrId()
    {
        return this.msgSvrId;
    }

    public String getOwner()
    {
        return this.owner;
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
