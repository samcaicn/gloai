package com.luxin.yichuang.bean;

import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgCjGjMainDetailsBean {
    private String bgJson;
    private String cover;
    private String describe;
    private String name;
    private String pendantName;
    private String picUrl;
    private double price;
    private String reason;
    private String url;
    private String yulanVideo;

    public String getBgJson() {
        return this.bgJson;
    }

    public String getCover() {
        return this.cover;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getName() {
        return this.name;
    }

    public String getPendantName() {
        return this.pendantName;
    }

    public String getPicUrl() {
        return this.picUrl;
    }

    public double getPrice() {
        return this.price;
    }

    public String getReason() {
        return this.reason;
    }

    public String getUrl() {
        return this.url;
    }

    public String getYulanVideo() {
        return this.yulanVideo;
    }

    public boolean isSvga() {
        if (TextUtils.isEmpty(this.url)) {
            return false;
        }
        return this.url.toLowerCase().endsWith(".svga");
    }

    public void setBgJson(String str) {
        this.bgJson = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPendantName(String str) {
        this.pendantName = str;
    }

    public void setPicUrl(String str) {
        this.picUrl = str;
    }

    public void setPrice(double d) {
        this.price = d;
    }

    public void setReason(String str) {
        this.reason = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
    }
}
