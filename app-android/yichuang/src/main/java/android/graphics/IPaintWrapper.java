package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPaintWrapper {
    default String getFontVariationSettings() {
        return null;
    }

    default void setFontVariationSettings(String fontVariationSettings) {
    }

    default Typeface getTypeface() {
        return null;
    }

    default void setTypeface(Typeface typeface) {
    }

    default void getSetTypeface(long paintStr, long typefaceStr) {
    }

    default IPaintExt getExt() {
        return null;
    }
}
