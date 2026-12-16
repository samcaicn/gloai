package common;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class Assert {
    public static void verify(boolean z) {
        if (!z) {
            throw new AssertionFailed();
        }
    }

    public static void verify(boolean z, String str) {
        if (!z) {
            throw new AssertionFailed(str);
        }
    }
}
