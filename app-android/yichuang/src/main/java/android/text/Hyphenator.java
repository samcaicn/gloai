package android.text;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class Hyphenator {
    private static native void nInit();

    private Hyphenator() {
    }

    public static void init() {
        nInit();
    }
}
