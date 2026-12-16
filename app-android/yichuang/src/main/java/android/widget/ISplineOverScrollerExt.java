package android.widget;

import android.content.Context;
import android.util.Pair;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ISplineOverScrollerExt {
    default void hookSaveCurrVeloAccuCount() {
    }

    default void hookSetAbortTime(long time) {
    }

    default void hookResetVeloAccuCount() {
    }

    default void hookStartFling(long now, float currVelo, int velo, boolean finished) {
    }

    default Pair<Integer, Double> hookEndFling(Context context, int velocity, float flingFriction) {
        return new Pair<>(0, Double.valueOf(0.0d));
    }

    default void onFlingStart(int duration, int velocity, int position) {
    }

    default void onFlingFinish() {
    }

    default void onFlingPositionUpdate(int velocity, int position) {
    }

    default void onFlingStateUpdate(int state) {
    }

    default void markOnStartScroll() {
    }

    default void markOnFling() {
    }

    default long markOnUpdateStart(long startTime, long currentTime) {
        return currentTime;
    }

    default void markOnUpdateSpline(int splineDuration, float t, long currentTime, int offset) {
    }

    default void markOnUpdateEnd() {
    }
}
