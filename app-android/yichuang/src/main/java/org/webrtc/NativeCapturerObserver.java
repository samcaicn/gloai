package org.webrtc;

import org.webrtc.VideoFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class NativeCapturerObserver implements a {
    private final long a;

    private static native void nativeCapturerStarted(long j, boolean z);

    private static native void nativeCapturerStopped(long j);

    private static native void nativeOnFrameCaptured(long j, int i, int i2, int i3, long j2, VideoFrame.Buffer buffer);

    @Override // org.webrtc.a
    public void a(boolean z) {
        nativeCapturerStarted(this.a, z);
    }

    @Override // org.webrtc.a
    public void a() {
        nativeCapturerStopped(this.a);
    }

    @Override // org.webrtc.a
    public void a(VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.a, videoFrame.a().a(), videoFrame.a().b(), videoFrame.b(), videoFrame.c(), videoFrame.a());
    }
}
