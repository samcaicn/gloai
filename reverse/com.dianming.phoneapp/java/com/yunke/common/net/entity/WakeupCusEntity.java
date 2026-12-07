package com.yunke.common.net.entity;
public class WakeupCusEntity implements x2.b {
    private boolean aiGenerated;
    private String aiReplyContent;
    private String cusWxAlias;
    private String cusWxId;
    private String cusWxNickName;
    private String cusWxRemark;
    private int id;
    private String userWxAlias;
    private String userWxId;
    private String userWxNickName;

    public WakeupCusEntity()
    {
        return;
    }

    public String getAiReplyContent()
    {
        return this.aiReplyContent;
    }

    public String getCusWxAlias()
    {
        return this.cusWxAlias;
    }

    public String getCusWxId()
    {
        return this.cusWxId;
    }

    public String getCusWxNickName()
    {
        return this.cusWxNickName;
    }

    public String getCusWxRemark()
    {
        return this.cusWxRemark;
    }

    public int getId()
    {
        return this.id;
    }

    public String getUserWxAlias()
    {
        return this.userWxAlias;
    }

    public String getUserWxId()
    {
        return this.userWxId;
    }

    public String getUserWxNickName()
    {
        return this.userWxNickName;
    }

    public boolean isAiGenerated()
    {
        return this.aiGenerated;
    }

    public void setCusWxAlias(String p1)
    {
        this.cusWxAlias = p1;
        return;
    }

    public void setCusWxId(String p1)
    {
        this.cusWxId = p1;
        return;
    }

    public void setCusWxNickName(String p1)
    {
        this.cusWxNickName = p1;
        return;
    }

    public void setCusWxRemark(String p1)
    {
        this.cusWxRemark = p1;
        return;
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setUserWxAlias(String p1)
    {
        this.userWxAlias = p1;
        return;
    }

    public void setUserWxId(String p1)
    {
        this.userWxId = p1;
        return;
    }
}
