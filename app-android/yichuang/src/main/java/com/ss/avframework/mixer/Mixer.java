package com.ss.avframework.mixer;

import com.ss.avframework.engine.NativeObject;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class Mixer extends NativeObject {
    private native boolean nativeEnable();

    private native int nativeGetOriginTrackIndex();

    private native int[] nativeGetTracks();

    private native boolean nativeRemoveTrack(int i);

    private native void nativeSetEnable(boolean z);

    private native void nativeSetOriginTrackIndex(int i);

    public void a(int i, boolean z) {
    }

    public native int nativeCreateTrack(Object obj);

    public native Object nativeGetDescription(int i);

    public native void nativeUpdateDescription(int i, Object obj);

    public boolean b() {
        return nativeEnable();
    }

    public void a(boolean z) {
        nativeSetEnable(z);
    }

    public void a(int i) {
        nativeRemoveTrack(i);
    }
}
