package android.view;

import android.graphics.BLASTBufferQueue;
import android.window.SurfaceSyncGroup;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface ISurfaceViewExt {
    default void setShowSurfaceCornerRadius(boolean show) {
    }

    default boolean isShowSurfaceCornerRadius() {
        return true;
    }

    default void setExcludeSnapshot(boolean exclude) {
    }

    default void addExcludeLayersIfNeed(ViewRootImpl viewRoot, SurfaceControl sc) {
    }

    default void removeExcludeLayersIfNeed(ViewRootImpl viewRoot, SurfaceControl sc) {
    }

    default void onDrawFinishedWithSync(SurfaceSyncGroup syncGroup, BLASTBufferQueue blastBufferQueue) {
    }

    default boolean shouldDelaySync() {
        return false;
    }

    default boolean shouldApplyDirectly() {
        return false;
    }
}
