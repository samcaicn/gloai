package com.oplus.splitscreen;

import android.content.res.Resources;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface ISplitScreenManagerExt {
    default boolean hasLargeScreenFeature() {
        return false;
    }

    default int getDividerInsets(Resources res) {
        return 0;
    }
}
