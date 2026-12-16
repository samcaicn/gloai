package com.luxin.yichuang.bean;

import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class VipQyBean {
    private String function;
    private int vipQyIcon;
    private String vipQyName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VipQyBean vipQyBean = (VipQyBean) obj;
        return this.vipQyIcon == vipQyBean.vipQyIcon && Objects.equals(this.vipQyName, vipQyBean.vipQyName);
    }

    public String getFunction() {
        return this.function;
    }

    public int getVipQyIcon() {
        return this.vipQyIcon;
    }

    public String getVipQyName() {
        return this.vipQyName;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.vipQyIcon), this.vipQyName);
    }

    public void setFunction(String str) {
        this.function = str;
    }

    public void setVipQyIcon(int i2) {
        this.vipQyIcon = i2;
    }

    public void setVipQyName(String str) {
        this.vipQyName = str;
    }
}
