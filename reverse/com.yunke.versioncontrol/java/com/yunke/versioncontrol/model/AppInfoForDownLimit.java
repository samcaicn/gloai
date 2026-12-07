package com.yunke.versioncontrol.model;
public class AppInfoForDownLimit {
    public int apkType;
    public String downUrl;
    public int failDownCount;
    public String pkg;
    public long versionCode;

    public AppInfoForDownLimit()
    {
        return;
    }

    public String getPkg()
    {
        return this.pkg;
    }

    public void setPkg(String p1)
    {
        this.pkg = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("AppInfoForDownLimit{pkg=\'");
        v0_1.append(this.pkg);
        v0_1.append("\', versionCode=");
        v0_1.append(this.versionCode);
        v0_1.append(", downUrl=\'");
        v0_1.append(this.downUrl);
        v0_1.append("\', failDownCount=");
        v0_1.append(this.failDownCount);
        v0_1.append(", apkType=");
        v0_1.append(this.apkType);
        v0_1.append(125);
        return v0_1.toString();
    }
}
