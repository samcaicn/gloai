package android.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IOutlineExt {
    public static final float WEIGHT_DEFAULT = 1.0f;

    default void setSmoothRoundRect(int left, int top, int right, int bottom, float radius, float weight) {
    }

    default void setSmoothRoundRect(int left, int top, int right, int bottom, float radius) {
    }

    default void reset() {
    }

    default void setWeight(float weight) {
    }

    default boolean getSmooth() {
        return false;
    }

    default float getWeight() {
        return 1.0f;
    }
}
