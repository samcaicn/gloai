package android.util;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface INtpTrustedTimeExt {
    default void init(Context context) {
    }

    default boolean refreshOplusNtpTrustedTime(int localTimeout) {
        return false;
    }

    default boolean isRefreshNtpNeedReturn() {
        return false;
    }
}
