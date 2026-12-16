package com.ss.avframework.transport;

import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class MP4Transport extends a {
    private native void nativeCreateNative(boolean z, boolean z2);

    public native void nativeStartRecord();

    public native void nativeStopRecord();

    @Override // com.ss.avframework.transport.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    public MP4Transport(boolean z, boolean z2) {
        nativeCreateNative(z, z2);
    }
}
