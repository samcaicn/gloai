package com.yunke.whats4b.bean;
public class Friend {
    String nickname;
    String username;
    String wx_no;

    public Friend(String p1, String p2, String p3)
    {
        this.username = p1;
        this.wx_no = p2;
        this.nickname = p3;
        return;
    }

    public String getNickname()
    {
        return this.nickname;
    }

    public String getUsername()
    {
        return this.username;
    }

    public String getWx_no()
    {
        return this.wx_no;
    }

    public void setNickname(String p1)
    {
        this.nickname = p1;
        return;
    }

    public void setUsername(String p1)
    {
        this.username = p1;
        return;
    }

    public void setWx_no(String p1)
    {
        this.wx_no = p1;
        return;
    }
}
