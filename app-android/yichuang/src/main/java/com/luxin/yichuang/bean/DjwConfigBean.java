package com.luxin.yichuang.bean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class DjwConfigBean {
    private int encoderHeight;
    private int encoderWidth;
    private boolean isLandscapeRecorded;
    private boolean isScreenRecord;
    private int mirror;
    private int rotation;
    private int showHeight;
    private int showWidth;

    public int getEncoderHeight() {
        return this.encoderHeight;
    }

    public int getEncoderWidth() {
        return this.encoderWidth;
    }

    public int getMirror() {
        return this.mirror;
    }

    public int getRotation() {
        return this.rotation;
    }

    public int getShowHeight() {
        return this.showHeight;
    }

    public int getShowWidth() {
        return this.showWidth;
    }

    public boolean isLandscapeRecorded() {
        return this.isLandscapeRecorded;
    }

    public boolean isScreenRecord() {
        return this.isScreenRecord;
    }

    public void setEncoderHeight(int i2) {
        this.encoderHeight = i2;
    }

    public void setEncoderWidth(int i2) {
        this.encoderWidth = i2;
    }

    public void setLandscapeRecorded(boolean z) {
        this.isLandscapeRecorded = z;
    }

    public void setMirror(int i2) {
        this.mirror = i2;
    }

    public void setRotation(int i2) {
        this.rotation = i2;
    }

    public void setScreenRecord(boolean z) {
        this.isScreenRecord = z;
    }

    public void setShowHeight(int i2) {
        this.showHeight = i2;
    }

    public void setShowWidth(int i2) {
        this.showWidth = i2;
    }

    public String toString() {
        return "DjwConfigBean{encoderWidth=" + this.encoderWidth + ", encoderHeight=" + this.encoderHeight + ", rotation=" + this.rotation + ", showWidth=" + this.showWidth + ", showHeight=" + this.showHeight + ", mirror=" + this.mirror + ", isScreenRecord=" + this.isScreenRecord + ", isLandscapeRecorded=" + this.isLandscapeRecorded + '}';
    }
}
