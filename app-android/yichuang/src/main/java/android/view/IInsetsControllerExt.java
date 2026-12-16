package android.view;

import android.content.Context;
import android.util.SparseArray;
import android.view.InsetsController;
import android.view.animation.Interpolator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInsetsControllerExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public interface IStaticExt {
        default Interpolator replaceIMEInterpolator(Interpolator ip) {
            return ip;
        }

        default long replaceIMEDurationMs(boolean show, int time) {
            return time;
        }

        default boolean setInsetAnimationTid(int type) {
            return false;
        }

        default void imeAnimatorStart(int requestedTypes, int types, long duration) {
        }

        default void imeAnimatorUpdate(int requestedTypes, int types) {
        }

        default long imeAnimatorFinished(int requestedTypes, long preJankCount) {
            return 0L;
        }

        default void imeAnimatorCancelled(int requestedTypes) {
        }

        default void setAnimationControls(SparseArray<InsetsSourceControl> insetsSourceControls) {
        }

        default void setAnimationFrameRate(int requestedTypes, boolean start) {
        }
    }

    default boolean isIgnoreTaskBarAnim(int types, SparseArray<InsetsSourceConsumer> sourceConsumers) {
        return false;
    }

    default boolean isIgnoreStatusBarAnim(boolean shown, int lastMRequestedVisibleTypes, int curMRequestedVisibleTypes, InsetsController.Host host) {
        return false;
    }

    default void setUseInsetsAnimationThread(boolean useInsetsAnimationThread, Context context) {
    }

    default boolean getUseInsetsAnimationThread() {
        return false;
    }
}
