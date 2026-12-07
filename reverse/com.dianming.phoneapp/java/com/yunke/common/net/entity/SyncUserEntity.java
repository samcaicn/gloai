package com.yunke.common.net.entity;
public class SyncUserEntity implements x2.b {
    public String companyCode;
    private String imei;
    private String phone;
    private String token;
    private String userId;
    private String userName;

    public SyncUserEntity()
    {
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getImei()
    {
        return this.imei;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public String getToken()
    {
        return this.token;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getUserName()
    {
        return this.userName;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setImei(String p1)
    {
        this.imei = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setToken(String p1)
    {
        this.token = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setUserName(String p1)
    {
        this.userName = p1;
        return;
    }
}
