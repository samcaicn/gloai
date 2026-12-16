package com.luxin.yichuang.bean;

import android.text.TextUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class XnZbInfoBean {
    private String img;
    private int infoType;
    private boolean isMe;
    private boolean isStopLoopDanMu;
    private int maxBuyNum;
    private int minBuyNum;
    private String msgInfo;
    private String piPeiName;
    private String text;
    private String userName;
    private String video;
    private String vipInfo;
    private String zjReply;

    public String getImg() {
        return this.img;
    }

    public int getInfoType() {
        return this.infoType;
    }

    public int getMaxBuyNum() {
        return this.maxBuyNum;
    }

    public int getMinBuyNum() {
        return this.minBuyNum;
    }

    public String getMsgInfo() {
        return this.msgInfo;
    }

    public String getPiPeiName() {
        return this.piPeiName;
    }

    public String getText() {
        return this.text;
    }

    public String getUserName() {
        return this.userName + "：";
    }

    public String getUserName2() {
        return this.userName;
    }

    public String getVideo() {
        return TextUtils.isEmpty(this.video) ? this.img : this.video;
    }

    public String getVipInfo() {
        return this.vipInfo;
    }

    public String getZjReply() {
        return this.zjReply;
    }

    public boolean isMe() {
        return this.isMe;
    }

    public boolean isStopLoopDanMu() {
        return this.isStopLoopDanMu;
    }

    public void setImg(String str) {
        this.img = str;
    }

    public void setInfoType(int i) {
        this.infoType = i;
    }

    public void setMaxBuyNum(int i) {
        this.maxBuyNum = i;
    }

    public void setMe(boolean z) {
        this.isMe = z;
    }

    public void setMinBuyNum(int i) {
        this.minBuyNum = i;
    }

    public void setMsgInfo(String str) {
        this.msgInfo = str;
    }

    public void setPiPeiName(String str) {
        this.piPeiName = str;
    }

    public void setStopLoopDanMu(boolean z) {
        this.isStopLoopDanMu = z;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public void setVideo(String str) {
        this.video = str;
    }

    public void setVipInfo(String str) {
        this.vipInfo = str;
    }

    public void setZjReply(String str) {
        this.zjReply = str;
    }

    public String toString() {
        return "XnZbInfoBean{infoType=" + this.infoType + ", userName='" + this.userName + "', msgInfo='" + this.msgInfo + "', vipInfo='" + this.vipInfo + "', isMe=" + this.isMe + ", minBuyNum=" + this.minBuyNum + ", maxBuyNum=" + this.maxBuyNum + '}';
    }
}
