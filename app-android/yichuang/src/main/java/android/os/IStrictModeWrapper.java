package android.os;

import android.os.StrictMode;
import android.os.strictmode.Violation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IStrictModeWrapper {
    default int getThreadPolicyMask() {
        return 0;
    }

    default boolean tooManyViolationsThisLoop() {
        return false;
    }

    default void startHandlingViolationException(Violation e) {
    }

    default void enable(StrictMode.ThreadPolicy.Builder builder, int mask) {
    }

    default void disable(StrictMode.ThreadPolicy.Builder builder, int mask) {
    }

    default boolean isCustomSlowCallEnable() {
        return false;
    }
}
