package com.yunke.whats4b.bean;
public class WhatsAppPicture {
    String fileName;
    String friendUid;
    int height;
    String keyId;
    String key_from_me;
    long length;
    String picturePath;
    String status;
    String timestamp;
    String uid;
    int width;

    public WhatsAppPicture()
    {
        return;
    }

    public WhatsAppPicture(String p1, String p2, String p3, String p4, String p5, String p6, String p7, int p8, int p9, long p10, String p12)
    {
        this.uid = p1;
        this.fileName = p2;
        this.keyId = p3;
        this.friendUid = p4;
        this.key_from_me = p5;
        this.timestamp = p6;
        this.picturePath = p7;
        this.width = p8;
        this.height = p9;
        this.length = p10;
        this.status = p12;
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

    public int getHeight()
    {
        return this.height;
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

    public String getPicturePath()
    {
        return this.picturePath;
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

    public int getWidth()
    {
        return this.width;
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

    public void setHeight(int p1)
    {
        this.height = p1;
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

    public void setPicturePath(String p1)
    {
        this.picturePath = p1;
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

    public void setWidth(int p1)
    {
        this.width = p1;
        return;
    }
}
