package android.view;

import android.R;
import android.content.Context;
import libcore.util.NativeAllocationRegistry;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class MotionPredictor {
    private final boolean mIsPredictionEnabled;
    private final long mPtr;

    /* renamed from: -$$Nest$smnativeGetNativeMotionPredictorFinalizer, reason: not valid java name */
    static /* bridge */ /* synthetic */ long m488$$Nest$smnativeGetNativeMotionPredictorFinalizer() {
        return nativeGetNativeMotionPredictorFinalizer();
    }

    private static native long nativeGetNativeMotionPredictorFinalizer();

    private static native long nativeInitialize(int i);

    private static native boolean nativeIsPredictionAvailable(long j, int i, int i2);

    private static native MotionEvent nativePredict(long j, long j2);

    private static native void nativeRecord(long j, MotionEvent motionEvent);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private static class RegistryHolder {
        public static final NativeAllocationRegistry REGISTRY = NativeAllocationRegistry.createMalloced(MotionPredictor.class.getClassLoader(), MotionPredictor.m488$$Nest$smnativeGetNativeMotionPredictorFinalizer());

        private RegistryHolder() {
        }
    }

    public MotionPredictor(Context context) {
        this(context.getResources().getBoolean(17891705), context.getResources().getInteger(R.integer.date_picker_header_max_lines_material));
    }

    public MotionPredictor(boolean isPredictionEnabled, int motionPredictionOffsetNanos) {
        this.mIsPredictionEnabled = isPredictionEnabled;
        this.mPtr = nativeInitialize(motionPredictionOffsetNanos);
        RegistryHolder.REGISTRY.registerNativeAllocation(this, this.mPtr);
    }

    public void record(MotionEvent event) {
        if (!this.mIsPredictionEnabled) {
            return;
        }
        nativeRecord(this.mPtr, event);
    }

    public MotionEvent predict(long predictionTimeNanos) {
        if (!this.mIsPredictionEnabled) {
            return null;
        }
        return nativePredict(this.mPtr, predictionTimeNanos);
    }

    public boolean isPredictionAvailable(int deviceId, int source) {
        return this.mIsPredictionEnabled && nativeIsPredictionAvailable(this.mPtr, deviceId, source);
    }
}
