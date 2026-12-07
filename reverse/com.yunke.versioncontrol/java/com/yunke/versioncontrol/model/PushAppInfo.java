package com.yunke.versioncontrol.model;
public class PushAppInfo {
    private String downloadUrl;
    private String packageName;
    private long versionCode;
    private String versionName;

    public PushAppInfo()
    {
        return;
    }

    public PushAppInfo(String p1, long p2, String p4, String p5)
    {
        this.packageName = p1;
        this.versionCode = p2;
        this.versionName = p4;
        this.downloadUrl = p5;
        return;
    }

    public String getDownloadUrl()
    {
        return this.downloadUrl;
    }

    public String getPackageName()
    {
        return this.packageName;
    }

    public long getVersionCode()
    {
        return this.versionCode;
    }

    public String getVersionName()
    {
        return this.versionName;
    }

    public void setDownloadUrl(String p1)
    {
        this.downloadUrl = p1;
        return;
    }

    public void setPackageName(String p1)
    {
        this.packageName = p1;
        return;
    }

    public void setVersionCode(long p1)
    {
        this.versionCode = p1;
        return;
    }

    public void setVersionName(String p1)
    {
        this.versionName = p1;
        return;
    }
}
