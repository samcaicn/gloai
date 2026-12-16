package com.ss.avframework.codec;

import com.ss.avframework.engine.AudioEncoder;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DefaultAudioEncoderFactory extends AudioEncoderFactory {
    private static final String a = "com.ss.avframework.codec.DefaultAudioEncoderFactory";

    private native AudioEncoder nativeDefaultCreateAudioEncoder(String str, boolean z);

    private native String nativeDefaultGetSupportedFormats();

    @Override // com.ss.avframework.engine.AudioEncoderFactory
    public String b() {
        String b = a.b();
        String nativeDefaultGetSupportedFormats = nativeDefaultGetSupportedFormats();
        if (nativeDefaultGetSupportedFormats == null || nativeDefaultGetSupportedFormats.isEmpty()) {
            return b;
        }
        return b + ":" + nativeDefaultGetSupportedFormats;
    }
}
