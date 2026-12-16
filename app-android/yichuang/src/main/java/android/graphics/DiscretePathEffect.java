package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public class DiscretePathEffect extends PathEffect {
    private static native long nativeCreate(float f, float f2);

    public DiscretePathEffect(float segmentLength, float deviation) {
        this.native_instance = nativeCreate(segmentLength, deviation);
    }
}
