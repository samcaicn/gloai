package android.text;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ITextLineExt {
    default boolean hookjustify(float justifyWidth, int spaces, int start, int end, boolean charsValid, char[] chars, CharSequence text, int mstart) {
        return false;
    }
}
