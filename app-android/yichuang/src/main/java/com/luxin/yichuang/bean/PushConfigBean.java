package com.luxin.yichuang.bean;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PushConfigBean implements Serializable {
    public String pushUrl = "";
    public String hostUrl = "";
    public String keyUrl = "";
    public int resolution = 720;
    public int fps = 15;
    public int micVolume = 50;
    public boolean isDenoise = true;
    public int pt_type = 0;
    public String titleImgPath = "";
    public String ksTitle = "";
    public boolean isKsTakeGoodsMode = false;
    public String ksLiveStreamName = "";
    public String ksToken = "";

    public int getFps() {
        return this.fps;
    }

    public String getHostUrl() {
        return this.hostUrl;
    }

    public String getKeyUrl() {
        return this.keyUrl;
    }

    public String getKsLiveStreamName() {
        return this.ksLiveStreamName;
    }

    public String getKsTitle() {
        return this.ksTitle;
    }

    public String getKsToken() {
        return this.ksToken;
    }

    public int getMicVolume() {
        return this.micVolume;
    }

    public int getPt_type() {
        return this.pt_type;
    }

    public String getPushUrl() {
        return this.pushUrl;
    }

    public int getResolution() {
        return this.resolution;
    }

    public String getTitleImgPath() {
        return this.titleImgPath;
    }

    public boolean isDenoise() {
        return this.isDenoise;
    }

    public boolean isKsTakeGoodsMode() {
        return this.isKsTakeGoodsMode;
    }

    public void setDenoise(boolean z) {
        this.isDenoise = z;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHostUrl(String str) {
        this.hostUrl = str;
    }

    public void setKeyUrl(String str) {
        this.keyUrl = str;
    }

    public void setKsLiveStreamName(String str) {
        this.ksLiveStreamName = str;
    }

    public void setKsTakeGoodsMode(boolean z) {
        this.isKsTakeGoodsMode = z;
    }

    public void setKsTitle(String str) {
        this.ksTitle = str;
    }

    public void setKsToken(String str) {
        this.ksToken = str;
    }

    public void setMicVolume(int i) {
        this.micVolume = i;
    }

    public void setPt_type(int i) {
        this.pt_type = i;
    }

    public void setPushUrl(String str) {
        this.pushUrl = str;
    }

    public void setResolution(int i) {
        this.resolution = i;
    }

    public void setTitleImgPath(String str) {
        this.titleImgPath = str;
    }
}
