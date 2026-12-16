package android.util;

import android.graphics.drawable.Drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IIconDrawableFactoryExt {
    default boolean isOemIcons() {
        return false;
    }

    default boolean isMultiAppUserId(int userId) {
        return false;
    }

    default Drawable hookgetBadgedIcon(Drawable icon) {
        return icon;
    }
}
