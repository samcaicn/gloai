package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class PushConfigBean2 {
    public String pushUrl = "";
    public String keyUrl = "";
    public int dpi = 720;
    public int fps = 15;
    public int micVolume = 100;
    public boolean isDenoise = true;
    public int pt_type = 0;
    public String tlSelZbPlatform = "";

    public int getDpi() {
        return this.dpi;
    }

    public int getFps() {
        return this.fps;
    }

    public String getKeyUrl() {
        return this.keyUrl;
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

    public boolean isDenoise() {
        return this.isDenoise;
    }

    public void setDenoise(boolean z) {
        this.isDenoise = z;
    }

    public void setDpi(int i2) {
        this.dpi = i2;
    }

    public void setFps(int i2) {
        this.fps = i2;
    }

    public void setKeyUrl(String str) {
        this.keyUrl = str;
    }

    public void setMicVolume(int i2) {
        this.micVolume = i2;
    }

    public void setPt_type(int i2) {
        this.pt_type = i2;
    }

    public void setPushUrl(String str) {
        this.pushUrl = str;
    }
}
