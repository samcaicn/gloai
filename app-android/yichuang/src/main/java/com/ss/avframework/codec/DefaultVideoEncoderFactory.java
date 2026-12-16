package com.ss.avframework.codec;

import com.ss.avframework.engine.VideoEncoder;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DefaultVideoEncoderFactory extends VideoEncoderFactory {
    private VideoEncoderFactory a = new b();

    private native VideoEncoder nativeDefaultCreateVideoEncoder(String str, boolean z);

    private native String nativeDefaultGetSupportedFormats();

    @Override // com.ss.avframework.engine.VideoEncoderFactory
    public String b() {
        return this.a.b() + ":" + nativeDefaultGetSupportedFormats();
    }

    @Override // com.ss.avframework.engine.VideoEncoderFactory, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
        this.a.a();
    }
}
