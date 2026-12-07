package com.yunke.versioncontrol.model;
public class RecommendData {
    public String appDownloadUrl;
    public String appName;
    public String appPackageName;
    public String appVersion;
    public String briefIntroduction;
    public int permission;
    public int status;
    public String webAppIcon;

    public RecommendData()
    {
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder("RecommendData{appName=\'");
        v0_1.append(this.appName);
        v0_1.append("\', appPackageName=\'");
        v0_1.append(this.appPackageName);
        v0_1.append("\', appVersion=\'");
        v0_1.append(this.appVersion);
        v0_1.append("\', permission=");
        v0_1.append(this.permission);
        v0_1.append(", appDownloadUrl=\'");
        v0_1.append(this.appDownloadUrl);
        v0_1.append("\', webAppIcon=\'");
        v0_1.append(this.webAppIcon);
        v0_1.append("\', briefIntroduction=\'");
        v0_1.append(this.briefIntroduction);
        v0_1.append("\', status=");
        v0_1.append(this.status);
        v0_1.append(125);
        return v0_1.toString();
    }
}
