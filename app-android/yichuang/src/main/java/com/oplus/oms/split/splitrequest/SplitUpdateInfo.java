package com.oplus.oms.split.splitrequest;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SplitUpdateInfo {
    private final String mSplitName;
    private final String mSplitUpdateVersion;

    public SplitUpdateInfo(String name, String version) {
        this.mSplitName = name;
        this.mSplitUpdateVersion = version;
    }

    public String getSplitName() {
        return this.mSplitName;
    }

    public String getSplitVersion() {
        return this.mSplitUpdateVersion;
    }
}
