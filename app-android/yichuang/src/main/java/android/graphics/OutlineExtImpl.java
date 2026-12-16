package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OutlineExtImpl implements IOutlineExt {
    private static final float DEFAULT_WEIGHT = 1.5f;
    private static final String TAG = "OutlineExtImpl";
    private Outline mOutline;
    private float mWeight = DEFAULT_WEIGHT;
    private boolean mSmooth = false;

    public OutlineExtImpl(Object base) {
        this.mOutline = (Outline) base;
    }

    public void setSmoothRoundRect(int left, int top, int right, int bottom, float radius, float weight) {
        this.mSmooth = true;
        this.mWeight = weight;
        this.mOutline.setRoundRect(left, top, right, bottom, radius);
    }

    public void setSmoothRoundRect(int left, int top, int right, int bottom, float radius) {
        this.mSmooth = true;
        this.mOutline.setRoundRect(left, top, right, bottom, radius);
    }

    public void reset() {
        this.mSmooth = false;
        this.mWeight = DEFAULT_WEIGHT;
    }

    public boolean getSmooth() {
        return this.mSmooth;
    }

    public void setWeight(float weight) {
        this.mWeight = weight;
    }

    public float getWeight() {
        return this.mWeight;
    }
}
