package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class UserCommissionLevelBean {
    private int maxOneLevel;
    private int maxTwoLevel;
    private int oneLevel;
    private int status;
    private int twoLevel;

    public int getMaxOneLevel() {
        return this.maxOneLevel;
    }

    public int getMaxTwoLevel() {
        return this.maxTwoLevel;
    }

    public int getOneLevel() {
        return this.oneLevel;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTwoLevel() {
        return this.twoLevel;
    }

    public void setMaxOneLevel(int i) {
        this.maxOneLevel = i;
    }

    public void setMaxTwoLevel(int i) {
        this.maxTwoLevel = i;
    }

    public void setOneLevel(int i) {
        this.oneLevel = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setTwoLevel(int i) {
        this.twoLevel = i;
    }

    public String toString() {
        return "UserCommissionLevelBean{status=" + this.status + ", oneLevel=" + this.oneLevel + ", twoLevel=" + this.twoLevel + ", maxOneLevel=" + this.maxOneLevel + ", maxTwoLevel=" + this.maxTwoLevel + '}';
    }
}
