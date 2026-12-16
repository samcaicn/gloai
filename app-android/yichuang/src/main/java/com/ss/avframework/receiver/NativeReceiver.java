package com.ss.avframework.receiver;

import com.ss.avframework.engine.AudioDecoderFactory;
import com.ss.avframework.engine.Receiver;
import com.ss.avframework.engine.VideoDecoderFactory;
import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeReceiver extends Receiver {
    private native int nativeAudioBuffer(ByteBuffer byteBuffer, boolean z, long j);

    private native int nativeAudioBufferWithTimestampMs(ByteBuffer byteBuffer, boolean z, long j, IntBuffer intBuffer);

    private native long nativeCreate(VideoDecoderFactory videoDecoderFactory, AudioDecoderFactory audioDecoderFactory);

    private native void nativeRelease();

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.h != 0) {
            nativeRelease();
            this.h = 0L;
        }
    }
}
