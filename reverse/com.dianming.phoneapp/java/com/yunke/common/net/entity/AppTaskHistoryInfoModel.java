package com.yunke.common.net.entity;
public class AppTaskHistoryInfoModel {
    private java.util.List contents;
    private String device;
    private String platform;
    private int status;

    public AppTaskHistoryInfoModel()
    {
        return;
    }

    public static String getDeviceStr()
    {
        String v0_1 = new StringBuilder();
        v0_1.append(com.blankj.utilcode.util.d0.j());
        v0_1.append(com.blankj.utilcode.util.d0.k());
        return v0_1.toString();
    }

    public static String getDyPlatform()
    {
        return "tiktok";
    }

    public static String getWechatPlatform()
    {
        return "wechat";
    }

    public static String getWeworkPlatform()
    {
        return "qywechat";
    }

    public static String getXHSPlatform()
    {
        return "xhs";
    }

    public java.util.List getContents()
    {
        return this.contents;
    }

    public String getDevice()
    {
        return this.device;
    }

    public String getPlatform()
    {
        return this.platform;
    }

    public int getStatus()
    {
        return this.status;
    }

    public void setContents(java.util.List p1)
    {
        this.contents = p1;
        return;
    }

    public void setDevice(String p1)
    {
        this.device = p1;
        return;
    }

    public void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public void setStatus(int p1)
    {
        this.status = p1;
        return;
    }
}
