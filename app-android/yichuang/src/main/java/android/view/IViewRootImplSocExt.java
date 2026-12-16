package android.view;

import android.content.Context;
import android.graphics.BLASTBufferQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IViewRootImplSocExt {
    default void setHaveMoveEvent(MotionEvent event) {
    }

    default void setBLASTBufferQueue(BLASTBufferQueue bLASTBufferQueue) {
    }

    default void hookScrollPerfHint(Context context) {
    }

    default void hookMotionEventPerfHint(MotionEvent event, Context context) {
    }

    default void scaleMotionEvent(InputEvent inputEvent) {
    }

    default void setSurfaceCreated(boolean created) {
    }

    default void hookFinishDrawingPerfHint() {
    }

    default void hookOnFrameDrawPerfHint() {
    }

    default void hookInputBegin(MotionEvent event, Context context) {
    }

    default void hookRealDrawPerfHint() {
    }
}
