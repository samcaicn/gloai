package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LocusEntity {
    private Long id;
    private boolean isCustom;
    private boolean isLoop;
    private long locusAnimCreateTime;
    private String locusAnimName;
    private String locusBeanListJson;
    private int px;

    public LocusEntity() {
    }

    public LocusEntity(Long l2, long j2, String str, boolean z, String str2, boolean z2, int i2) {
        this.id = l2;
        this.locusAnimCreateTime = j2;
        this.locusAnimName = str;
        this.isCustom = z;
        this.locusBeanListJson = str2;
        this.isLoop = z2;
        this.px = i2;
    }

    public Long getId() {
        return this.id;
    }

    public boolean getIsCustom() {
        return this.isCustom;
    }

    public boolean getIsLoop() {
        return this.isLoop;
    }

    public long getLocusAnimCreateTime() {
        return this.locusAnimCreateTime;
    }

    public String getLocusAnimName() {
        return this.locusAnimName;
    }

    public String getLocusBeanListJson() {
        return this.locusBeanListJson;
    }

    public int getPx() {
        return this.px;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIsCustom(boolean z) {
        this.isCustom = z;
    }

    public void setIsLoop(boolean z) {
        this.isLoop = z;
    }

    public void setLocusAnimCreateTime(long j2) {
        this.locusAnimCreateTime = j2;
    }

    public void setLocusAnimName(String str) {
        this.locusAnimName = str;
    }

    public void setLocusBeanListJson(String str) {
        this.locusBeanListJson = str;
    }

    public void setPx(int i2) {
        this.px = i2;
    }
}
