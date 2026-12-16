package com.ss.avframework.effect;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JNINamespace;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.nio.Buffer;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class NativeAudioCatcher extends AudioSink {
    private long a;
    private WeakReference<AudioDeviceModule> b;
    private int c;

    /* renamed from: d, reason: collision with root package name */
    private int f499d;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface Observer {
    }

    private native long nativeCreate();

    private native boolean nativeInit(long j, String str, long j2, int i, boolean z, long j3, int i2, int i3);

    private native void nativeProcess(long j, Buffer buffer, int i, int i2, int i3, long j2);

    private native void nativeRelease(long j);

    private native void nativeStart(long j, Observer observer);

    private native void nativeStop(long j);

    public int b() {
        return this.f499d;
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        int i = this.f499d;
        if (i != 3 && i != -1) {
            this.f499d = 3;
            AudioDeviceModule audioDeviceModule = (AudioDeviceModule) ZeusTransformUtils.preCheckCast(this.b.get(), AudioDeviceModule.class, "com.byted.broadcast.lite");
            if (audioDeviceModule != null) {
                audioDeviceModule.b(this.c, this);
            }
            AVLog.f("NativeAudioCatcher", "release invoked.");
            nativeStop(this.a);
            long j = this.a;
            if (j != 0) {
                nativeRelease(j);
                this.a = 0L;
            }
            super.a();
        }
    }
}
