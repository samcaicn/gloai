package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class BannerBean {
    private int time;
    private int to_type;
    private String to_where;
    private int type;
    private String url;

    public int getTime() {
        return this.time * 1000;
    }

    public int getTo_type() {
        return this.to_type;
    }

    public String getTo_where() {
        return this.to_where;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public void setTime(int i2) {
        this.time = i2;
    }

    public void setTo_type(int i2) {
        this.to_type = i2;
    }

    public void setTo_where(String str) {
        this.to_where = str;
    }

    public void setType(int i2) {
        this.type = i2;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
