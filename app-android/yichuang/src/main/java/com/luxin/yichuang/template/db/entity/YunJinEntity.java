package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class YunJinEntity {
    private long createTime;
    private Long id;
    private boolean isOpenLoop;
    private int jsonType;
    private int px;
    private String yunJinListJson;
    private String yunJinName;
    private String yunJinSelListJson;

    public YunJinEntity() {
    }

    public YunJinEntity(Long l2, long j2, String str, String str2, boolean z, String str3, int i2) {
        this.id = l2;
        this.createTime = j2;
        this.yunJinName = str;
        this.yunJinListJson = str2;
        this.isOpenLoop = z;
        this.yunJinSelListJson = str3;
        this.px = i2;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public boolean getIsOpenLoop() {
        return this.isOpenLoop;
    }

    public int getJsonType() {
        return this.jsonType;
    }

    public int getPx() {
        return this.px;
    }

    public String getYunJinListJson() {
        return this.yunJinListJson;
    }

    public String getYunJinName() {
        return this.yunJinName;
    }

    public String getYunJinSelListJson() {
        return this.yunJinSelListJson;
    }

    public void setCreateTime(long j2) {
        this.createTime = j2;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIsOpenLoop(boolean z) {
        this.isOpenLoop = z;
    }

    public void setJsonType(int i2) {
        this.jsonType = i2;
    }

    public void setPx(int i2) {
        this.px = i2;
    }

    public void setYunJinListJson(String str) {
        this.yunJinListJson = str;
    }

    public void setYunJinName(String str) {
        this.yunJinName = str;
    }

    public void setYunJinSelListJson(String str) {
        this.yunJinSelListJson = str;
    }
}
