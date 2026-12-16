package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NoticeBraodcastBean {
    private String nickname;
    private int number;
    private String openid;
    private int userId;

    public String getNickname() {
        return this.nickname;
    }

    public int getNumber() {
        return this.number;
    }

    public String getOpenid() {
        return this.openid;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setNumber(int i) {
        this.number = i;
    }

    public void setOpenid(String str) {
        this.openid = str;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String toString() {
        return "DouyinAccountBean{userId=" + this.userId + ", openid='" + this.openid + "', nickname='" + this.nickname + "', number='" + this.number + "'}";
    }
}
