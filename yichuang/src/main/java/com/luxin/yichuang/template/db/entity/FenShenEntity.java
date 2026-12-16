package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class FenShenEntity {
    private int addFenShenType;
    private int copyRxAlpha;
    private float copyRxHeight;
    private float copyRxWidth;
    private float copyRxX;
    private float copyRxY;
    private long createTime;
    private String fenShenName;
    private int fenShenType;
    private int followRxType;
    private Long id;
    private int px;
    private int rxAlpha;
    private float rxHeight;
    private float rxWidth;
    private float rxX;
    private float rxY;

    public FenShenEntity() {
        this.rxAlpha = 0;
        this.copyRxAlpha = 0;
    }

    public FenShenEntity(Long l2, long j2, String str, float f2, float f3, float f4, float f5, int i2, float f6, float f7, float f8, float f9, int i3, int i4, int i5, int i6, int i7) {
        this.rxAlpha = 0;
        this.copyRxAlpha = 0;
        this.id = l2;
        this.createTime = j2;
        this.fenShenName = str;
        this.rxX = f2;
        this.rxY = f3;
        this.rxWidth = f4;
        this.rxHeight = f5;
        this.rxAlpha = i2;
        this.copyRxX = f6;
        this.copyRxY = f7;
        this.copyRxWidth = f8;
        this.copyRxHeight = f9;
        this.copyRxAlpha = i3;
        this.followRxType = i4;
        this.fenShenType = i5;
        this.px = i6;
        this.addFenShenType = i7;
    }

    public int getAddFenShenType() {
        return this.addFenShenType;
    }

    public int getCopyRxAlpha() {
        return this.copyRxAlpha;
    }

    public float getCopyRxHeight() {
        return this.copyRxHeight;
    }

    public float getCopyRxWidth() {
        return this.copyRxWidth;
    }

    public float getCopyRxX() {
        return this.copyRxX;
    }

    public float getCopyRxY() {
        return this.copyRxY;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public String getFenShenName() {
        return this.fenShenName;
    }

    public int getFenShenType() {
        return this.fenShenType;
    }

    public int getFollowRxType() {
        return this.followRxType;
    }

    public Long getId() {
        return this.id;
    }

    public int getPx() {
        return this.px;
    }

    public int getRxAlpha() {
        return this.rxAlpha;
    }

    public float getRxHeight() {
        return this.rxHeight;
    }

    public float getRxWidth() {
        return this.rxWidth;
    }

    public float getRxX() {
        return this.rxX;
    }

    public float getRxY() {
        return this.rxY;
    }

    public void setAddFenShenType(int i2) {
        this.addFenShenType = i2;
    }

    public void setCopyRxAlpha(int i2) {
        this.copyRxAlpha = i2;
    }

    public void setCopyRxHeight(float f2) {
        this.copyRxHeight = f2;
    }

    public void setCopyRxWidth(float f2) {
        this.copyRxWidth = f2;
    }

    public void setCopyRxX(float f2) {
        this.copyRxX = f2;
    }

    public void setCopyRxY(float f2) {
        this.copyRxY = f2;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setFenShenName(String str) {
        this.fenShenName = str;
    }

    public void setFenShenType(int i2) {
        this.fenShenType = i2;
    }

    public void setFollowRxType(int i2) {
        this.followRxType = i2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setPx(int i2) {
        this.px = i2;
    }

    public void setRxAlpha(int i2) {
        this.rxAlpha = i2;
    }

    public void setRxHeight(float f2) {
        this.rxHeight = f2;
    }

    public void setRxWidth(float f2) {
        this.rxWidth = f2;
    }

    public void setRxX(float f2) {
        this.rxX = f2;
    }

    public void setRxY(float f2) {
        this.rxY = f2;
    }
}
