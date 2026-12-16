package com.tencent.liteav.videoproducer.producer;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videobase.frame.PixelFrame;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class NativeCustomVideoProcessListener implements CustomVideoProcessListener {
    private long mNativeVideoCustomProcessListener;

    @CalledByNative
    private NativeCustomVideoProcessListener(long j) {
        this.mNativeVideoCustomProcessListener = 0L;
        this.mNativeVideoCustomProcessListener = j;
    }

    private native void nativeOnGLContextCreated(long j);

    private native void nativeOnGLContextDestroy(long j);

    private native void nativeOnProcessFrame(long j, PixelFrame pixelFrame, PixelFrame pixelFrame2, int i, int i2, long j2, int i3);

    @CalledByNative
    private synchronized void reset() {
        this.mNativeVideoCustomProcessListener = 0L;
    }

    @Override // com.tencent.liteav.videoproducer.producer.CustomVideoProcessListener
    public synchronized void onGLContextCreated() {
        long j = this.mNativeVideoCustomProcessListener;
        if (j != 0) {
            nativeOnGLContextCreated(j);
        }
    }

    @Override // com.tencent.liteav.videoproducer.producer.CustomVideoProcessListener
    public synchronized void onGLContextDestroy() {
        long j = this.mNativeVideoCustomProcessListener;
        if (j != 0) {
            nativeOnGLContextDestroy(j);
        }
    }

    @Override // com.tencent.liteav.videoproducer.producer.CustomVideoProcessListener
    public synchronized void onProcessFrame(PixelFrame pixelFrame, PixelFrame pixelFrame2) {
        long j = this.mNativeVideoCustomProcessListener;
        if (j != 0) {
            nativeOnProcessFrame(j, pixelFrame, pixelFrame2, pixelFrame.getWidth(), pixelFrame.getHeight(), pixelFrame.getTimestamp(), pixelFrame.getPixelFormatType().getValue());
        }
    }
}
