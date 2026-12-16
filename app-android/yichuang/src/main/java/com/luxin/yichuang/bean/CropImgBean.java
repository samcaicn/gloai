package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class CropImgBean {
    private String imgPath;
    private boolean isCrop;

    public CropImgBean(String str) {
        this.imgPath = str;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public boolean isCrop() {
        return this.isCrop;
    }

    public void setCrop(boolean z) {
        this.isCrop = z;
    }

    public void setImgPath(String str) {
        this.imgPath = str;
    }
}
