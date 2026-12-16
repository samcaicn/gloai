package android.graphics;

import android.graphics.Path;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IPathWrapper {
    default IPathExt getPathExt() {
        return new IPathExt() { // from class: android.graphics.IPathWrapper.1
        };
    }

    default void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, float weight, Path.Direction dir) {
    }

    default void addSmoothRoundRect(float left, float top, float right, float bottom, float rx, float ry, Path.Direction dir) {
    }

    default void addSmoothRoundRect(RectF rect, float[] radii, Path.Direction dir, float weight) {
    }
}
