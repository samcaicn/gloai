package com.faceunity.fulivedemo.entity;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class MzTxBean {
    private String downUrl;
    private int iconId;
    private String licAss;
    private String name;
    private String resourcesAss;

    public MzTxBean() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.name, ((MzTxBean) obj).name);
    }

    public String getDownUrl() {
        return this.downUrl;
    }

    public int getIconId() {
        return this.iconId;
    }

    public String getLicAss() {
        return this.licAss;
    }

    public String getName() {
        return this.name;
    }

    public String getResourcesAss() {
        return this.resourcesAss;
    }

    public int hashCode() {
        String str = this.name;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public void setDownUrl(String str) {
        this.downUrl = str;
    }

    public void setResourcesAss(String str) {
        this.resourcesAss = str;
    }

    public MzTxBean(String str, int i) {
        this.name = str;
        this.iconId = i;
    }

    public MzTxBean(String str, int i, String str2) {
        this.name = str;
        this.iconId = i;
        this.licAss = str2;
    }

    public MzTxBean(String str, int i, String str2, String str3) {
        this.name = str;
        this.iconId = i;
        this.resourcesAss = str2;
        this.licAss = str3;
    }
}
