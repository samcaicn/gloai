package android.view;

import android.graphics.Rect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IRemoteTaskWindowInsetHelperExt {
    default void updateDisplayId(int id) {
    }

    default InsetsSource updateInsetSourceIfNeeded(InsetsSource source, int type, Rect frame) {
        return null;
    }

    default boolean isDisplayChanged() {
        return false;
    }
}
