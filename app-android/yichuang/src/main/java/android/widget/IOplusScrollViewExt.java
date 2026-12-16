package android.widget;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IOplusScrollViewExt {
    default OverScroller createSpringOverScrollerInstance(Context context) {
        return null;
    }

    default void onOverScrolled(OverScroller scroller, int scrollRange, int x, int y) {
    }

    default boolean canFling(boolean canFling) {
        return false;
    }

    default boolean shouldDisplayEdgeEffects(boolean shouldDisplay) {
        return false;
    }

    default void hookInitScrollView(Context context) {
    }

    default void markOnTouchEventMove(int y, int deltaY, int lastMotionY) {
    }

    default void markOnOverScrolled(int deltaY) {
    }
}
