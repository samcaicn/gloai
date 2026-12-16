package android.graphics;

import android.util.DisplayMetrics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPaintExt {
    default boolean getZgFlag() {
        return false;
    }

    default Typeface flipTypeface(Typeface typeface) {
        return null;
    }

    default Typeface replaceTypefaceWithVariation(Typeface typeface, Paint paint) {
        return null;
    }

    default void setForceZgFont(long paintPtr) {
    }

    default void injectedByOemOS(Typeface typeface, long paintPtr, Paint paint) {
    }

    default void hookOnSetTextSize(float textSize) {
    }

    default void setDisplayMetrics(DisplayMetrics displayMetrics) {
    }

    default String hookOnFontVariationSettingsChanged(String fontVariationSettings) {
        return fontVariationSettings;
    }
}
