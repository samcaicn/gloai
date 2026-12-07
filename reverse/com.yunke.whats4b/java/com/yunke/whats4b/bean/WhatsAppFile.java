package com.yunke.whats4b.bean;
public class WhatsAppFile {
    String fileName;
    String friendUid;
    String keyId;
    String key_from_me;
    long length;
    String path;
    String status;
    String timestamp;
    String uid;

    public WhatsAppFile()
    {
        return;
    }

    public WhatsAppFile(String p1, String p2, String p3, String p4, String p5, String p6, String p7, long p8, String p10)
    {
        this.uid = p1;
        this.fileName = p2;
        this.keyId = p3;
        this.friendUid = p4;
        this.key_from_me = p5;
        this.timestamp = p6;
        this.path = p7;
        this.length = p8;
        this.status = p10;
        return;
    }

    public String getFileName()
    {
        return this.fileName;
    }

    public String getFriendUid()
    {
        return this.friendUid;
    }

    public String getKeyId()
    {
        return this.keyId;
    }

    public String getKey_from_me()
    {
        return this.key_from_me;
    }

    public long getLength()
    {
        return this.length;
    }

    public String getPath()
    {
        return this.path;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getTimestamp()
    {
        return this.timestamp;
    }

    public String getUid()
    {
        return this.uid;
    }

    public void setFileName(String p1)
    {
        this.fileName = p1;
        return;
    }

    public void setFriendUid(String p1)
    {
        this.friendUid = p1;
        return;
    }

    public void setKeyId(String p1)
    {
        this.keyId = p1;
        return;
    }

    public void setKey_from_me(String p1)
    {
        this.key_from_me = p1;
        return;
    }

    public void setLength(long p1)
    {
        this.length = p1;
        return;
    }

    public void setPath(String p1)
    {
        this.path = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setTimestamp(String p1)
    {
        this.timestamp = p1;
        return;
    }

    public void setUid(String p1)
    {
        this.uid = p1;
        return;
    }
}
