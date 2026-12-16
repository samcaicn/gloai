package com.bytedance.android.livehostapi.business.depend.hashtag;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHashTag {
    private final String id;
    private boolean isCustom;
    private final String name;
    private String source;

    public LiveHashTag(String str, String str2) {
        this.isCustom = false;
        this.source = "";
        this.id = str;
        this.name = str2;
    }

    public LiveHashTag(String str, String str2, boolean z, String str3) {
        this.isCustom = false;
        this.source = "";
        this.id = str;
        this.name = str2;
        this.isCustom = z;
        this.source = str3;
    }

    public String getSource() {
        return this.source;
    }

    public String getName() {
        return this.name;
    }

    public String getId() {
        return this.id;
    }

    public boolean isCustom() {
        return this.isCustom;
    }
}
