package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class EdrLayerInfo {
    private static final boolean DBG = true;
    private static final String TAG = "EdrLayerInfo";
    private static final boolean VDBG = false;
    private final int mBacklightType;
    private final float mScale;
    private final boolean mScaleApplyImmediately;
    private final int mToggle;

    private EdrLayerInfo(int toggle, float scale, boolean scaleApplyImmediately, int backlightType) {
        this.mToggle = toggle;
        this.mScale = scale;
        this.mScaleApplyImmediately = scaleApplyImmediately;
        this.mBacklightType = backlightType;
    }

    public int getToggle() {
        return this.mToggle;
    }

    public float getScale() {
        return this.mScale;
    }

    public boolean getScaleApplyImmediately() {
        return this.mScaleApplyImmediately;
    }

    public int getBacklightType() {
        return this.mBacklightType;
    }
}
