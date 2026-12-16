package com.ss.avframework.capture.audio;

import android.os.Handler;
import android.os.Looper;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.utils.JNINamespace;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class AudioCapturerOpensles extends AudioCapturer {
    private int b;

    /* renamed from: d, reason: collision with root package name */
    private int f477d;

    /* renamed from: e, reason: collision with root package name */
    private AudioCapturer.a f478e;

    /* renamed from: f, reason: collision with root package name */
    private Handler f479f;

    /* renamed from: g, reason: collision with root package name */
    private Runnable f480g;

    private native void nativeCreate(int i, int i2, int i3, int i4);

    private native void nativePause();

    /* JADX INFO: Access modifiers changed from: private */
    public native boolean nativeRecording();

    private native void nativeResume();

    private native int nativeStart();

    private native void nativeStop();

    public AudioCapturerOpensles(int i, int i2, int i3, int i4, AudioCapturer.a aVar) {
        AudioCapturer.a aVar2 = (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite");
        this.f477d = i3;
        this.b = 0;
        this.f478e = aVar2;
        nativeCreate(i, i2, i3, i4);
        a(i);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void c() {
        int nativeStart = nativeStart();
        if (nativeStart != 0) {
            throw new IllegalStateException("Start failure (" + nativeStart + ")");
        }
        this.b = 1;
        if (this.f479f == null) {
            this.f479f = new Handler(Looper.myLooper());
            this.f480g = new Runnable() { // from class: com.ss.avframework.capture.audio.AudioCapturerOpensles.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AudioCapturerOpensles.this.nativeRecording() || AudioCapturerOpensles.this.f478e == null) {
                        return;
                    }
                    AudioCapturerOpensles.this.f478e.a(NetError.ERR_INVALID_REDIRECT, new Exception("OpenSL ES is not recording."));
                }
            };
        }
        Handler handler = this.f479f;
        if (handler != null) {
            handler.postDelayed(this.f480g, 3000L);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void d() {
        if (this.b != 2) {
            e();
            nativeStop();
            this.b = 2;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        d();
        Handler handler = this.f479f;
        if (handler != null) {
            handler.removeCallbacks(this.f480g);
        }
        super.a();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        return this.f477d;
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.b;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void f() {
        nativeResume();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void e() {
        nativePause();
    }
}
