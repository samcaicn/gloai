package com.bytedance.android.live.effect.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LocalFilterModel {
    private int coverResId;
    private String filterFilePath;
    private String id;
    private String name;

    public LocalFilterModel() {
    }

    public LocalFilterModel(String str, int i, String str2, String str3) {
        this.id = str;
        this.coverResId = i;
        this.name = str2;
        this.filterFilePath = str3;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public int getCoverResId() {
        return this.coverResId;
    }

    public void setCoverResId(int i) {
        this.coverResId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getFilterFilePath() {
        return this.filterFilePath;
    }

    public void setFilterFilePath(String str) {
        this.filterFilePath = str;
    }
}
