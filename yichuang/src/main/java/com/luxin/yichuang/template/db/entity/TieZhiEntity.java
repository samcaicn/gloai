package com.luxin.yichuang.template.db.entity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class TieZhiEntity {
    private Long id;
    private boolean isOpenLoop;
    private int loopMode;
    private String pendantListJson;
    private int rxUpDown;

    public TieZhiEntity() {
    }

    public TieZhiEntity(Long l2, String str, boolean z, int i2, int i3) {
        this.id = l2;
        this.pendantListJson = str;
        this.isOpenLoop = z;
        this.loopMode = i2;
        this.rxUpDown = i3;
    }

    public Long getId() {
        return this.id;
    }

    public boolean getIsOpenLoop() {
        return this.isOpenLoop;
    }

    public int getLoopMode() {
        return this.loopMode;
    }

    public String getPendantListJson() {
        return this.pendantListJson;
    }

    public int getRxUpDown() {
        return this.rxUpDown;
    }

    public void setId(Long l2) {
        this.id = l2;
    }

    public void setIsOpenLoop(boolean z) {
        this.isOpenLoop = z;
    }

    public void setLoopMode(int i2) {
        this.loopMode = i2;
    }

    public void setPendantListJson(String str) {
        this.pendantListJson = str;
    }

    public void setRxUpDown(int i2) {
        this.rxUpDown = i2;
    }
}
