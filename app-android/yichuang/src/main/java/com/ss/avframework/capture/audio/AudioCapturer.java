package com.ss.avframework.capture.audio;

import com.ss.avframework.engine.AudioSource;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class AudioCapturer extends AudioSource {
    protected boolean a = false;
    private int b = 1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface a {
        void a(int i, Exception exc);
    }

    public abstract void c();

    public abstract void d();

    public void e() {
    }

    public void f() {
    }

    public abstract int h();

    public int b() {
        return this.b;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(double d2) {
        nativeSetVolume(d2);
    }

    public void a(long j) {
        nativeSetAudioQuantizeGapPeriod(j);
    }

    public void a(boolean z) {
        this.a = z;
        nativeSetMute(z);
    }

    public boolean g() {
        return this.a;
    }

    public void a(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3);
    }

    @Override // com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
    }
}
