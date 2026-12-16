package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class ClockEntity {
    private String clockName;
    private long createTime;
    private Long id;
    private int protoHeight;
    private int protoTextMarginLeft;
    private int protoTextMarginTop;
    private int protoWidth;
    private int px;
    private float scaleRet;
    private float translationX;
    private float translationY;

    public ClockEntity() {
        this.scaleRet = 1.0f;
    }

    public ClockEntity(Long l2, long j2, String str, float f2, float f3, float f4, int i2, int i3, int i4, int i5, int i6) {
        this.scaleRet = 1.0f;
        this.id = l2;
        this.createTime = j2;
        this.clockName = str;
        this.translationX = f2;
        this.translationY = f3;
        this.scaleRet = f4;
        this.protoWidth = i2;
        this.protoHeight = i3;
        this.protoTextMarginTop = i4;
        this.protoTextMarginLeft = i5;
        this.px = i6;
    }

    public String getClockName() {
        return this.clockName;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public int getProtoHeight() {
        return this.protoHeight;
    }

    public int getProtoTextMarginLeft() {
        return this.protoTextMarginLeft;
    }

    public int getProtoTextMarginTop() {
        return this.protoTextMarginTop;
    }

    public int getProtoWidth() {
        return this.protoWidth;
    }

    public int getPx() {
        return this.px;
    }

    public float getScaleRet() {
        return this.scaleRet;
    }

    public float getTranslationX() {
        return this.translationX;
    }

    public float getTranslationY() {
        return this.translationY;
    }

    public void setClockName(String str) {
        this.clockName = str;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setProtoHeight(int i2) {
        this.protoHeight = i2;
    }

    public void setProtoTextMarginLeft(int i2) {
        this.protoTextMarginLeft = i2;
    }

    public void setProtoTextMarginTop(int i2) {
        this.protoTextMarginTop = i2;
    }

    public void setProtoWidth(int i2) {
        this.protoWidth = i2;
    }

    public void setPx(int i2) {
        this.px = i2;
    }

    public void setScaleRet(float f2) {
        this.scaleRet = f2;
    }

    public void setTranslationX(float f2) {
        this.translationX = f2;
    }

    public void setTranslationY(float f2) {
        this.translationY = f2;
    }
}
