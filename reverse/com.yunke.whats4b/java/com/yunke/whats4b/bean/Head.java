package com.yunke.whats4b.bean;
public class Head {
    String imgflag;
    String lastupdatetime;
    String reserved1;
    String reserved2;
    String reserved3;
    String reserved4;
    String username;

    public Head()
    {
        return;
    }

    public Head(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.username = p1;
        this.imgflag = p2;
        this.lastupdatetime = p3;
        this.reserved1 = p4;
        this.reserved2 = p5;
        this.reserved3 = p6;
        this.reserved4 = p7;
        return;
    }

    public String getImgflag()
    {
        return this.imgflag;
    }

    public String getLastupdatetime()
    {
        return this.lastupdatetime;
    }

    public String getReserved1()
    {
        return this.reserved1;
    }

    public String getReserved2()
    {
        return this.reserved2;
    }

    public String getReserved3()
    {
        return this.reserved3;
    }

    public String getReserved4()
    {
        return this.reserved4;
    }

    public String getUsername()
    {
        return this.username;
    }

    public void setImgflag(String p1)
    {
        this.imgflag = p1;
        return;
    }

    public void setLastupdatetime(String p1)
    {
        this.lastupdatetime = p1;
        return;
    }

    public void setReserved1(String p1)
    {
        this.reserved1 = p1;
        return;
    }

    public void setReserved2(String p1)
    {
        this.reserved2 = p1;
        return;
    }

    public void setReserved3(String p1)
    {
        this.reserved3 = p1;
        return;
    }

    public void setReserved4(String p1)
    {
        this.reserved4 = p1;
        return;
    }

    public void setUsername(String p1)
    {
        this.username = p1;
        return;
    }
}
