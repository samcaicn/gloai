package android.graphics;

import android.graphics.Path;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPathExt {
    public static final float WEIGHT_DEFAULT = 1.0f;

    default boolean isAddArea() {
        return false;
    }

    default void hookPath(IPathExt pathExt) {
    }

    default void hookAddRect() {
    }

    default void hookAddRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
    }

    default void hookAddRoundRect(float left, float top, float right, float bottom, float[] radii, Path.Direction dir) {
    }

    default void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, float weight, Path.Direction dir) {
    }

    default void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
    }

    default void addSmoothRoundRect(RectF rect, float[] radii, Path.Direction dir, float weight) {
    }

    default float getWeight() {
        return 1.0f;
    }
}
