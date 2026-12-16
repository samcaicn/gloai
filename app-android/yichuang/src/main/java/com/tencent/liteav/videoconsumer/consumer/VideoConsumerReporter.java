package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class VideoConsumerReporter extends com.tencent.liteav.videobase.videobase.f {
    @CalledByNative
    public VideoConsumerReporter(long j) {
        this.mNativeVideoReporter = j;
    }

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeNotifyError(long j, int i, String str);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeNotifyEvent(long j, int i, String str);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeNotifyWarning(long j, int i, String str);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeUpdateKeyStatus(long j, int i, int i2, double d);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeUpdateKeyStatusObject(long j, int i, int i2, Object obj);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeUpdateStatus(long j, int i, double d);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeUpdateStatusObject(long j, int i, Object obj);

    @Override // com.tencent.liteav.videobase.videobase.f
    public native void nativeUpdateStatusString(long j, int i, String str);

    @CalledByNative
    public synchronized void resetNativeHandle() {
        this.mNativeVideoReporter = 0L;
    }
}
