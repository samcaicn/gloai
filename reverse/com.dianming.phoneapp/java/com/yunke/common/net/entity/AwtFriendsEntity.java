package com.yunke.common.net.entity;
public class AwtFriendsEntity implements x2.b {
    private String clueDetailUrl;
    private int clueStatus;
    private boolean existClue;
    private String lastTouchRemark;
    private String nickName;
    private String phone;
    private String showClueTxt;

    public AwtFriendsEntity()
    {
        return;
    }

    public String getClueDetailUrl()
    {
        return this.clueDetailUrl;
    }

    public int getClueStatus()
    {
        return this.clueStatus;
    }

    public String getLastTouchRemark()
    {
        return this.lastTouchRemark;
    }

    public String getNickName()
    {
        return this.nickName;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getShowClueTxt()
    {
        return this.showClueTxt;
    }

    public boolean isExistClue()
    {
        return this.existClue;
    }

    public void setClueDetailUrl(String p1)
    {
        this.clueDetailUrl = p1;
        return;
    }

    public void setClueStatus(int p1)
    {
        this.clueStatus = p1;
        return;
    }

    public void setExistClue(boolean p1)
    {
        this.existClue = p1;
        return;
    }

    public void setLastTouchRemark(String p1)
    {
        this.lastTouchRemark = p1;
        return;
    }

    public void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setShowClueTxt(String p1)
    {
        this.showClueTxt = p1;
        return;
    }
}
