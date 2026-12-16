package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class RxTsEntity {
    private long createTime;
    private Long id;
    private boolean isUserAdd;
    private int px;
    private String rxTsName;
    private String rxTsPath;
    private String rxTsUrl;

    public RxTsEntity() {
    }

    public RxTsEntity(Long l2, long j2, String str, String str2, String str3, boolean z, int i2) {
        this.id = l2;
        this.createTime = j2;
        this.rxTsName = str;
        this.rxTsPath = str2;
        this.rxTsUrl = str3;
        this.isUserAdd = z;
        this.px = i2;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public boolean getIsUserAdd() {
        return this.isUserAdd;
    }

    public int getPx() {
        return this.px;
    }

    public String getRxTsName() {
        return this.rxTsName;
    }

    public String getRxTsPath() {
        return this.rxTsPath;
    }

    public String getRxTsUrl() {
        return this.rxTsUrl;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIsUserAdd(boolean z) {
        this.isUserAdd = z;
    }

    public void setPx(int i2) {
        this.px = i2;
    }

    public void setRxTsName(String str) {
        this.rxTsName = str;
    }

    public void setRxTsPath(String str) {
        this.rxTsPath = str;
    }

    public void setRxTsUrl(String str) {
        this.rxTsUrl = str;
    }
}
