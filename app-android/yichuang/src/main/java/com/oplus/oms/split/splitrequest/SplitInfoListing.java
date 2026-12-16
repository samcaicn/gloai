package com.oplus.oms.split.splitrequest;

import java.util.LinkedHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class SplitInfoListing {
    private final LinkedHashMap<String, SplitInfo> mSplitInfoMap;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SplitInfoListing(LinkedHashMap<String, SplitInfo> splitInfoMap) {
        this.mSplitInfoMap = splitInfoMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public LinkedHashMap<String, SplitInfo> getSplitInfoMap() {
        return this.mSplitInfoMap;
    }
}
