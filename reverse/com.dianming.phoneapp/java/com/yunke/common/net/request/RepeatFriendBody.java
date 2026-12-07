package com.yunke.common.net.request;
public class RepeatFriendBody implements com.yunke.common.net.request.Body {
    private String companyCode;
    private String friendNickname;
    private String gender;
    private String region;

    public RepeatFriendBody()
    {
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getFriendNickname()
    {
        return this.friendNickname;
    }

    public String getGender()
    {
        return this.gender;
    }

    public String getRegion()
    {
        return this.region;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setFriendNickname(String p1)
    {
        this.friendNickname = p1;
        return;
    }

    public void setGender(String p1)
    {
        this.gender = p1;
        return;
    }

    public void setRegion(String p1)
    {
        this.region = p1;
        return;
    }
}
