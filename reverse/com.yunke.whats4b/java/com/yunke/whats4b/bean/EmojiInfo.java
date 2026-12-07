package com.yunke.whats4b.bean;
public class EmojiInfo {
    String cdnUrl;
    String content;
    String externUrl;
    String groupId;
    String height;
    boolean isDuo;
    String md5;
    String name;
    String owner;
    String size;
    String status;
    String thumbUrl;
    String type;
    String url;
    String width;

    public EmojiInfo()
    {
        return;
    }

    public EmojiInfo(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, boolean p13, String p14, String p15)
    {
        this.owner = p1;
        this.md5 = p2;
        this.type = p3;
        this.size = p4;
        this.name = p5;
        this.content = p6;
        this.groupId = p7;
        this.thumbUrl = p8;
        this.cdnUrl = p9;
        this.width = p10;
        this.height = p11;
        this.externUrl = p12;
        this.isDuo = p13;
        this.url = p14;
        this.status = p15;
        return;
    }

    public String getCdnUrl()
    {
        return this.cdnUrl;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getExternUrl()
    {
        return this.externUrl;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getHeight()
    {
        return this.height;
    }

    public String getMd5()
    {
        return this.md5;
    }

    public String getName()
    {
        return this.name;
    }

    public String getOwner()
    {
        return this.owner;
    }

    public String getSize()
    {
        return this.size;
    }

    public String getStatus()
    {
        return this.status;
    }

    public String getThumbUrl()
    {
        return this.thumbUrl;
    }

    public String getType()
    {
        return this.type;
    }

    public String getUrl()
    {
        return this.url;
    }

    public String getWidth()
    {
        return this.width;
    }

    public boolean isDuo()
    {
        return this.isDuo;
    }

    public void setCdnUrl(String p1)
    {
        this.cdnUrl = p1;
        return;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setDuo(boolean p1)
    {
        this.isDuo = p1;
        return;
    }

    public void setExternUrl(String p1)
    {
        this.externUrl = p1;
        return;
    }

    public void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public void setHeight(String p1)
    {
        this.height = p1;
        return;
    }

    public void setMd5(String p1)
    {
        this.md5 = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setOwner(String p1)
    {
        this.owner = p1;
        return;
    }

    public void setSize(String p1)
    {
        this.size = p1;
        return;
    }

    public void setStatus(String p1)
    {
        this.status = p1;
        return;
    }

    public void setThumbUrl(String p1)
    {
        this.thumbUrl = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setWidth(String p1)
    {
        this.width = p1;
        return;
    }
}
