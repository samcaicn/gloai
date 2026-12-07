package com.yunke.whats4b.bean;
public class WeixinStatus_V1 {
    public String companyCode;
    public String device;
    public String imei;
    public String logTime;
    public String logType;
    public String userId;
    public String wxId;

    public WeixinStatus_V1()
    {
        return;
    }

    public WeixinStatus_V1(String p1, String p2, String p3, String p4, String p5, String p6, String p7)
    {
        this.wxId = p1;
        this.logType = p2;
        this.companyCode = p3;
        this.userId = p4;
        this.imei = p5;
        this.device = p6;
        this.logTime = p7;
        return;
    }

    public String getCompanyCode()
    {
        return this.companyCode;
    }

    public String getDevice()
    {
        return this.device;
    }

    public String getImei()
    {
        return this.imei;
    }

    public String getLogTime()
    {
        return this.logTime;
    }

    public String getLogType()
    {
        return this.logType;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public String getWxId()
    {
        return this.wxId;
    }

    public void setCompanyCode(String p1)
    {
        this.companyCode = p1;
        return;
    }

    public void setDevice(String p1)
    {
        this.device = p1;
        return;
    }

    public void setImei(String p1)
    {
        this.imei = p1;
        return;
    }

    public void setLogTime(String p1)
    {
        this.logTime = p1;
        return;
    }

    public void setLogType(String p1)
    {
        this.logType = p1;
        return;
    }

    public void setUserId(String p1)
    {
        this.userId = p1;
        return;
    }

    public void setWxId(String p1)
    {
        this.wxId = p1;
        return;
    }
}
