package com.ss.avframework.engine;

import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeObject {
    protected long h = 0;

    private native void nativeRelease(long j);

    public synchronized void a() {
        long j = this.h;
        if (j != 0) {
            nativeRelease(j);
            this.h = 0L;
        }
    }

    public void a_(long j) {
        this.h = j;
    }

    public void finalize() throws Throwable {
        if (this.h != 0) {
            a();
        }
    }
}
