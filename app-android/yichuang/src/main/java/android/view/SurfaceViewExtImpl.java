package android.view;

import android.content.Context;
import android.graphics.BLASTBufferQueue;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemProperties;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.SurfaceSyncGroup;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceViewExtImpl implements ISurfaceViewExt {
    private static boolean DEBUG_PANIC = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final int DEFAULT_TRANSACTION_DELAY_MILLIS = 1000;
    private static final String TAG = "SurfaceViewExtImpl";
    private boolean mEnableExcludeLayers = false;
    private boolean mShowSurfaceCornerRadius = true;
    private SurfaceView mSurfaceView;

    public SurfaceViewExtImpl(Object base) {
        if (base instanceof SurfaceView) {
            this.mSurfaceView = (SurfaceView) base;
        }
    }

    public void setShowSurfaceCornerRadius(boolean show) {
        this.mShowSurfaceCornerRadius = show;
    }

    public boolean isShowSurfaceCornerRadius() {
        return this.mShowSurfaceCornerRadius;
    }

    public void setExcludeSnapshot(boolean exclude) {
        if (DEBUG_PANIC) {
            Log.d(TAG, "setExcludeSnapshot, exclude = " + exclude);
        }
        this.mEnableExcludeLayers = exclude;
    }

    public void addExcludeLayersIfNeed(ViewRootImpl viewRoot, SurfaceControl sc) {
        if (this.mEnableExcludeLayers && viewRoot != null) {
            if (DEBUG_PANIC) {
                Log.d(TAG, "addExcludeLayersIfNeed, viewRoot = " + viewRoot + ", sc = " + sc);
            }
            OplusWindowManager oplusWm = OplusWindowManager.getInstance();
            if (oplusWm != null) {
                oplusWm.addExcludeLayers(viewRoot.mWindow, sc);
            }
        }
    }

    public void removeExcludeLayersIfNeed(ViewRootImpl viewRoot, SurfaceControl sc) {
        if (this.mEnableExcludeLayers && viewRoot != null) {
            if (DEBUG_PANIC) {
                Log.d(TAG, "removeExcludeLayersIfNeed, viewRoot = " + viewRoot + ", sc = " + sc);
            }
            OplusWindowManager oplusWm = OplusWindowManager.getInstance();
            if (oplusWm != null) {
                oplusWm.removeExcludeLayers(viewRoot.mWindow, sc);
            }
        }
    }

    public void onDrawFinishedWithSync(final SurfaceSyncGroup syncGroup, final BLASTBufferQueue blastBufferQueue) {
        runOnUiThread(new Runnable() { // from class: android.view.SurfaceViewExtImpl.1
            @Override // java.lang.Runnable
            public void run() {
                Log.d(SurfaceViewExtImpl.TAG, "Start syncBufferTransaction for " + SurfaceViewExtImpl.this.mSurfaceView + " hash " + System.identityHashCode(SurfaceViewExtImpl.this.mSurfaceView));
                SurfaceViewExtImpl.this.mSurfaceView.getWrapper().performDrawFinished();
                SurfaceViewExtImpl.this.syncBufferTransaction(syncGroup, blastBufferQueue, 1000);
            }
        });
    }

    public boolean shouldDelaySync() {
        if (this.mSurfaceView == null) {
            return false;
        }
        this.mSurfaceView.getContext();
        return false;
    }

    private void runOnUiThread(Runnable runnable) {
        if (this.mSurfaceView == null) {
            Log.d(TAG, "failed to runOnUiThread since mSurfaceView == null, caller " + Debug.getCallers(50));
            return;
        }
        Handler handler = this.mSurfaceView.getHandler();
        if (handler != null && handler.getLooper() != Looper.myLooper()) {
            handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncBufferTransaction(final SurfaceSyncGroup surfaceSyncGroup, BLASTBufferQueue blastBufferQueue, final int timeOutMillis) {
        final Runnable timeOutTask = new Runnable() { // from class: android.view.SurfaceViewExtImpl.2
            @Override // java.lang.Runnable
            public void run() {
                Log.d(SurfaceViewExtImpl.TAG, SurfaceViewExtImpl.this.mSurfaceView + " syncBufferTransaction timeout in " + timeOutMillis + " millis,  force call markSyncReady  hash " + System.identityHashCode(SurfaceViewExtImpl.this.mSurfaceView));
                surfaceSyncGroup.markSyncReady();
            }
        };
        final Handler handler = this.mSurfaceView.getHandler();
        handler.postDelayed(timeOutTask, timeOutMillis);
        blastBufferQueue.syncNextTransaction(new Consumer() { // from class: android.view.SurfaceViewExtImpl$$ExternalSyntheticLambda0
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SurfaceViewExtImpl.this.lambda$syncBufferTransaction$0(surfaceSyncGroup, handler, timeOutTask, (SurfaceControl.Transaction) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncBufferTransaction$0(SurfaceSyncGroup surfaceSyncGroup, Handler handler, Runnable timeOutTask, SurfaceControl.Transaction transaction) {
        Log.d(TAG, this.mSurfaceView + " frame draw, call markSyncReady, remove timeout task hash " + System.identityHashCode(this.mSurfaceView));
        surfaceSyncGroup.markSyncReady();
        transaction.apply(false);
        handler.removeCallbacks(timeOutTask);
    }

    public boolean shouldApplyDirectly() {
        Context context;
        if (this.mSurfaceView == null || (context = this.mSurfaceView.getContext()) == null) {
            return false;
        }
        String packageName = context.getPackageName();
        return "com.amazon.avod.thirdpartyclient".equals(packageName);
    }
}
