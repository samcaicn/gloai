package android.view;

import android.util.SparseIntArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ISurfaceControlExt {
    default void onSetMatrix(SurfaceControl sc, float[] float9) {
    }

    default int getAnimationType(SurfaceControl sc) {
        return 0;
    }

    default boolean isFingerprintType(String scName) {
        return false;
    }

    default void updateSurfaceControlInfo(String name, SparseIntArray metadata) {
    }

    default boolean isLogToolRun() {
        return false;
    }

    default void setLayerId(int layerId) {
    }

    default boolean logAlpha(float alpha) {
        return false;
    }

    default boolean logPosition(float x, float y) {
        return false;
    }

    default int getLayerId() {
        return -1;
    }
}
