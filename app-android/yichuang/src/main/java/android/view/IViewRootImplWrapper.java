package android.view;

import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.os.Handler;
import android.util.MergedConfiguration;
import android.view.SurfaceControl;
import android.view.ViewRootImpl;
import android.view.WindowManager;
import android.window.ActivityWindowInfo;
import android.window.SurfaceSyncGroup;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IViewRootImplWrapper {
    default void collectRootScrollCaptureTargets(ScrollCaptureSearchResults results) {
    }

    default Object getSocExtImpl() {
        return null;
    }

    default IViewRootImplExt getExtImpl() {
        return new IViewRootImplExt() { // from class: android.view.IViewRootImplWrapper.1
        };
    }

    default Handler getHandler() {
        return new Handler();
    }

    default SurfaceControl getSurfaceControl() {
        return null;
    }

    default SurfaceControl.Transaction getSurfaceControlTransaction() {
        return null;
    }

    default Choreographer getChoreographer() {
        return Choreographer.getMainThreadInstance();
    }

    default WindowManager.LayoutParams getWindowAttributes() {
        return new WindowManager.LayoutParams();
    }

    default String getBasePackageName() {
        return null;
    }

    default ViewRootImpl.TraversalRunnable getTraversalRunnable() {
        return null;
    }

    default ViewRootImpl.WindowInputEventReceiver getInputEventReceiver() {
        return null;
    }

    default int getTraversalBarrier() {
        return 0;
    }

    default void setTraversalBarrier(int traversalBarrier) {
    }

    default boolean getTraversalScheduled() {
        return false;
    }

    default void scheduleTraversals() {
    }

    default Display getDisplay() {
        return null;
    }

    default void setTraversalScheduled(boolean traversalScheduled) {
    }

    default boolean getUnbufferedInputDispatch() {
        return false;
    }

    default void notifyRendererOfFramePending() {
    }

    default void pokeDrawLockIfNeeded() {
    }

    default void scheduleConsumeBatchedInput() {
    }

    default boolean isRemoved() {
        return false;
    }

    default SurfaceControl getSurfaceViewBoundsLayer() {
        return null;
    }

    default ArrayList<ViewRootImpl.SurfaceChangedCallback> getSurfaceChangedCallbacks() {
        return null;
    }

    default Context getContext() {
        return null;
    }

    default void addToWmsSync(SurfaceSyncGroup syncGroup) {
    }

    default void addToActiveSurfaceSync(SurfaceSyncGroup syncGroup) {
    }

    default BLASTBufferQueue getBLASTBufferQueue() {
        return null;
    }

    default MergedConfiguration getLastReportedMergedConfiguration() {
        return null;
    }

    default void registerCallbackForCurrentFrameInner(SurfaceControl.Transaction hdrTransaction) {
    }

    default ActivityWindowInfo getLastReportedActivityWindowInfo() {
        return null;
    }

    default Thread getMainThread() {
        return null;
    }
}
