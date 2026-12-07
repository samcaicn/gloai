package com.yunke.common.net.entity;
public class PosterInfoDataEntity implements x2.b {
    private com.yunke.common.net.entity.PosterEntity poster;
    private String userCompanyName;
    private String userHeadImg;
    private String userMajor;
    private String userName;
    private String userPhone;

    public PosterInfoDataEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.PosterEntity getPoster()
    {
        return this.poster;
    }

    public String getUserCompanyName()
    {
        return this.userCompanyName;
    }

    public String getUserHeadImg()
    {
        return this.userHeadImg;
    }

    public String getUserMajor()
    {
        return this.userMajor;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public String getUserPhone()
    {
        return this.userPhone;
    }

    public void setPoster(com.yunke.common.net.entity.PosterEntity p1)
    {
        this.poster = p1;
        return;
    }

    public void setUserCompanyName(String p1)
    {
        this.userCompanyName = p1;
        return;
    }

    public void setUserHeadImg(String p1)
    {
        this.userHeadImg = p1;
        return;
    }

    public void setUserMajor(String p1)
    {
        this.userMajor = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }

    public void setUserPhone(String p1)
    {
        this.userPhone = p1;
        return;
    }
}
