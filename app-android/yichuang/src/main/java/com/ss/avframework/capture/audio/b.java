package com.ss.avframework.capture.audio;

import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.TEBundle;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AudioCapturerFromADM.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends AudioCapturer {
    AudioCapturer.a b;

    /* renamed from: d, reason: collision with root package name */
    private int f485d;

    /* renamed from: e, reason: collision with root package name */
    private AudioDeviceModule f486e;

    public b(int i, AudioDeviceModule audioDeviceModule, int i2, int i3, AudioCapturer.a aVar) {
        AudioCapturer.a aVar2 = (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite");
        this.f486e = audioDeviceModule;
        this.f485d = 0;
        this.b = aVar2;
        audioDeviceModule.a(aVar2);
        this.f486e.a(this.f486e.m());
        a(i);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void c() {
        int n = this.f486e.n();
        if (n != 0) {
            throw new IllegalStateException("Start adm audio record failure (" + n + ")");
        }
        this.f485d = 1;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void d() {
        this.f486e.p();
        this.f485d = 2;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        return this.f486e.m().a("audio_channels");
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.f485d;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        super.a();
        this.f486e = null;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void f() {
        super.f();
        AudioDeviceModule audioDeviceModule = this.f486e;
        if (audioDeviceModule != null) {
            audioDeviceModule.v();
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(boolean z) {
        this.a = z;
        AudioDeviceModule audioDeviceModule = this.f486e;
        if (audioDeviceModule != null) {
            audioDeviceModule.c(z);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(int i, int i2, int i3) {
        AudioDeviceModule audioDeviceModule = this.f486e;
        if (audioDeviceModule != null) {
            TEBundle m = audioDeviceModule.m();
            m.a("audio_channels", i2);
            m.a("audio_sample", i);
            this.f486e.a(m);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void e() {
        super.e();
        AudioDeviceModule audioDeviceModule = this.f486e;
        if (audioDeviceModule != null) {
            audioDeviceModule.u();
        }
    }
}
