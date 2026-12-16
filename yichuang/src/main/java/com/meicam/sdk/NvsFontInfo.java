package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsFontInfo {
    public String famlily;
    public boolean isItalic;
    public String postScriptName;
    public int weight;

    public NvsFontInfo(String str, int i2, boolean z) {
        this.famlily = str;
        this.weight = i2;
        this.isItalic = z;
    }

    public NvsFontInfo(String str, int i2, boolean z, String str2) {
        this.famlily = str;
        this.weight = i2;
        this.isItalic = z;
        this.postScriptName = str2;
    }
}
