package com.luxin.yichuang.bean;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgHomeBean {
    private List<TgScMainBean> tgScMainBeanList;
    private int tgType;
    private String tgTypeName;

    public TgHomeBean(String str, int i2) {
        this.tgTypeName = str;
        this.tgType = i2;
    }

    public List<TgScMainBean> getTgScMainBeanList() {
        return this.tgScMainBeanList;
    }

    public int getTgType() {
        return this.tgType;
    }

    public String getTgTypeName() {
        return this.tgTypeName;
    }

    public void setTgScMainBeanList(List<TgScMainBean> list) {
        this.tgScMainBeanList = list;
    }

    public void setTgType(int i2) {
        this.tgType = i2;
    }

    public void setTgTypeName(String str) {
        this.tgTypeName = str;
    }
}
