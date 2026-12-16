package android.animation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IAnimationMonitorExt {
    default void setAnimatorDebug(boolean animatorDebug) {
    }

    default void hookAnimator() {
    }

    default void hookAnimationStart() {
    }

    default void hookAnimationEnd() {
    }

    default void hookAfterUpdateProperty(long frameTime) {
    }

    default String getAnimatorDebugInformation(int type) {
        return null;
    }

    default void notifyEndAnimation(ValueAnimator animator) {
    }

    default void hookObjectAnimationStart(ObjectAnimator animator) {
    }
}
