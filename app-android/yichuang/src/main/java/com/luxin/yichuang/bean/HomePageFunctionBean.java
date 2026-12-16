package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class HomePageFunctionBean {
    private String functionName;
    private int imgId;

    public HomePageFunctionBean(int i, String str) {
        this.imgId = i;
        this.functionName = str;
    }

    public String getFunctionName() {
        return this.functionName;
    }

    public int getImgId() {
        return this.imgId;
    }

    public void setFunctionName(String str) {
        this.functionName = str;
    }

    public void setImgId(int i) {
        this.imgId = i;
    }
}
