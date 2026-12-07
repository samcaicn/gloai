package com.yunke.versioncontrol.model;
public class DownloadInfo implements java.io.Serializable {
    public String accessbility;
    public int apkType;
    public long currentPostion;
    public int currentState;
    public String desc;
    public long downloadPosition;
    public int empower;
    public int force;
    public int grayscale;
    public long immediateTime;
    public int isDownloadContinue;
    public int isSlientSetup;
    public String md5;
    public String name;
    public String otherStart;
    public String path;
    public String pkg;
    public String pkgOld;
    public int platform;
    public String processedDesc;
    public float progress;
    public long size;
    public String speed;
    public String startupClass;
    public String title;
    public long totalSize;
    public int update;
    public String url;
    public String version;
    public long versionCode;
    public String webAppIcon;

    public DownloadInfo()
    {
        this.currentState = 0;
        return;
    }

    public void compareSyncData(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        if ((this.pkg.equals(p5.pkg)) && (this.url.equals(p5.url))) {
            long v2 = p5.versionCode;
            if (this.versionCode <= v2) {
                this.pkgOld = p5.pkgOld;
                this.url = p5.url;
                this.version = p5.version;
                this.versionCode = v2;
                this.title = p5.title;
                this.currentState = p5.currentState;
                this.size = p5.size;
                this.progress = p5.progress;
                this.path = p5.path;
                this.name = p5.name;
                this.currentPostion = p5.currentPostion;
                this.platform = p5.platform;
                this.isDownloadContinue = p5.isDownloadContinue;
                this.isSlientSetup = p5.isSlientSetup;
                this.md5 = p5.md5;
                this.totalSize = p5.totalSize;
                return;
            }
        }
        return;
    }

    public void compareSyncSilent(com.yunke.versioncontrol.model.DownloadInfo p5)
    {
        if ((this.pkg.equals(p5.pkg)) && ((this.url.equals(p5.url)) && (this.versionCode <= p5.versionCode))) {
            this.size = p5.size;
            this.progress = p5.progress;
            this.path = p5.path;
            this.name = p5.name;
            this.currentPostion = p5.currentPostion;
            this.isDownloadContinue = p5.isDownloadContinue;
            this.isSlientSetup = p5.isSlientSetup;
            this.md5 = p5.md5;
            this.totalSize = p5.totalSize;
            return;
        } else {
            return;
        }
    }

    public boolean equals(Object p3)
    {
        if ((p3) && (this.getClass() == p3.getClass())) {
            return java.util.Objects.equals(this.pkg, ((com.yunke.versioncontrol.model.DownloadInfo) p3).pkg);
        } else {
            return 0;
        }
    }

    public String getPkg()
    {
        return this.pkg;
    }

    public float getProgress()
    {
        float v0_0 = this.size;
        if (v0_0 != 0) {
            long v2_2 = this.downloadPosition;
            return (((float) (this.currentPostion + v2_2)) / ((float) (v2_2 + v0_0)));
        } else {
            return 0;
        }
    }

    public int hashCode()
    {
        return java.util.Objects.hashCode(this.pkg);
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("DownloadInfo{version=\'");
        v0_2.append(this.version);
        v0_2.append("\', versionCode=");
        v0_2.append(this.versionCode);
        v0_2.append(", url=\'");
        v0_2.append(this.url);
        v0_2.append("\', desc=\'");
        v0_2.append(this.desc);
        v0_2.append("\', update=");
        v0_2.append(this.update);
        v0_2.append(", force=");
        v0_2.append(this.force);
        v0_2.append(", empower=");
        v0_2.append(this.empower);
        v0_2.append(", title=\'");
        v0_2.append(this.title);
        v0_2.append("\', platform=");
        v0_2.append(this.platform);
        v0_2.append(", pkg=\'");
        v0_2.append(this.pkg);
        v0_2.append("\', pkgOld=\'");
        v0_2.append(this.pkgOld);
        v0_2.append("\', md5=\'");
        v0_2.append(this.md5);
        v0_2.append("\', startupClass=\'");
        v0_2.append(this.startupClass);
        v0_2.append("\', otherStart=\'");
        v0_2.append(this.otherStart);
        v0_2.append("\', accessbility=\'");
        v0_2.append(this.accessbility);
        v0_2.append("\', grayscale=");
        v0_2.append(this.grayscale);
        v0_2.append(", currentState=");
        v0_2.append(this.currentState);
        v0_2.append(", downloadPosition=");
        v0_2.append(this.downloadPosition);
        v0_2.append(", currentPostion=");
        v0_2.append(this.currentPostion);
        v0_2.append(", progress=");
        v0_2.append(this.progress);
        v0_2.append(", size=");
        v0_2.append(this.size);
        v0_2.append(", path=\'");
        v0_2.append(this.path);
        v0_2.append("\', name=\'");
        v0_2.append(this.name);
        v0_2.append("\', isDownloadContinue=");
        v0_2.append(this.isDownloadContinue);
        v0_2.append(", isSlientSetup=");
        v0_2.append(this.isSlientSetup);
        v0_2.append(", apkType=");
        v0_2.append(this.apkType);
        v0_2.append(", immediateTime=");
        v0_2.append(this.immediateTime);
        v0_2.append(", speed=\'");
        v0_2.append(this.speed);
        v0_2.append("\', webAppIcon=\'");
        v0_2.append(this.webAppIcon);
        v0_2.append("\', totalSize=");
        v0_2.append(this.totalSize);
        v0_2.append(", processedDesc=\'");
        return org.bouncycastle.asn1.cmc.a.e(this.processedDesc, "\'}", v0_2);
    }
}
