package android.app;

import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IApplicationPackageManagerWrapper {
    default Object newResourceName(String packageName, int iconId) {
        return new Object();
    }

    default Drawable getCachedIcon(Object resourceName) {
        return null;
    }

    default void putCachedIcon(Object resourceName, Drawable drawable) {
    }
}
