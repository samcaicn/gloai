package com.yunke.common.net.entity;
public class TaskReadInfoEntity implements x2.b {
    private String browseTime;
    private String headImg;
    private String name;
    private String openId;
    private int readNum;
    private int readTime;

    public TaskReadInfoEntity()
    {
        return;
    }

    public String getBrowseTime()
    {
        return this.browseTime;
    }

    public String getHeadImg()
    {
        return this.headImg;
    }

    public String getName()
    {
        return this.name;
    }

    public String getOpenId()
    {
        return this.openId;
    }

    public int getReadNum()
    {
        return this.readNum;
    }

    public int getReadTime()
    {
        return this.readTime;
    }

    public void setBrowseTime(String p1)
    {
        this.browseTime = p1;
        return;
    }

    public void setHeadImg(String p1)
    {
        this.headImg = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setOpenId(String p1)
    {
        this.openId = p1;
        return;
    }

    public void setReadNum(int p1)
    {
        this.readNum = p1;
        return;
    }

    public void setReadTime(int p1)
    {
        this.readTime = p1;
        return;
    }
}
