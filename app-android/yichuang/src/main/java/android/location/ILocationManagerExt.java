package android.location;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface ILocationManagerExt {
    default boolean checkPermission(int pid, int uid, String access) {
        return true;
    }

    default void handleCompatibilityException(Context context) {
    }

    default boolean isStealthMode(Context context) {
        return false;
    }
}
