package com.airbnb.lottie.opt;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class DrawFpsTracer {
    private static final long SECOND_NANOS = 1000000000;
    public static final String TAG = "DrawFpsTracer";
    private WeakReference<IFpsOutputListener> fpsOutputListener;
    private boolean start = false;
    private long curFrameTimeNanos = 0;
    private Counter doFrameCount = new Counter();
    private Counter syncMainDrawCount = new Counter();
    private Counter invalidateCount = new Counter();
    private Counter asyncMainUpdateCount = new Counter();
    private Counter asyncSubThreadDrawCount = new Counter();
    private long startMills = 0;
    private long endMills = 0;
    protected boolean isGlobalTracer = false;
    public float lottieSourceFrameRate = 0.0f;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface IFpsOutputListener {
        void output(float f, float f2, float f3, float f4, float f5, float f6);
    }

    public void start() {
        if (this.start) {
            return;
        }
        this.start = true;
        resetValue();
        this.startMills = System.currentTimeMillis();
    }

    public void stop() {
        if (this.start) {
            if (!this.isGlobalTracer) {
                output();
            }
            this.endMills = System.currentTimeMillis();
            resetValue();
            this.start = false;
        }
    }

    public void onAnimatorDoFrame(long j) {
        if (this.start) {
            this.curFrameTimeNanos = j;
            this.doFrameCount.increase(j);
            if (!this.isGlobalTracer || this.doFrameCount.frameTimeNanos - this.doFrameCount.lastOutputFrameTimeNanos < SECOND_NANOS) {
                return;
            }
            output();
        }
    }

    private void output() {
        IFpsOutputListener iFpsOutputListener;
        WeakReference<IFpsOutputListener> weakReference = this.fpsOutputListener;
        if (weakReference == null || (iFpsOutputListener = (IFpsOutputListener) ZeusTransformUtils.preCheckCast(weakReference.get(), IFpsOutputListener.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        iFpsOutputListener.output(this.doFrameCount.calculateFps(), this.syncMainDrawCount.calculateFps(), this.asyncMainUpdateCount.calculateFps(), this.asyncSubThreadDrawCount.calculateFps(), this.invalidateCount.calculateFps(), this.lottieSourceFrameRate);
        this.lottieSourceFrameRate = 0.0f;
    }

    public void onDrawableDraw() {
        if (this.start) {
            this.syncMainDrawCount.increase(this.curFrameTimeNanos);
        }
    }

    public void onDrawableInvalidate() {
        if (this.start) {
            this.invalidateCount.increase(this.curFrameTimeNanos);
        }
    }

    public void onAsyncGetDrawingBitmap(boolean z) {
        if (this.start && z) {
            this.asyncMainUpdateCount.increase(this.curFrameTimeNanos);
        }
    }

    public void onAsyncDraw(boolean z) {
        if (this.start && z) {
            this.asyncSubThreadDrawCount.increase(this.curFrameTimeNanos);
        }
    }

    public void setFpsOutputListener(IFpsOutputListener iFpsOutputListener) {
        IFpsOutputListener iFpsOutputListener2 = (IFpsOutputListener) ZeusTransformUtils.wrapperContextForParams(iFpsOutputListener, IFpsOutputListener.class, "com.byted.broadcast.lite");
        if (iFpsOutputListener2 == null) {
            this.fpsOutputListener = null;
        } else {
            this.fpsOutputListener = new WeakReference<>(iFpsOutputListener2);
        }
    }

    private void resetValue() {
        this.startMills = 0L;
        this.curFrameTimeNanos = 0L;
        this.doFrameCount.reset();
        this.syncMainDrawCount.reset();
        this.asyncMainUpdateCount.reset();
        this.asyncSubThreadDrawCount.reset();
        this.invalidateCount.reset();
        this.lottieSourceFrameRate = 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class Counter {
        private long frameTimeNanos = 0;
        private long count = 0;
        private long lastOutputFrameTimeNanos = 0;
        private long lastOutputCount = 0;

        public void reset() {
            this.frameTimeNanos = 0L;
            this.count = 0L;
            this.lastOutputFrameTimeNanos = 0L;
            this.lastOutputCount = 0L;
        }

        public void increase(long j) {
            if (j != this.frameTimeNanos) {
                long j2 = this.count + 1;
                this.count = j2;
                this.frameTimeNanos = j;
                if (this.lastOutputFrameTimeNanos == 0) {
                    this.lastOutputFrameTimeNanos = j;
                    this.lastOutputCount = j2;
                }
            }
        }

        public int calculateFps() {
            long j = this.frameTimeNanos;
            long j2 = j - this.lastOutputFrameTimeNanos;
            int i = j2 > 0 ? (int) (((((float) ((this.count - this.lastOutputCount) * DrawFpsTracer.SECOND_NANOS)) * 1.0f) / ((float) j2)) + 0.5f) : 0;
            this.lastOutputFrameTimeNanos = j;
            this.lastOutputCount = this.count;
            return i;
        }
    }
}
