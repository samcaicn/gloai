package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DouyinAccountBean {
    private String avatar;
    private String nickname;
    private String openid;
    private String uid;
    private String uniqueId;
    private int userId;

    public String getAvatar() {
        return this.avatar;
    }

    public String getNickname() {
        return this.nickname;
    }

    public String getOpenid() {
        return this.openid;
    }

    public String getUid() {
        return this.uid;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public void setOpenid(String str) {
        this.openid = str;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String toString() {
        return "DouyinAccountBean{userId=" + this.userId + ", openid='" + this.openid + "', nickname='" + this.nickname + "', avatar='" + this.avatar + "', uid='" + this.uid + "', uniqueId='" + this.uniqueId + "'}";
    }
}
