package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class PaintFlagsDrawFilter extends DrawFilter {
    private static native long nativeConstructor(int i, int i2);

    public PaintFlagsDrawFilter(int clearBits, int setBits) {
        this.mNativeInt = nativeConstructor(clearBits, setBits);
    }
}
