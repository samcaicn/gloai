package android.graphics;

import android.os.IBinder;
import android.view.Surface;
import android.view.SurfaceControl;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BLASTBufferQueue {
    private volatile boolean destroying;
    public long mNativeObject;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface TransactionHangCallback {
        void onTransactionHang(String str);
    }

    private static native void nativeApplyPendingTransactions(long j, long j2);

    private static native void nativeClearQueuedBuffers(long j);

    private static native void nativeClearSyncTransaction(long j);

    private static native long nativeCreate(String str, boolean z);

    private static native void nativeDestroy(long j);

    private static native SurfaceControl.Transaction nativeGatherPendingTransactions(long j, long j2);

    private static native long nativeGetBufferCountFromProducer(long j);

    private static native long nativeGetLastAcquiredFrameNum(long j);

    private static native Surface nativeGetSurface(long j, boolean z);

    private static native int nativeGetUndequeuedBufferCount(long j);

    private static native boolean nativeIsSameSurfaceControl(long j, long j2);

    private static native void nativeMergeWithNextTransaction(long j, long j2, long j3);

    private static native void nativePresentLatest(long j);

    private static native void nativeSetApplyToken(long j, IBinder iBinder);

    private static native void nativeSetTransactionHangCallback(long j, TransactionHangCallback transactionHangCallback);

    private static native void nativeSetUndequeuedBufferCount(long j, int i);

    private static native void nativeStopContinuousSyncTransaction(long j);

    private static native boolean nativeSyncNextTransaction(long j, Consumer<SurfaceControl.Transaction> consumer, boolean z);

    private static native void nativeUpdate(long j, long j2, long j3, long j4, int i);

    public BLASTBufferQueue(String name, SurfaceControl sc, int width, int height, int format) {
        this(name, true);
        update(sc, width, height, format);
    }

    public BLASTBufferQueue(String name, boolean updateDestinationFrame) {
        this.destroying = false;
        this.mNativeObject = nativeCreate(name, updateDestinationFrame);
    }

    public void destroy() {
        this.destroying = true;
        nativeDestroy(this.mNativeObject);
        this.mNativeObject = 0L;
    }

    public Surface createSurface() {
        return nativeGetSurface(this.mNativeObject, false);
    }

    public Surface createSurfaceWithHandle() {
        return nativeGetSurface(this.mNativeObject, true);
    }

    public void setUndequeuedBufferCount(int count) {
        nativeSetUndequeuedBufferCount(this.mNativeObject, count);
    }

    public int getUndequeuedBufferCount() {
        return nativeGetUndequeuedBufferCount(this.mNativeObject);
    }

    public boolean syncNextTransaction(boolean acquireSingleBuffer, Consumer<SurfaceControl.Transaction> callback) {
        return nativeSyncNextTransaction(this.mNativeObject, callback, acquireSingleBuffer);
    }

    public void clearQueuedBuffers() {
        nativeClearQueuedBuffers(this.mNativeObject);
    }

    public boolean syncNextTransaction(Consumer<SurfaceControl.Transaction> callback) {
        return syncNextTransaction(true, callback);
    }

    public void stopContinuousSyncTransaction() {
        nativeStopContinuousSyncTransaction(this.mNativeObject);
    }

    public void clearSyncTransaction() {
        nativeClearSyncTransaction(this.mNativeObject);
    }

    public void update(SurfaceControl sc, int width, int height, int format) {
        nativeUpdate(this.mNativeObject, sc.mNativeObject, width, height, format);
    }

    protected void finalize() throws Throwable {
        try {
            this.destroying = true;
            if (this.mNativeObject != 0) {
                nativeDestroy(this.mNativeObject);
            }
        } finally {
            super.finalize();
        }
    }

    public void mergeWithNextTransaction(SurfaceControl.Transaction t, long frameNumber) {
        nativeMergeWithNextTransaction(this.mNativeObject, t.mNativeObject, frameNumber);
    }

    public void mergeWithNextTransaction(long nativeTransaction, long frameNumber) {
        nativeMergeWithNextTransaction(this.mNativeObject, nativeTransaction, frameNumber);
    }

    public void applyPendingTransactions(long frameNumber) {
        nativeApplyPendingTransactions(this.mNativeObject, frameNumber);
    }

    public long getLastAcquiredFrameNum() {
        return nativeGetLastAcquiredFrameNum(this.mNativeObject);
    }

    public boolean isSameSurfaceControl(SurfaceControl sc) {
        return nativeIsSameSurfaceControl(this.mNativeObject, sc.mNativeObject);
    }

    public SurfaceControl.Transaction gatherPendingTransactions(long frameNumber) {
        return nativeGatherPendingTransactions(this.mNativeObject, frameNumber);
    }

    public void setTransactionHangCallback(TransactionHangCallback hangCallback) {
        nativeSetTransactionHangCallback(this.mNativeObject, hangCallback);
    }

    public void setApplyToken(IBinder applyToken) {
        nativeSetApplyToken(this.mNativeObject, applyToken);
    }

    public long getBufferCountFromProducer() {
        if (this.mNativeObject == 0 || this.destroying) {
            return 0L;
        }
        return nativeGetBufferCountFromProducer(this.mNativeObject);
    }

    public void presentLastFrame() {
        if (this.mNativeObject != 0 && !this.destroying) {
            nativePresentLatest(this.mNativeObject);
        }
    }
}
