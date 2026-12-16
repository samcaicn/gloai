package android.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ITransactionExt {
    default void createInstance() {
    }

    default void onApply() {
    }

    default long getTimeoutLimitMillis() {
        return 0L;
    }

    default void setTimeoutLimitMillis(long time) {
    }

    default void scheduleTimeoutTask() {
    }

    default boolean isSmoothRadiusOn() {
        return false;
    }

    default float getDefaultWeight() {
        return 0.0f;
    }

    default boolean isLayerShadowOn() {
        return false;
    }

    default void logApply(long transactionId) {
    }

    default void logMerge(long transactionId, long otherTransactionId) {
    }
}
