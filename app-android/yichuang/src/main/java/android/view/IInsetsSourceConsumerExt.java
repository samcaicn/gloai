package android.view;

import android.view.SurfaceControl;
import java.util.function.Supplier;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IInsetsSourceConsumerExt {
    default void updateLeashPositionIfNeeded(InsetsSourceControl control, InsetsSourceControl lastControl, boolean needAnimation, boolean isAnimationPending, Supplier<SurfaceControl.Transaction> transactionSupplier) {
    }

    default boolean isVisible(InsetsSourceControl control, InsetsController insetsController, InsetsState state, int id) {
        return false;
    }
}
