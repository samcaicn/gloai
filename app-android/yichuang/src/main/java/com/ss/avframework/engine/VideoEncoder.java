package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;
import java.nio.ByteBuffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class VideoEncoder extends NativeObject {
    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public void a() {
    }

    public native void nativeEncoded(ByteBuffer byteBuffer, int i, int i2, int i3, long j, long j2);
}
