package com.luxin.yichuang.net.requestBean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class MaterialSearchRequest implements Serializable {
    private int liveType;
    private String name;

    public int getLiveType() {
        return this.liveType;
    }

    public String getName() {
        return this.name;
    }

    public void setLiveType(int i2) {
        this.liveType = i2;
    }

    public void setName(String str) {
        this.name = str;
    }
}
