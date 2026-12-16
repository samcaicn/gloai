package com.bytedance.bae.webrtc;

import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebRtcAudioRecord {
    private static final int a;
    private static int b;

    private static int a() {
        return 0;
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    private native void nativeDataIsRecorded(int i, long j);

    static {
        int a2 = a();
        a = a2;
        b = a2;
    }
}
