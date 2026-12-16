package com.luxin.yichuang.bean;

import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TgGjDetailsBean {
    private String cover;
    private long createDate;
    private String describe;
    private String fileSize;
    private String headImage;
    private long id;
    private int pay;
    private String pendantJson;
    private String pendantName;
    private double price;
    private long time;
    private String url;
    private String userId;
    private String userName;
    private String yulanVideo;

    public String getCover() {
        return this.cover;
    }

    public long getCreateDate() {
        return this.createDate;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getFileSize() {
        return this.fileSize;
    }

    public String getHeadImage() {
        return this.headImage;
    }

    public long getId() {
        return this.id;
    }

    public int getPay() {
        return this.pay;
    }

    public String getPendantJson() {
        return this.pendantJson;
    }

    public String getPendantName() {
        return this.pendantName;
    }

    public double getPrice() {
        return this.price;
    }

    public long getTime() {
        return this.time;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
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

    public void setCover(String str) {
        this.cover = str;
    }

    public void setCreateDate(long j) {
        this.createDate = j;
    }

    public void setDescribe(String str) {
        this.describe = str;
    }

    public void setFileSize(String str) {
        this.fileSize = str;
    }

    public void setHeadImage(String str) {
        this.headImage = str;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setPay(int i) {
        this.pay = i;
    }

    public void setPendantJson(String str) {
        this.pendantJson = str;
    }

    public void setPendantName(String str) {
        this.pendantName = str;
    }

    public void setPrice(double d) {
        this.price = d;
    }

    public void setTime(long j) {
        this.time = j;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setYulanVideo(String str) {
        this.yulanVideo = str;
    }
}
