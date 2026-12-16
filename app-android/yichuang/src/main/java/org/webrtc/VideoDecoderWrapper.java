package org.webrtc;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class VideoDecoderWrapper {
    private static native void nativeOnDecodedFrame(long j, VideoFrame videoFrame);

    private static native void nativeOnDecoderInited(long j, long j2);

    private static native void nativeOnMediaCodecException(long j, String str);

    VideoDecoderWrapper() {
    }
}
