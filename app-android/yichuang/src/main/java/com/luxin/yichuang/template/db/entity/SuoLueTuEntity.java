package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SuoLueTuEntity {
    private long createTime;
    private Long id;
    private String sltName;
    private String sltPath;
    private String sltUrl;

    public SuoLueTuEntity(Long l, long j, String str, String str2, String str3) {
        this.id = l;
        this.createTime = j;
        this.sltUrl = str;
        this.sltName = str2;
        this.sltPath = str3;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Long getId() {
        return this.id;
    }

    public String getSltName() {
        return this.sltName;
    }

    public String getSltPath() {
        return this.sltPath;
    }

    public String getSltUrl() {
        return this.sltUrl;
    }

    public void setCreateTime(long j) {
        this.createTime = j;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setSltName(String str) {
        this.sltName = str;
    }

    public void setSltPath(String str) {
        this.sltPath = str;
    }

    public void setSltUrl(String str) {
        this.sltUrl = str;
    }

    public SuoLueTuEntity() {
    }
}
