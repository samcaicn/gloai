package com.ss.avframework.livestreamv2.a;

import android.os.Handler;
import android.util.AndroidRuntimeException;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.g;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.Buffer;

/* compiled from: LiveStreamAudioCaptureFromADM.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class d extends c {
    private static final String l = "d";
    private boolean m;
    private boolean n;
    private boolean o;

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void e() {
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void f() {
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.engine.a
    public int i() {
        return 1;
    }

    @Override // com.ss.avframework.livestreamv2.a.c
    public int j() {
        return 5;
    }

    @Override // com.ss.avframework.livestreamv2.a.c
    public void b(final int i) {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.1
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.n) {
                    return;
                }
                boolean z = 7 == i;
                d.this.c.e(z);
                AVLog.f(d.l, "switch to VoIP " + z);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer
    public void a(double d2) {
        AudioDeviceModule audioDeviceModule = this.c;
        if (audioDeviceModule != null) {
            audioDeviceModule.a((float) d2);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(long j) {
        AudioDeviceModule audioDeviceModule = this.c;
        if (audioDeviceModule != null) {
            TEBundle m = audioDeviceModule.m();
            m.a("adm_audio_record_power_gap_ms", (int) j);
            audioDeviceModule.a(m);
        }
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer.a
    public void a(int i, Exception exc) {
        AudioCapturer.a aVar = this.i;
        if (aVar != null) {
            aVar.a(i, exc);
        }
        AVLog.b(5, l, "onAudioCaptureError,code:" + i + "," + this, exc);
    }

    public d(int i, int i2, int i3, int i4, int i5, int i6, Handler handler, AudioCapturer.a aVar, MediaEngineFactory mediaEngineFactory, int i7, AudioDeviceModule audioDeviceModule) {
        super(i, i2, i3, i4, i5, i6, handler, (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite"), null, i7);
        this.m = false;
        this.n = false;
        this.o = false;
        this.c = audioDeviceModule;
        AVLog.f(l, "Create LiveStreamAudioCaptureFromADM with bgmMode " + i7 + " source " + i2 + " this " + this);
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer
    public void a(final boolean z) {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.2
            @Override // java.lang.Runnable
            public void run() {
                d.this.c.c(z);
                AVLog.f(d.l, "set microphone mute " + z);
            }
        });
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public boolean g() {
        final boolean[] zArr = {false};
        h.a(this.f527g, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.3
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.c != null) {
                    zArr[0] = d.this.c.f();
                }
            }
        });
        return zArr[0];
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int b() {
        return this.c.j() ? 7 : 1;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(int i) {
        AVLog.g(l, "Ignore switch mode(" + i + ") on ADM mode.");
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void c() {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.4
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.m) {
                    return;
                }
                d.this.c.n();
                AVLog.f(d.l, "start recording.");
                d.this.m = true;
            }
        });
    }

    public synchronized void a(final boolean z, final boolean z2) {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z3 = z2;
                if (z3 || z) {
                    if (z3) {
                        d.this.c.c(true);
                    }
                    if (z) {
                        d.this.c.h(d.this.f526f == 4);
                        d.this.c.u();
                    }
                    AVLog.f(d.l, "startOnBackgroundOrMute: paused " + z + ", muted " + z2);
                }
                d.this.c.n();
                AVLog.f(d.l, "start recording.");
                d.this.m = true;
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void d() {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.6
            @Override // java.lang.Runnable
            public void run() {
                if (d.this.n || !d.this.m) {
                    return;
                }
                d.this.n = true;
                AudioDeviceModule audioDeviceModule = d.this.c;
                if (audioDeviceModule != null) {
                    audioDeviceModule.p();
                }
                d.this.m = false;
                AVLog.f(d.l, "stop recording.");
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        String str = l;
        AVLog.f(str, "release this " + this);
        if (this.o) {
            AVLog.d(str, "LiveStreamAudioCapture already released." + this);
            return;
        }
        this.o = true;
        d();
        this.i = null;
        long[] jArr = {-1};
        jArr[0] = h.a(this.f527g, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.d.7
            @Override // java.lang.Runnable
            public void run() {
            }
        }, 3000L);
        g.a(this.j);
        AVLog.f(str, "release this " + this + " done, ret " + jArr[0]);
        super.k();
    }

    @Override // com.ss.avframework.livestreamv2.a.c
    public void a(Buffer buffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("Not should be here.");
    }

    @Override // com.ss.avframework.livestreamv2.a.c, com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        return this.c.m().a("audio_channels");
    }
}
