package com.ss.avframework.effect;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import java.nio.Buffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeAudioStrange extends a {

    /* renamed from: d, reason: collision with root package name */
    private long f500d;

    /* renamed from: e, reason: collision with root package name */
    private int f501e;

    /* renamed from: f, reason: collision with root package name */
    private int f502f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f503g;
    private AudioDeviceModule.AudioRenderSink h;

    private native long nativeCreate(int i, int i2, String str, String str2);

    private native int nativeProcess(long j, Buffer buffer, int i, int i2, int i3, long j2);

    private native void nativeRelease(long j);

    private native int nativeUpdateResource(long j, String str, String str2);

    @Override // com.ss.avframework.effect.a
    public int a(String str) {
        return -1;
    }

    @Override // com.ss.avframework.effect.a
    public void b() {
        super.b();
        if (this.c) {
            this.h.a((Boolean) true);
        }
        this.h = null;
        this.f503g = true;
        synchronized (this) {
            long j = this.f500d;
            if (j != 0) {
                nativeRelease(j);
            }
        }
    }

    @Override // com.ss.avframework.effect.a
    public void a(boolean z) {
        if (this.f503g) {
            return;
        }
        super.a(z);
        if (!a()) {
            synchronized (this) {
                long j = this.f500d;
                if (j != 0) {
                    nativeRelease(j);
                    this.f500d = 0L;
                }
            }
            return;
        }
        long nativeCreate = nativeCreate(this.f501e, this.f502f, null, null);
        this.f500d = nativeCreate;
        if (nativeCreate == 0) {
            AVLog.h("NativeAudioStrange", "Create strange error.");
        }
    }
}
