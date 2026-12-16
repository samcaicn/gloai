package com.bytedance.bae.webrtc;

import android.os.Build;
import java.nio.ByteBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebRtcAudioTrack {
    private static final int a;
    private static int b;

    private native void nativeCacheDirectBufferAddress(ByteBuffer byteBuffer, long j);

    private native void nativeGetPlayoutData(int i, long j);

    static {
        int a2 = a();
        a = a2;
        b = a2;
    }

    private static int a() {
        return Build.VERSION.SDK_INT >= 21 ? 2 : 0;
    }
}
