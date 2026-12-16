package android.view;

import android.graphics.PointF;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IViewGroupWrapper {
    default boolean isTransformedTouchPointInView(float x, float y, View child, PointF outLocalPoint) {
        return false;
    }

    default void dispatchGetDisplayList() {
    }
}
