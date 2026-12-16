package com.ss.videoarch.strategy;

import com.ss.videoarch.strategy.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeObject {
    protected long mNativeObj = 0;

    private native void nativeRelease(long j);

    public synchronized void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            nativeRelease(j);
            this.mNativeObj = 0L;
        }
    }

    public void setNativeObj(long j) {
        this.mNativeObj = j;
    }

    private long getNativeObj() {
        return this.mNativeObj;
    }

    public void finalize() throws Throwable {
        if (this.mNativeObj != 0) {
            release();
        }
    }
}
