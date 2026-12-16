package com.oplus.dynamicframerate;

import android.os.Handler;
import android.view.InputEvent;
import android.view.MotionEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAnimationSpeedAware {
    public static final int STATE_FLING_ANIMATION = 3;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SCROLL_ANIMATION = 2;

    default void onEventHandled(Object vri, MotionEvent ev) {
    }

    default void onFlingStart(int duration, int velocity, int position) {
    }

    default void onFlingPositionUpdate(int velocity, int position) {
    }

    default void onFlingStateUpdate(int state) {
    }

    default void onFlingFinish() {
    }

    default void onScrollChanged(int l, int t, int oldl, int oldt) {
    }

    default void onStartScroll(int x, int y) {
    }

    default void onUpdateScroll(int x, int y) {
    }

    default void onFinishScroll() {
    }

    default void onDeliverInputEvent(InputEvent event) {
    }

    default void syncInfoTogether() {
    }

    default void setHandler(Handler handler) {
    }

    default void updateScreenSize(int width, int height) {
    }

    default void resetAnimationInfo() {
    }
}
