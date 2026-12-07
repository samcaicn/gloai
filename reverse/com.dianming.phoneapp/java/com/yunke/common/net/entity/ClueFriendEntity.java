package com.yunke.common.net.entity;
public class ClueFriendEntity implements x2.b {
    private String clueId;
    private String mainIndustry;
    private String phone;
    private String region;
    private boolean selected;
    private String userName;

    public ClueFriendEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.ClueFriendEntity clueId(String p1)
    {
        this.clueId = p1;
        return this;
    }

    public String getClueId()
    {
        return this.clueId;
    }

    public String getMainIndustry()
    {
        return this.mainIndustry;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getRegion()
    {
        return this.region;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public boolean isSelected()
    {
        return this.selected;
    }

    public com.yunke.common.net.entity.ClueFriendEntity mainIndustry(String p1)
    {
        this.mainIndustry = p1;
        return this;
    }

    public com.yunke.common.net.entity.ClueFriendEntity phone(String p1)
    {
        this.phone = p1;
        return this;
    }

    public com.yunke.common.net.entity.ClueFriendEntity region(String p1)
    {
        this.region = p1;
        return this;
    }

    public com.yunke.common.net.entity.ClueFriendEntity selected(boolean p1)
    {
        this.selected = p1;
        return this;
    }

    public void setClueId(String p1)
    {
        this.clueId = p1;
        return;
    }

    public void setMainIndustry(String p1)
    {
        this.mainIndustry = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setRegion(String p1)
    {
        this.region = p1;
        return;
    }

    public void setSelected(boolean p1)
    {
        this.selected = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }

    public com.yunke.common.net.entity.ClueFriendEntity userName(String p1)
    {
        this.userName = p1;
        return this;
    }
}
