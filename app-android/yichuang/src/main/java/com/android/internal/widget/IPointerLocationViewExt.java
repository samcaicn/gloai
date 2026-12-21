package com.android.internal.widget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPointerLocationViewExt {
    default boolean enableInputLogV() {
        return false;
    }

    default boolean inputLogd(String tag, String msg) {
        return false;
    }
}
