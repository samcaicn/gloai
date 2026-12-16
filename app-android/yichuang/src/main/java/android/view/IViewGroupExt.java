package android.view;

import android.graphics.Canvas;
import android.view.ViewGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IViewGroupExt {
    default void d(String tag, String msg) {
    }

    default void v(String tag, String msg) {
    }

    default boolean isLevelDebug() {
        return false;
    }

    default boolean isLevelVerbose() {
        return false;
    }

    default void hookdispatchTouchEvent(MotionEvent ev, IViewExt viewExt) {
    }

    default void markDispatchDraw(ViewGroup viewGroup, Canvas canvas) {
    }

    default void markDrawChild(ViewGroup viewGroup, View view, Canvas canvas) {
    }

    default boolean hookdrawChild(Canvas canvas, View child, long drawingTime) {
        return true;
    }

    default boolean markOnDispatchTouchEvent(MotionEvent event, View view) {
        return false;
    }

    default void markOnAddView(View child) {
    }

    default void markOnRemoveView(View child) {
    }

    default void inputLogDebug(String content) {
    }

    default void inputLogDebug(String content, View child) {
    }

    default void inputLogError(String content) {
    }

    default boolean isInputErrorLogOn() {
        return false;
    }

    default boolean isInputDebugLogOn() {
        return false;
    }

    default void adjustMeasureChildSizeIfNeed(ViewGroup.LayoutParams lp, ViewGroup parent, View child, int parentHeightMeasureSpec) {
    }

    default boolean onInterceptTouchEvent(ViewGroup viewGroup, MotionEvent ev) {
        return false;
    }
}
