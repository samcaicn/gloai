package com.ss.avframework.livestreamv2.g;

import android.content.Context;
import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.codec.DefaultAudioEncoderFactory;
import com.ss.avframework.codec.DefaultVideoEncoderFactory;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.a.e;
import com.ss.avframework.livestreamv2.g.a;
import com.ss.avframework.livestreamv2.i;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.f;
import com.ss.avframework.utils.g;
import com.ss.avframework.utils.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RecorderManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements d.a, MediaEncodeStream.b, Transport.a, com.ss.avframework.livestreamv2.g.a {
    private boolean A;
    private boolean B;
    private TEBundle C;
    private com.ss.avframework.a.a D;
    private ArrayList<Transport.b> E;
    private int F;
    private int G;
    private long H;
    private long I;
    private long J;
    private long K;
    private d L;
    private com.ss.avframework.livestreamv2.g.b M;
    private List<AudioTrack> N;
    private final int a;
    private final int b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final int f776d;

    /* renamed from: e, reason: collision with root package name */
    private com.ss.avframework.livestreamv2.g.a f777e;

    /* renamed from: f, reason: collision with root package name */
    private MediaEngineFactory f778f;

    /* renamed from: g, reason: collision with root package name */
    private MediaEncodeStream f779g;
    private VideoEncoderFactory h;
    private AudioEncoderFactory i;
    private VideoTrack j;
    private AudioTrack k;
    private Transport l;
    private C0035c m;
    private com.ss.avframework.capture.a.d n;
    private a.C0034a o;
    private com.ss.avframework.opengl.b p;
    private Handler q;
    private f r;
    private a.b s;
    private String t;
    private AtomicInteger u;
    private Intent v;
    private Context w;
    private com.ss.avframework.capture.a.d x;
    private AudioCapturer y;
    private int z;

    @Override // com.ss.avframework.capture.a.d.a
    public void V_() {
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void d() {
    }

    static /* synthetic */ void a(c cVar, String str, a.b bVar, a.C0034a c0034a, int i) {
        cVar.b(str, (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite"), c0034a, i);
    }

    public void a(com.ss.avframework.capture.a.d dVar) {
        this.x = dVar;
    }

    public void a(AudioCapturer audioCapturer) {
        this.y = audioCapturer;
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void a(final int i, final Exception exc) {
        f fVar = this.r;
        if (fVar != null) {
            fVar.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.g.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.u.set(3);
                    c.this.s.a(i, exc);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RecorderManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends Transport {
        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RecorderManager.java */
    /* renamed from: com.ss.avframework.livestreamv2.g.c$c, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class C0035c extends SurfaceTextureHelper {
        @Override // com.ss.avframework.buffer.SurfaceTextureHelper
        public void handlerExit() {
        }

        public C0035c(Handler handler) {
            super(handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RecorderManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class d extends VideoProcessor implements SurfaceTexture.OnFrameAvailableListener {
        private Surface a;
        private SurfaceTexture b;
        private int c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f785d;

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            this.f785d = true;
        }

        @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public synchronized void a() {
            this.a.release();
            this.b.release();
            GLES20.glDeleteTextures(1, new int[]{this.c}, 0);
            super.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: RecorderManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b extends com.ss.avframework.capture.a.c {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ c f782e;

        /* renamed from: f, reason: collision with root package name */
        private long f783f;

        /* renamed from: g, reason: collision with root package name */
        private long f784g;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(com.ss.avframework.livestreamv2.g.c r3, android.content.Intent r4, com.ss.avframework.capture.a.d.a r5) {
            /*
                r2 = this;
                java.lang.Class<com.ss.avframework.capture.a.d$a> r0 = com.ss.avframework.capture.a.d.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.ss.avframework.capture.a.d$a r5 = (com.ss.avframework.capture.a.d.a) r5
                r2.f782e = r3
                r2.<init>(r4, r5)
                r3 = 0
                r2.f783f = r3
                r2.f784g = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.g.c.b.<init>(com.ss.avframework.livestreamv2.g.c, android.content.Intent, com.ss.avframework.capture.a.d$a):void");
        }

        public void c(int i, int i2, int i3) {
            nativeAdaptedOutputFormat(i, i2, i3, false);
        }

        @Override // com.ss.avframework.capture.a.d
        public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            VideoFrame.Buffer buffer2 = (VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite");
            if (this.f784g == 0) {
                this.f784g = j;
            }
            if (this.f783f == 0) {
                this.f783f = TimeUtils.a() / 1000;
                long b = e.b(j);
                if (b > 0) {
                    this.f783f -= b;
                }
            }
            long j2 = this.f783f + (j - this.f784g);
            this.f783f = j2;
            this.f784g = j;
            return super.a(buffer2, i, i2, i3, j2);
        }
    }

    public c(i iVar, MediaEngineFactory mediaEngineFactory) {
        this(iVar, mediaEngineFactory, null);
    }

    public c(i iVar, MediaEngineFactory mediaEngineFactory, com.ss.avframework.livestreamv2.g.a aVar) {
        com.ss.avframework.livestreamv2.g.a aVar2 = (com.ss.avframework.livestreamv2.g.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.ss.avframework.livestreamv2.g.a.class, "com.byted.broadcast.lite");
        this.a = 1;
        this.b = 2;
        this.c = 3;
        this.f776d = 4;
        this.A = false;
        this.B = false;
        this.F = -1;
        this.G = -1;
        this.N = new ArrayList();
        this.f778f = mediaEngineFactory;
        f a2 = g.a("RecorderThread");
        this.r = a2;
        a2.start();
        this.u = new AtomicInteger(2);
        this.E = new ArrayList<>();
        this.M = new com.ss.avframework.livestreamv2.g.b();
        if (iVar != null) {
            a(iVar);
        } else {
            this.o = new a.C0034a();
        }
        this.f777e = aVar2;
    }

    public com.ss.avframework.livestreamv2.g.a c() {
        return this.f777e;
    }

    private void a(i iVar) {
        a.C0034a c0034a = new a.C0034a();
        this.o = c0034a;
        c0034a.f770d = iVar.X();
        this.o.f771e = iVar.ae();
        this.o.c = iVar.W();
        this.o.b = iVar.V();
        this.o.f772f = iVar.ac() == 3;
        this.o.j = iVar.aD();
        this.o.i = iVar.al();
        this.o.h = iVar.ak();
        this.v = iVar.aF();
        this.w = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.A = iVar.ax();
        this.B = iVar.ay();
    }

    public VideoSink e() {
        com.ss.avframework.livestreamv2.g.b bVar = this.M;
        if (bVar != null) {
            return bVar.b();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.g.a
    public void a(String str, a.b bVar, a.C0034a c0034a, int i) {
        a.b bVar2 = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
        if (this.u.get() != 4) {
            this.r.b(new Runnable(this, i, str, bVar2, c0034a) { // from class: com.ss.avframework.livestreamv2.g.c.2
                final /* synthetic */ int a;
                final /* synthetic */ String b;
                final /* synthetic */ a.b c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ a.C0034a f780d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ c f781e;

                {
                    a.b bVar3 = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar2, a.b.class, "com.byted.broadcast.lite");
                    this.f781e = this;
                    this.c = bVar3;
                    this.f780d = c0034a;
                }

                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    if (this.f781e.f777e != null && (i2 = this.a) == 2) {
                        this.f781e.z = i2;
                        this.f781e.f777e.a(this.b, this.c, this.f780d, this.a);
                    } else {
                        c.a(this.f781e, this.b, this.c, this.f780d, this.a);
                    }
                }
            });
        }
    }

    private void b(String str, a.b bVar, a.C0034a c0034a, int i) {
        a.b bVar2 = (a.b) ZeusTransformUtils.wrapperContextForParams(bVar, a.b.class, "com.byted.broadcast.lite");
        if (this.u.get() == 1) {
            bVar2.a(-1, new IllegalStateException("Already start"));
        }
        if (this.u.get() == 3) {
            bVar2.a(-1, new IllegalStateException("Error status call and no stop."));
            return;
        }
        this.s = bVar2;
        if (a(c0034a)) {
            this.t = str;
            this.z = i;
            if (this.o.l) {
                if (Build.VERSION.SDK_INT >= 18) {
                    this.D = new com.ss.avframework.a.c(this.t, 0);
                } else {
                    this.u.set(3);
                    bVar2.a(-6, new UnsupportedOperationException("Not found a valid recorder."));
                    return;
                }
            } else {
                com.ss.avframework.a.b bVar3 = new com.ss.avframework.a.b(this.o.a, this.o.f773g);
                bVar3.a(this);
                TEBundle c = bVar3.c();
                c.w();
                c.a("mp4_video_height", this.o.c);
                c.a("mp4_video_width", this.o.b);
                c.a("mp4_fps", this.o.f771e);
                c.a("mp4_enable_BFrame", false);
                c.a("mp4_file_name", this.t);
                c.w();
                bVar3.a(c);
                this.D = bVar3;
                bVar3.f();
            }
            if (this.D == null) {
                this.u.set(3);
                bVar2.a(-6, new UnsupportedOperationException("Not found MediaRecorder"));
                return;
            }
            if (this.z == 1) {
                i();
            } else {
                g();
            }
            if (this.u.get() != 3) {
                this.u.set(1);
                this.f779g.d();
                this.s.a();
            }
        }
    }

    private void g() {
        boolean z;
        if (this.o.a) {
            if (this.x == null) {
                this.x = this.M;
                z = true;
            } else {
                z = false;
            }
            l();
            if (z) {
                this.M.a(this.o.b, this.o.c, this.o.f771e);
            }
        }
        h();
    }

    private void h() {
        if (this.o.f773g) {
            if (this.y == null) {
                this.u.set(3);
                this.s.a(-4, new Exception("Not found shared audio capture."));
                return;
            }
            k();
        }
        AudioCapturer audioCapturer = this.y;
        if (audioCapturer != null) {
            audioCapturer.f();
        }
        AVLog.f("RecorderManager", "encoderStream cfg:" + this.C.toString());
    }

    private void i() {
        if (this.o.a) {
            b bVar = new b(this, this.v, this);
            if (this.q == null) {
                com.ss.avframework.opengl.b b2 = g.b("RecorderProcessThread");
                this.p = b2;
                b2.start();
                this.q = this.p.e();
            }
            h.a(this.q, new Runnable() { // from class: com.ss.avframework.livestreamv2.g.c.3
                @Override // java.lang.Runnable
                public void run() {
                    c cVar = c.this;
                    cVar.m = new C0035c(cVar.q);
                }
            });
            bVar.a(this.m, this.w);
            bVar.c(this.o.b, this.o.c, this.o.f771e);
            this.n = bVar;
            l();
        }
        h();
        if (this.n == null || this.u.get() == 3) {
            return;
        }
        this.n.a(this.o.b, this.o.c, this.o.f771e);
    }

    private void j() {
        if (this.f779g == null) {
            this.h = new DefaultVideoEncoderFactory();
            this.i = new DefaultAudioEncoderFactory();
            if (ZeusTransformUtils.instanceOf(this.D, Transport.class)) {
                this.l = (Transport) ZeusTransformUtils.preCheckCast(this.D, Transport.class, "com.byted.broadcast.lite");
            } else {
                this.l = new a();
            }
            MediaEncodeStream a2 = this.f778f.a(this.h, this.i, this.l);
            this.f779g = a2;
            a2.a(this);
            this.f779g.e();
        }
    }

    private void k() {
        j();
        this.k = this.f778f.a(this.y);
        if (this.C == null) {
            this.C = this.f779g.g();
        }
        this.C.a("audio_type", "audio/faac");
        this.C.a("audio_sample", this.o.h);
        this.C.a("audio_channels", this.o.i);
        this.C.a("audio_bit_rate", this.o.j);
        this.f779g.a(this.C);
        this.f779g.a(this.k);
        this.f779g.c().a(true);
        this.f779g.b(this.k.b());
        this.f779g.a(this.k.b(), new AudioMixer.AudioMixerDescription());
        Iterator<AudioTrack> it = this.N.iterator();
        while (it.hasNext()) {
            AudioTrack audioTrack = (AudioTrack) ZeusTransformUtils.preCheckCast(it.next(), AudioTrack.class, "com.byted.broadcast.lite");
            this.f779g.a(audioTrack);
            this.f779g.a(audioTrack.b(), new AudioMixer.AudioMixerDescription());
            AVLog.f("RecorderManager", " add audio track to encode stream " + audioTrack.b());
        }
    }

    private void l() {
        j();
        MediaEngineFactory mediaEngineFactory = this.f778f;
        com.ss.avframework.capture.a.d dVar = this.n;
        if (dVar == null) {
            dVar = this.x;
        }
        VideoTrack a2 = mediaEngineFactory.a(dVar);
        this.j = a2;
        d dVar2 = this.L;
        if (dVar2 != null) {
            a2.a(dVar2);
        }
        if (this.C == null) {
            this.C = this.f779g.g();
        }
        this.C.a("video_type", this.A ? "video/avc" : this.B ? "video/bytevc0" : "video/x264");
        this.C.a("video_enable_accelera", this.A);
        this.C.a("video_width", this.o.b);
        this.C.a("video_height", this.o.c);
        this.C.a("video_bitrate", this.o.f770d);
        this.C.a("video_fps", this.o.f771e);
        this.C.a("video_enable_bframe", false);
        this.C.a("configuration_type", 1);
        if (this.o.f772f) {
            this.C.a("video_profileLevel", 3);
        } else {
            this.C.a("video_profileLevel", 1);
        }
        if (this.A) {
            this.C.a("video_profileLevel", 1);
        }
        this.f779g.a(this.C);
        this.f779g.a(this.j);
    }

    private void m() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.f779g;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.e();
        }
        com.ss.avframework.livestreamv2.g.b bVar = this.M;
        if (bVar != null) {
            bVar.c();
        }
        com.ss.avframework.capture.a.d dVar = this.n;
        if (dVar != null) {
            dVar.c();
        }
        MediaEncodeStream mediaEncodeStream2 = this.f779g;
        if (mediaEncodeStream2 != null && (videoTrack = this.j) != null) {
            mediaEncodeStream2.b(videoTrack);
        }
        MediaEncodeStream mediaEncodeStream3 = this.f779g;
        if (mediaEncodeStream3 != null && (audioTrack = this.k) != null) {
            mediaEncodeStream3.b(audioTrack);
            Iterator<AudioTrack> it = this.N.iterator();
            while (it.hasNext()) {
                this.f779g.b((AudioTrack) ZeusTransformUtils.preCheckCast(it.next(), AudioTrack.class, "com.byted.broadcast.lite"));
            }
        }
        MediaEncodeStream mediaEncodeStream4 = this.f779g;
        if (mediaEncodeStream4 != null) {
            mediaEncodeStream4.a();
            this.f779g = null;
        }
        VideoTrack videoTrack2 = this.j;
        if (videoTrack2 != null) {
            videoTrack2.a();
            this.j = null;
        }
        AudioTrack audioTrack2 = this.k;
        if (audioTrack2 != null) {
            audioTrack2.a();
            this.k = null;
        }
        com.ss.avframework.capture.a.d dVar2 = this.n;
        if (dVar2 != null) {
            dVar2.a();
            this.n = null;
        }
        C0035c c0035c = this.m;
        if (c0035c != null) {
            c0035c.dispose();
            this.m = null;
        }
        VideoEncoderFactory videoEncoderFactory = this.h;
        if (videoEncoderFactory != null) {
            videoEncoderFactory.a();
            this.h = null;
        }
        AudioEncoderFactory audioEncoderFactory = this.i;
        if (audioEncoderFactory != null) {
            audioEncoderFactory.a();
            this.i = null;
        }
        Transport transport = this.l;
        if (transport != null) {
            if (!ZeusTransformUtils.instanceOf(transport, com.ss.avframework.a.a.class)) {
                this.l.a();
            }
            this.l = null;
        }
    }

    private int a(int i, int i2) {
        return i2 <= 0 ? i : (((i + i2) - 1) / i2) * i2;
    }

    private boolean a(a.C0034a c0034a) {
        if (c0034a.a && (c0034a.f771e < 1 || c0034a.b < 1 || c0034a.c < 1 || c0034a.f770d < 1)) {
            this.s.a(-2, new IllegalArgumentException("video parameter invalid."));
            return false;
        }
        if (c0034a.f773g && (c0034a.j < 1 || c0034a.h < 1 || c0034a.i < 0)) {
            this.s.a(-3, new IllegalArgumentException("Audio parameter invalid"));
            return false;
        }
        this.o = c0034a;
        if (c0034a.k) {
            a.C0034a c0034a2 = this.o;
            c0034a2.c = a(c0034a2.c, 16);
            a.C0034a c0034a3 = this.o;
            c0034a3.b = a(c0034a3.b, 16);
        }
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.g.a
    public void a() {
        f fVar = this.r;
        if (this.u.get() == 4 || fVar == null) {
            return;
        }
        fVar.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.g.c.4
            @Override // java.lang.Runnable
            public void run() {
                if (c.this.f777e == null || c.this.z != 2) {
                    c.this.n();
                } else {
                    c.this.f777e.a();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        int i;
        m();
        int i2 = this.u.get();
        this.u.set(2);
        com.ss.avframework.a.a aVar = this.D;
        if (aVar != null) {
            i = aVar.W_();
            this.D.a();
            this.D = null;
        } else {
            i = -1;
        }
        this.G = -1;
        this.F = -1;
        this.I = 0L;
        this.H = 0L;
        this.K = 0L;
        this.J = 0L;
        this.E.clear();
        a.b bVar = this.s;
        if (bVar != null) {
            bVar.a((i < 0 || i2 == 3) ? "" : this.t);
        }
    }

    @Override // com.ss.avframework.livestreamv2.g.a
    public a.C0034a b() {
        return this.o.a();
    }

    @Override // com.ss.avframework.livestreamv2.g.a
    public void a(final AudioTrack audioTrack) {
        f fVar = this.r;
        if (fVar != null) {
            h.a(fVar.e(), new Runnable() { // from class: com.ss.avframework.livestreamv2.g.c.5
                @Override // java.lang.Runnable
                public void run() {
                    if (audioTrack != null) {
                        AVLog.f("RecorderManager", "add tract " + audioTrack.b());
                        if (c.this.f779g != null) {
                            c.this.f779g.a(audioTrack);
                        }
                        c.this.N.remove(audioTrack);
                        c.this.N.add(audioTrack);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.g.a
    public void b(final AudioTrack audioTrack) {
        f fVar = this.r;
        if (fVar != null) {
            h.a(fVar.e(), new Runnable() { // from class: com.ss.avframework.livestreamv2.g.c.6
                @Override // java.lang.Runnable
                public void run() {
                    if (audioTrack != null) {
                        AVLog.f("RecorderManager", "remove tract " + audioTrack.b());
                        if (c.this.f779g != null) {
                            c.this.f779g.b(audioTrack);
                        }
                        c.this.N.remove(audioTrack);
                    }
                }
            });
        }
    }

    public synchronized void f() {
        a();
        f fVar = this.r;
        if (fVar != null) {
            g.a(fVar);
            this.r = null;
        }
        this.f778f = null;
        com.ss.avframework.opengl.b bVar = this.p;
        if (bVar != null) {
            g.a(bVar);
            this.p = null;
        }
        com.ss.avframework.livestreamv2.g.b bVar2 = this.M;
        if (bVar2 != null) {
            bVar2.a();
            this.M = null;
        }
        this.w = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
        this.u.set(4);
    }
}
