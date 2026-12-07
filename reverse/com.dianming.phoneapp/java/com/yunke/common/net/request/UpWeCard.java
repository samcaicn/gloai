package com.yunke.common.net.request;
public class UpWeCard implements com.yunke.common.net.request.Body {
    private String headurl;
    private String industry;
    private String introduce;
    private String location;
    private String nickname;
    private String phone;
    private String qrcode;
    private String tag;
    private String userId;
    private String wxcode;

    public UpWeCard(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10)
    {
        this.nickname = p1;
        this.wxcode = p2;
        this.phone = p3;
        this.location = p4;
        this.industry = p5;
        this.introduce = p6;
        this.headurl = p7;
        this.qrcode = p8;
        this.userId = p9;
        this.tag = p10;
        return;
    }

    public String getHeadurl()
    {
        return this.headurl;
    }

    public String getIndustry()
    {
        return this.industry;
    }

    public String getIntroduce()
    {
        return this.introduce;
    }

    public String getLocation()
    {
        return this.location;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getQrcode()
    {
        return this.qrcode;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getWxcode()
    {
        return this.wxcode;
    }

    public void setHeadurl(String p1)
    {
        this.headurl = p1;
        return;
    }

    public void setIndustry(String p1)
    {
        this.industry = p1;
        return;
    }

    public void setIntroduce(String p1)
    {
        this.introduce = p1;
        return;
    }

    public void setLocation(String p1)
    {
        this.location = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setQrcode(String p1)
    {
        this.qrcode = p1;
        return;
    }

    public void setTag(String p1)
    {
        this.tag = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setWxcode(String p1)
    {
        this.wxcode = p1;
        return;
    }
}
