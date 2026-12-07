package com.yunke.versioncontrol.model;
public class InstalledApkInfo {
    public String appName;
    public android.graphics.drawable.Drawable icon;
    public String pkg;
    public String version;
    public long versionCode;

    public InstalledApkInfo()
    {
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("InstalledApkInfo{appName=\'");
        v0_1.append(this.appName);
        v0_1.append("\', version=\'");
        v0_1.append(this.version);
        v0_1.append("\', versionCode=");
        v0_1.append(this.versionCode);
        v0_1.append(", pkg=\'");
        v0_1.append(this.pkg);
        v0_1.append("\', icon=");
        v0_1.append(this.icon);
        v0_1.append(125);
        return v0_1.toString();
    }
}
