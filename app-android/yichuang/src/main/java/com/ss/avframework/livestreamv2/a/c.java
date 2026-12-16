package com.ss.avframework.livestreamv2.a;

import android.os.Handler;
import android.util.AndroidRuntimeException;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioCapturerOpensles;
import com.ss.avframework.engine.AudioSink;
import com.ss.avframework.engine.AudioSource;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.f;
import com.ss.avframework.utils.g;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* compiled from: LiveStreamAudioCapture.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c extends AudioCapturer implements AudioCapturer.a {
    protected final int b;

    /* renamed from: d, reason: collision with root package name */
    protected final int f524d;

    /* renamed from: e, reason: collision with root package name */
    protected final int f525e;

    /* renamed from: f, reason: collision with root package name */
    protected final int f526f;

    /* renamed from: g, reason: collision with root package name */
    protected Handler f527g;
    protected AudioCapturer.a i;
    protected f j;
    protected int k;
    private int l;
    private AudioCapturer m;
    private AudioTrack n;
    private AudioSink o;
    private MediaEngineFactory p;
    private boolean q;
    private int r;
    private ByteBuffer s;
    private Runnable t;
    private long u;
    private long v;
    private Object w;
    private boolean x;
    private int y;
    private int z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStreamAudioCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends AudioCapturer {

        /* renamed from: d, reason: collision with root package name */
        private int f528d = 0;

        public a(int i, int i2) {
        }

        @Override // com.ss.avframework.capture.audio.AudioCapturer
        public void c() {
            if (this.f528d == 0) {
                c.this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        c.this.l = 6;
                        c.this.m();
                    }
                });
                this.f528d = 1;
            }
        }

        @Override // com.ss.avframework.capture.audio.AudioCapturer
        public void d() {
            if (this.f528d == 1) {
                c.this.f527g.removeCallbacks(c.this.t);
                this.f528d = 0;
            }
        }

        @Override // com.ss.avframework.capture.audio.AudioCapturer
        public int h() {
            return c.this.f524d;
        }

        @Override // com.ss.avframework.engine.a
        public int i() {
            return this.f528d;
        }

        void a(Buffer buffer, int i, int i2, int i3, long j) {
            nativeOnData(buffer, i, i2, i3, j);
        }

        @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public void a() {
            d();
            this.f528d = 2;
        }
    }

    public void b(final int i) {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.1
            @Override // java.lang.Runnable
            public void run() {
                c.this.a(i);
                c cVar = c.this;
                cVar.e(cVar.j());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStreamAudioCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b extends com.ss.avframework.livestreamv2.a.a {
        final /* synthetic */ c b;

        /* renamed from: d, reason: collision with root package name */
        private int f529d;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(com.ss.avframework.livestreamv2.a.c r7, int r8, int r9, int r10, android.os.Handler r11, com.ss.avframework.capture.audio.AudioCapturer.a r12) {
            /*
                r6 = this;
                java.lang.Class<com.ss.avframework.capture.audio.AudioCapturer$a> r0 = com.ss.avframework.capture.audio.AudioCapturer.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
                r5 = r12
                com.ss.avframework.capture.audio.AudioCapturer$a r5 = (com.ss.avframework.capture.audio.AudioCapturer.a) r5
                r6.b = r7
                r0 = r6
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                r7 = 0
                r6.f529d = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.c.b.<init>(com.ss.avframework.livestreamv2.a.c, int, int, int, android.os.Handler, com.ss.avframework.capture.audio.AudioCapturer$a):void");
        }

        @Override // com.ss.avframework.livestreamv2.a.a
        public void a(Buffer buffer, int i, int i2, int i3, long j) {
            this.b.a(buffer, i, i2, i3, j);
        }

        @Override // com.ss.avframework.livestreamv2.a.a, com.ss.avframework.capture.audio.AudioCapturer
        public void c() {
            super.c();
            this.f529d = 1;
        }

        @Override // com.ss.avframework.livestreamv2.a.a, com.ss.avframework.capture.audio.AudioCapturer
        public synchronized void d() {
            super.d();
            this.f529d = 2;
        }

        @Override // com.ss.avframework.livestreamv2.a.a, com.ss.avframework.engine.a
        public int i() {
            return this.f529d;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(double d2) {
        AudioCapturer audioCapturer = this.m;
        if (audioCapturer != null) {
            audioCapturer.a(d2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l() {
        if (this.q && this.f526f == 4) {
            return false;
        }
        return this.a || this.l == 6 || this.q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.r == 5) {
            this.u = TimeUtils.a() / 1000;
        }
        this.v = (System.nanoTime() / 1000) - this.u;
        if (this.s == null) {
            int i = (this.b / 100) * this.f524d * (this.f525e / 8);
            this.s = ByteBuffer.allocateDirect(i);
            for (int i2 = 0; i2 < i; i2++) {
                this.s.put(i2, (byte) 0);
            }
        }
        if (this.t == null) {
            this.t = new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.4
                @Override // java.lang.Runnable
                public void run() {
                    long nanoTime = ((System.nanoTime() / 1000) - c.this.v) - c.this.u;
                    if (nanoTime >= 10000) {
                        AudioCapturer audioCapturer = c.this.m;
                        if (ZeusTransformUtils.instanceOf(audioCapturer, a.class)) {
                            ((a) ZeusTransformUtils.preCheckCast(audioCapturer, a.class, "com.byted.broadcast.lite")).a(c.this.s, c.this.b / 100, c.this.b, c.this.f524d, c.this.u + 10000);
                        } else {
                            c cVar = c.this;
                            cVar.a(cVar.s, c.this.b / 100, c.this.b, c.this.f524d, c.this.u + 10000);
                        }
                        if (nanoTime > 500000) {
                            AVLog.h("LiveStreamAudioCapture", "Audio bgm timestamp exception delta(us) " + nanoTime);
                        }
                        if (c.this.l()) {
                            c.this.f527g.post(c.this.t);
                            return;
                        }
                        return;
                    }
                    long j = 10 - (nanoTime / 1000);
                    if (c.this.l()) {
                        c.this.f527g.postDelayed(c.this.t, j);
                    }
                }
            };
        }
        this.f527g.removeCallbacks(this.t);
        this.f527g.postDelayed(this.t, 10L);
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.a
    public void a(int i, Exception exc) {
        g(2);
        AudioCapturer.a aVar = this.i;
        if (aVar != null) {
            aVar.a(i, exc);
        }
        AVLog.b(5, "LiveStreamAudioCapture", "onAudioCaptureError,code:" + i + "," + this, exc);
    }

    public c(int i, int i2, int i3, int i4, int i5, int i6, Handler handler, AudioCapturer.a aVar, MediaEngineFactory mediaEngineFactory, int i7) {
        AudioCapturer.a aVar2 = (AudioCapturer.a) ZeusTransformUtils.wrapperContextForParams(aVar, AudioCapturer.a.class, "com.byted.broadcast.lite");
        this.k = 0;
        this.w = new Object();
        this.x = false;
        this.b = i4;
        this.f524d = i5;
        this.f525e = i6;
        this.f527g = handler;
        this.l = i2;
        this.z = i3;
        this.r = i2;
        this.y = i2;
        this.i = aVar2;
        this.p = mediaEngineFactory;
        a(i);
        this.f526f = i7;
        if (this.f527g == null) {
            f a2 = g.a("LiveStreamAudioCapture");
            this.j = a2;
            a2.start();
            this.f527g = this.j.e();
        }
    }

    private void c(int i) {
        n();
        if (i == 2) {
            this.m = new AudioCapturerOpensles(b(), this.b, this.f524d, this.f525e, this);
            return;
        }
        if (i == 1) {
            this.m = new com.ss.avframework.capture.audio.a(b(), this.b, this.f524d, this.f525e, this, this.z);
            return;
        }
        if (i == 4) {
            b bVar = new b(this, this.b, this.f524d, this.f525e, this.f527g, this);
            this.m = bVar;
            bVar.a(b());
        } else if (i == 5) {
            this.m = new com.ss.avframework.capture.audio.b(b(), this.c, this.b, this.f524d, this);
        } else if (i == 6) {
            this.m = new a(this.b, this.f524d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i) throws Exception {
        c(i);
        AudioCapturer audioCapturer = this.m;
        if (audioCapturer == null) {
            if (i != 0) {
                throw new Exception("Audio capture create failed");
            }
            return;
        }
        if (this.n == null && !ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.capture.audio.b.class)) {
            this.n = this.p.a(this.m);
        }
        if (this.o == null) {
            this.o = new AudioSink() { // from class: com.ss.avframework.livestreamv2.a.c.5
            };
        }
        AudioTrack audioTrack = this.n;
        if (audioTrack != null) {
            audioTrack.a(this.o);
        }
        this.m.c();
        this.m.f();
        if (this.m.i() != 1) {
            throw new Exception("Audio capture status exception");
        }
        g(this.m.i());
        this.l = i;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void a(final boolean z) {
        this.f527g.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.6
            @Override // java.lang.Runnable
            public void run() {
                if (!c.this.q) {
                    c.this.b(z);
                } else {
                    AVLog.g("LiveStreamAudioCapture", "Could not mute when in background.");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(boolean z) {
        if (this.a == z) {
            AVLog.g("LiveStreamAudioCapture", "Ignore to repeat mute operations (" + z + ")");
            return;
        }
        AudioCapturer audioCapturer = this.m;
        if (audioCapturer == null || ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.livestreamv2.a.a.class)) {
            return;
        }
        String str = "Mute operation (" + this.a + " -> " + z + ") last source " + this.y + " current source " + this.l;
        AVLog.f("LiveStreamAudioCapture", str);
        AVLog.b(4, "LiveStreamAudioCapture", str, null);
        this.a = z;
        if (ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.capture.audio.b.class)) {
            audioCapturer.a(z);
        } else if (z) {
            this.y = this.l;
            e(6);
        } else {
            e(this.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        AudioCapturer audioCapturer = this.m;
        if (audioCapturer != null) {
            audioCapturer.a((AudioSource.a) null);
            this.m.e();
            this.m.d();
            this.m.a();
            this.m = null;
        }
        AudioTrack audioTrack = this.n;
        if (audioTrack != null) {
            audioTrack.b(this.o);
            this.n.a();
            this.n = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(int i) {
        String str;
        AudioCapturer audioCapturer;
        AudioCapturer audioCapturer2;
        StringBuilder sb = new StringBuilder();
        sb.append("switch audio source current source ");
        sb.append(this.l);
        sb.append(" target source ");
        sb.append(i);
        sb.append(" audioSourceMode ");
        sb.append(b());
        sb.append(" is bgm ");
        sb.append(this.q);
        sb.append(" status ");
        sb.append(i());
        sb.append(" mAudioCapture ");
        if (this.m != null) {
            str = this.m + " mode " + this.m.b();
        } else {
            str = "null";
        }
        sb.append(str);
        AVLog.f("LiveStreamAudioCapture", sb.toString());
        if (i() != 1 && !this.x) {
            this.i.a(-304, new Exception("on live audio capture status exception call."));
            return;
        }
        if (!this.x && this.l == i && ((audioCapturer2 = this.m) == null || audioCapturer2.b() == b())) {
            return;
        }
        if (this.l == i && (audioCapturer = this.m) != null && ZeusTransformUtils.instanceOf(audioCapturer, com.ss.avframework.capture.audio.b.class) && this.m.b() != b()) {
            this.c.e(b() == 7);
            this.m.a(b());
            return;
        }
        n();
        try {
            d(i);
        } catch (Exception e2) {
            if (!this.x) {
                f(i);
            } else {
                this.i.a(-305, e2);
                g(2);
                return;
            }
        }
        g(1);
    }

    private void f(final int i) {
        this.x = true;
        AVLog.f("LiveStreamAudioCapture", "Try open AudioCapture and source " + this.l + " VS " + i + " mode " + b());
        this.f527g.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.7
            @Override // java.lang.Runnable
            public void run() {
                c.this.e(i);
                AVLog.f("LiveStreamAudioCapture", "Try open AudioCapture done and source " + c.this.l + " VS " + i + " mode " + c.this.b());
                c.this.x = false;
            }
        }, 200L);
    }

    public int j() {
        return this.l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(int i) {
        this.k = i;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void c() {
        final Exception[] excArr = new Exception[1];
        h.a(this.f527g, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.8
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.i() == 1) {
                    return;
                }
                if (c.this.m != null) {
                    c.this.i.a(-307, new Exception("on live audio capture status exception call."));
                    return;
                }
                try {
                    c cVar = c.this;
                    cVar.d(cVar.l);
                } catch (Exception e2) {
                    excArr[0] = e2;
                    e2.printStackTrace();
                }
            }
        });
        if (excArr[0] != null) {
            throw new IllegalStateException(excArr[0].getCause());
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public synchronized void d() {
        h.a(this.f527g, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.n();
                c.this.g(2);
            }
        });
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.k;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        AVLog.g("LiveStreamAudioCapture", "Release at LiveStreamAudioCapture ...");
        d();
        h.a(this.f527g, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.c.3
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.o != null) {
                    c.this.o.a();
                    c.this.o = null;
                }
                if (c.this.f527g != null) {
                    c.this.f527g.removeCallbacks(c.this.t);
                }
                if (c.this.j != null) {
                    g.a(c.this.j);
                    c.this.j = null;
                }
            }
        });
        synchronized (this.w) {
            super.a();
        }
        AVLog.e("LiveStreamAudioCapture", "Release at LiveStreamAudioCapture done");
    }

    public void k() {
        super.a();
    }

    public void a(Buffer buffer, int i, int i2, int i3, long j) {
        synchronized (this.w) {
            if (!buffer.isDirect()) {
                throw new AndroidRuntimeException("A direct ByteBuffer is needed.");
            }
            nativeOnData(buffer, i, i2, i3, j);
            this.u = j;
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int h() {
        AudioCapturer audioCapturer = this.m;
        if (audioCapturer != null) {
            return audioCapturer.h();
        }
        return this.f524d;
    }
}
