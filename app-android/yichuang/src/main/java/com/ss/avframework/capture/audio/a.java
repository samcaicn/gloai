package com.ss.avframework.capture.audio;

import android.media.AudioManager;
import android.media.AudioRecord;
import android.os.Build;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.d;
import com.ss.avframework.utils.AVLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: AudioCapturerAudioRecord.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends AudioCapturer {
    private static String b = "AudioCapturerAudioRecord";

    /* renamed from: d, reason: collision with root package name */
    private final int f481d;

    /* renamed from: e, reason: collision with root package name */
    private int f482e;

    /* renamed from: f, reason: collision with root package name */
    private final int f483f;

    /* renamed from: g, reason: collision with root package name */
    private int f484g;
    private AudioRecord i;
    private int j;
    private d k;
    private boolean l;
    private AudioCapturer.a m;
    private int n;
    private List<AudioManager.AudioRecordingCallback> o;

    private int b(int i) {
        return i == 1 ? 16 : 12;
    }

    public a(int i, int i2, int i3, int i4, AudioCapturer.a aVar, int i5) {
        AudioCapturer.a aVar2 = (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite");
        this.n = 0;
        this.o = new ArrayList();
        AVLog.f(b, "Construct audioRecord " + this);
        this.f484g = 0;
        this.f481d = i2;
        this.f482e = i3;
        this.f483f = i4;
        this.j = i;
        this.m = aVar2;
        this.n = i5;
        a(i);
        e();
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void c() {
        int b2 = b(this.f482e);
        int minBufferSize = AudioRecord.getMinBufferSize(this.f481d, b2, 2);
        if (minBufferSize == -1 || minBufferSize == -2) {
            throw new IllegalStateException("AudioRecord.getMinBufferSize failed: " + minBufferSize);
        }
        AVLog.b(b, "AudioRecord.getMinBufferSize: " + minBufferSize);
        int max = Math.max(minBufferSize * 2, this.f482e * (this.f483f / 8) * (this.f481d / 100));
        AVLog.b(b, "bufferSizeInBytes: " + max);
        try {
            AVLog.e(b, "Using audio mode " + this.j + " at AudioRecord " + this);
            AudioRecord audioRecord = new AudioRecord(this.j, this.f481d, b2, 2, max);
            this.i = audioRecord;
            if (audioRecord.getState() != 1) {
                throw new IllegalStateException("Failed to create a new AudioRecord instance");
            }
            j();
        } catch (IllegalArgumentException e2) {
            if (this.f482e != 1) {
                AudioRecord audioRecord2 = this.i;
                if (audioRecord2 != null) {
                    audioRecord2.release();
                }
                this.f482e = 1;
                AVLog.b(b, "AudioRecord trying mono...");
                c();
                return;
            }
            throw new IllegalStateException("AudioRecord ctor error: " + e2.getMessage());
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        return this.f482e;
    }

    private void j() {
        AVLog.b(b, "startRecording");
        try {
            this.i.startRecording();
            if (this.i.getRecordingState() != 3) {
                IllegalStateException illegalStateException = new IllegalStateException("AudioRecord.startRecording failed - incorrect state :" + this.i.getRecordingState());
                AVLog.c(b, illegalStateException.getMessage());
                AVLog.h(b, illegalStateException.getMessage());
                throw illegalStateException;
            }
            d dVar = new d(this.i, this.n);
            this.k = dVar;
            dVar.a(new d.a() { // from class: com.ss.avframework.capture.audio.a.1
                @Override // com.ss.avframework.capture.audio.d.a
                public void a(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
                    if (a.this.l) {
                        return;
                    }
                    a.this.nativeOnData(byteBuffer, i, i2, i3, j);
                }

                @Override // com.ss.avframework.capture.audio.d.a
                public void a(int i, Exception exc) {
                    if (a.this.m != null) {
                        a.this.m.a(i, exc);
                    }
                }
            });
            this.k.a();
            this.f484g = 1;
            AVLog.g(b, "AudioRecord started");
        } catch (IllegalStateException e2) {
            throw new IllegalStateException("AudioRecord.startRecording failed: " + e2.getMessage());
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void d() {
        d dVar = this.k;
        if (dVar != null) {
            dVar.b();
            this.k = null;
        }
        AudioRecord audioRecord = this.i;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
                AVLog.g(b, "AudioRecord stopped");
            } catch (IllegalStateException e2) {
                AVLog.h(b, "AudioRecord.stop() error: " + e2.toString());
            }
            this.i.release();
            this.i = null;
            AVLog.g(b, "AudioRecord released");
        }
        this.m = null;
        this.f484g = 2;
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.f484g;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void e() {
        this.l = true;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void f() {
        this.l = false;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        AVLog.f(b, "Release audioRecord " + this);
        k();
        d();
        super.a();
    }

    private synchronized void k() {
        if (Build.VERSION.SDK_INT >= 29) {
            if (this.o.size() != 0 && this.i != null) {
                Iterator<AudioManager.AudioRecordingCallback> it = this.o.iterator();
                while (it.hasNext()) {
                    this.i.unregisterAudioRecordingCallback((AudioManager.AudioRecordingCallback) ZeusTransformUtils.preCheckCast(it.next(), AudioManager.AudioRecordingCallback.class, "com.byted.broadcast.lite"));
                }
                this.o.clear();
            }
        }
    }
}
