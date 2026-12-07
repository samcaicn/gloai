package com.yunke.whats4b.bean;
public class LoginUser {
    String city;
    String country;
    String description;
    String email;
    String nickname;
    String phoneNumber;
    String username;
    String weixinId;

    public LoginUser()
    {
        return;
    }

    public LoginUser(String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8)
    {
        this.username = p1;
        this.nickname = p2;
        this.weixinId = p3;
        this.email = p4;
        this.phoneNumber = p5;
        this.country = p6;
        this.city = p7;
        this.description = p8;
        return;
    }

    public String getCity()
    {
        return this.city;
    }

    public String getCountry()
    {
        return this.country;
    }

    public String getDescription()
    {
        return this.description;
    }

    public String getEmail()
    {
        return this.email;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public String getPhoneNumber()
    {
        return this.phoneNumber;
    }

    public String getUsername()
    {
        return this.username;
    }

    public String getWeixinId()
    {
        return this.weixinId;
    }

    public void setCity(String p1)
    {
        this.city = p1;
        return;
    }

    public void setCountry(String p1)
    {
        this.country = p1;
        return;
    }

    public void setDescription(String p1)
    {
        this.description = p1;
        return;
    }

    public void setEmail(String p1)
    {
        this.email = p1;
        return;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setPhoneNumber(String p1)
    {
        this.phoneNumber = p1;
        return;
    }

    public void setUsername(String p1)
    {
        this.username = p1;
        return;
    }

    public void setWeixinId(String p1)
    {
        this.weixinId = p1;
        return;
    }
}
