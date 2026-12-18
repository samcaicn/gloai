package glide.r_.a.k;

import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import glide.r_.a.k.f;
import glide.r_.a.k.j;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ScreenRecorder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class k {
    public long A;
    public long B;
    public MediaCodecInfo[] e;

    /* renamed from: f, reason: collision with root package name */
    public final l f367f;
    public final glide.r_.a.k.d g;
    public VirtualDisplay h;
    public m i;
    public h j;
    public HandlerThread k;
    public e l;
    public MediaMuxer o;
    public d s;
    public String t;
    public int a = 720;
    public int b = 1280;
    public int c = 0;
    public boolean d = true;
    public AtomicBoolean m = new AtomicBoolean(false);
    public AtomicBoolean n = new AtomicBoolean(false);
    public boolean p = false;
    public int q = -1;
    public int r = -1;
    public MediaFormat u = null;
    public MediaFormat v = null;
    public LinkedList<Integer> w = new LinkedList<>();
    public LinkedList<Integer> x = new LinkedList<>();
    public LinkedList<MediaCodec.BufferInfo> y = new LinkedList<>();
    public LinkedList<MediaCodec.BufferInfo> z = new LinkedList<>();

    /* compiled from: ScreenRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements j.a {
        public a() {
        }

        @Override // glide.r_.a.k.j.a
        public void a(MediaCodecInfo[] mediaCodecInfoArr) {
            k.this.e = mediaCodecInfoArr;
        }
    }

    /* compiled from: ScreenRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b extends glide.b {
        public b() {
        }

        @Override // glide.r_.a.k.g.a
        public void a(g gVar, Exception exc) {
            Log.e("ScreenRecorder", "VideoEncoder ran into an error! ", exc);
            Message.obtain(k.this.l, 2, exc).sendToTarget();
        }

        @Override // glide.r_.a.k.f.b
        public void c(f fVar, int i, MediaCodec.BufferInfo bufferInfo) {
            try {
                k.this.v(i, bufferInfo);
            } catch (Exception e) {
                Log.e("ScreenRecorder", "Muxer encountered an error! ", e);
                Message.obtain(k.this.l, 2, e).sendToTarget();
            }
        }

        @Override // glide.r_.a.k.f.b
        public void d(f fVar, MediaFormat mediaFormat) {
            k.this.D(mediaFormat);
            k.this.K();
        }
    }

    /* compiled from: ScreenRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c extends glide.b {
        public c() {
        }

        @Override // glide.r_.a.k.g.a
        public void a(g gVar, Exception exc) {
            Log.e("ScreenRecorder", "MicRecorder ran into an error! ", exc);
            Message.obtain(k.this.l, 2, exc).sendToTarget();
        }

        @Override // glide.r_.a.k.f.b
        public void c(f fVar, int i, MediaCodec.BufferInfo bufferInfo) {
            try {
                k.this.u(i, bufferInfo);
            } catch (Exception e) {
                Log.e("ScreenRecorder", "Muxer encountered an error! ", e);
                Message.obtain(k.this.l, 2, e).sendToTarget();
            }
        }

        @Override // glide.r_.a.k.f.b
        public void d(f fVar, MediaFormat mediaFormat) {
            glide.w_.a.m.a.b("ScreenRecorder", "[" + Thread.currentThread().getId() + "] AudioEncoder returned new format " + mediaFormat);
            k.this.B(mediaFormat);
            k.this.K();
        }
    }

    /* compiled from: ScreenRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface d {
        void a(long j);

        void b(Throwable th);

        void onStart();
    }

    /* compiled from: ScreenRecorder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                try {
                    k.this.z();
                    if (k.this.s != null) {
                        k.this.s.onStart();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    message.obj = e;
                }
            } else if (i != 1 && i != 2) {
                return;
            }
            k.this.L();
            if (message.arg1 != 1) {
                k.this.H();
            }
            if (k.this.s != null) {
                k.this.s.b((Throwable) message.obj);
            }
            k.this.A();
        }
    }

    public k() {
        l o = o();
        this.f367f = o;
        glide.r_.a.k.d m = m();
        this.g = m;
        this.i = new m(o);
        this.j = m != null ? new h(m) : null;
        this.t = n().getAbsolutePath();
        j.c("audio/mp4a-latm", new a());
    }

    public final void A() {
        VirtualDisplay virtualDisplay = this.h;
        if (virtualDisplay != null) {
            virtualDisplay.setSurface(null);
            this.h.release();
            this.h = null;
        }
        this.v = null;
        this.u = null;
        this.r = -1;
        this.q = -1;
        this.p = false;
        HandlerThread handlerThread = this.k;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.k = null;
        }
        m mVar = this.i;
        if (mVar != null) {
            mVar.j();
            this.i = null;
        }
        h hVar = this.j;
        if (hVar != null) {
            hVar.p();
            this.j = null;
        }
        MediaMuxer mediaMuxer = this.o;
        if (mediaMuxer != null) {
            try {
                mediaMuxer.stop();
                this.o.release();
            } catch (Exception unused) {
            }
            this.o = null;
        }
        this.l = null;
    }

    public final void B(MediaFormat mediaFormat) {
        if (this.r >= 0 || this.p) {
            throw new IllegalStateException("output format already changed!");
        }
        glide.w_.a.m.a.f("ScreenRecorder", "Audio output format changed.\n New format: " + mediaFormat.toString());
        this.v = mediaFormat;
    }

    public final void C(MediaCodec.BufferInfo bufferInfo) {
        long j = this.B;
        if (j != 0) {
            bufferInfo.presentationTimeUs -= j;
        } else {
            this.B = bufferInfo.presentationTimeUs;
            bufferInfo.presentationTimeUs = 0L;
        }
    }

    public final void D(MediaFormat mediaFormat) {
        if (this.q >= 0 || this.p) {
            throw new IllegalStateException("output format already changed!");
        }
        glide.w_.a.m.a.f("ScreenRecorder", "Video output format changed.\n New format: " + mediaFormat.toString());
        this.u = mediaFormat;
    }

    public final void E(MediaCodec.BufferInfo bufferInfo) {
        long j = this.A;
        if (j != 0) {
            bufferInfo.presentationTimeUs -= j;
        } else {
            this.A = bufferInfo.presentationTimeUs;
            bufferInfo.presentationTimeUs = 0L;
        }
    }

    public final String F() {
        MediaCodecInfo[] mediaCodecInfoArr = this.e;
        if (mediaCodecInfoArr == null || mediaCodecInfoArr.length <= 0) {
            return "OMX.google.aac.encoder";
        }
        for (MediaCodecInfo mediaCodecInfo : mediaCodecInfoArr) {
            if (mediaCodecInfo != null && mediaCodecInfo.getName().contains("OMX.google.aac.encoder")) {
                return mediaCodecInfo.getName();
            }
        }
        return this.e[0].getName();
    }

    public void G(VirtualDisplay virtualDisplay) {
        this.h = virtualDisplay;
    }

    public final void H() {
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        ByteBuffer allocate = ByteBuffer.allocate(0);
        bufferInfo.set(0, 0, 0L, 4);
        glide.w_.a.m.a.f("ScreenRecorder", "Signal EOS to muxer ");
        int i = this.q;
        if (i != -1) {
            M(i, bufferInfo, allocate);
        }
        int i2 = this.r;
        if (i2 != -1) {
            M(i2, bufferInfo, allocate);
        }
        this.q = -1;
        this.r = -1;
    }

    public final void I(boolean z) {
        this.l.sendMessageAtFrontOfQueue(Message.obtain(this.l, 1, z ? 1 : 0, 0));
    }

    public void J() {
        try {
            if (this.k != null) {
                throw new IllegalStateException();
            }
            HandlerThread handlerThread = new HandlerThread("ScreenRecorder");
            this.k = handlerThread;
            handlerThread.start();
            e eVar = new e(this.k.getLooper());
            this.l = eVar;
            eVar.sendEmptyMessage(0);
        } catch (IllegalStateException e2) {
            e2.printStackTrace();
        }
    }

    public final void K() {
        MediaFormat mediaFormat;
        if (this.p || (mediaFormat = this.u) == null) {
            return;
        }
        if (this.j == null || this.v != null) {
            this.q = this.o.addTrack(mediaFormat);
            this.r = this.j == null ? -1 : this.o.addTrack(this.v);
            this.o.start();
            this.p = true;
            glide.w_.a.m.a.f("ScreenRecorder", "Started media muxer, videoIndex=" + this.q);
            if (this.w.isEmpty() && this.x.isEmpty()) {
                return;
            }
            glide.w_.a.m.a.f("ScreenRecorder", "Mux pending video output buffers...");
            while (true) {
                MediaCodec.BufferInfo poll = this.z.poll();
                if (poll == null) {
                    break;
                } else {
                    v(this.w.poll().intValue(), poll);
                }
            }
            if (this.j != null) {
                while (true) {
                    MediaCodec.BufferInfo poll2 = this.y.poll();
                    if (poll2 == null) {
                        break;
                    } else {
                        u(this.x.poll().intValue(), poll2);
                    }
                }
            }
            glide.w_.a.m.a.f("ScreenRecorder", "Mux pending video output buffers done.");
        }
    }

    public final void L() {
        this.n.set(false);
        this.y.clear();
        this.x.clear();
        this.z.clear();
        this.w.clear();
        try {
            m mVar = this.i;
            if (mVar != null) {
                mVar.m();
            }
        } catch (IllegalStateException unused) {
        }
        try {
            h hVar = this.j;
            if (hVar != null) {
                hVar.s();
            }
        } catch (IllegalStateException unused2) {
        }
    }

    public final void M(int i, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        d dVar;
        if ((bufferInfo.flags & 2) != 0) {
            glide.w_.a.m.a.b("ScreenRecorder", "Ignoring BUFFER_FLAG_CODEC_CONFIG");
            bufferInfo.size = 0;
        }
        boolean z = (bufferInfo.flags & 4) != 0;
        if (bufferInfo.size != 0 || z) {
            if (bufferInfo.presentationTimeUs != 0) {
                if (i == this.q) {
                    E(bufferInfo);
                } else if (i == this.r) {
                    C(bufferInfo);
                }
            }
            if (!z && (dVar = this.s) != null) {
                dVar.a(bufferInfo.presentationTimeUs);
            }
        } else {
            glide.w_.a.m.a.b("ScreenRecorder", "info.size == 0, drop it.");
            byteBuffer = null;
        }
        if (byteBuffer != null) {
            byteBuffer.position(bufferInfo.offset);
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.o.writeSampleData(i, byteBuffer, bufferInfo);
        }
    }

    public final glide.r_.a.k.d m() {
        if (!this.d) {
            return null;
        }
        String F = F();
        glide.w_.a.m.a.b("audioConfig:==", F);
        if (F == null) {
            return null;
        }
        return new glide.r_.a.k.d(F, "audio/mp4a-latm", 80000, 44100, 1, 1);
    }

    public final File n() {
        File file = new File(glide.w_.a.m.e.p());
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return new File(file, "lz_no_save" + System.currentTimeMillis() + ".mp4");
    }

    public final l o() {
        String r = r();
        if (r == null) {
            return null;
        }
        this.a = 720;
        int x = (int) ((glide.w_.a.m.c.x() / (glide.w_.a.m.c.y() * 1.0f)) * 720.0f);
        this.b = x;
        if (x % 2 != 0) {
            this.b = x + 1;
        }
        int[] iArr = {this.b, 720};
        boolean t = t();
        int i = iArr[!t ? 1 : 0];
        int i2 = iArr[t ? 1 : 0];
        this.c = 8000000;
        glide.w_.a.m.a.d("ScreenRecorder", "VideoConfig:width==" + i + "==height==" + i2 + "==bitrate==" + this.c);
        return new l(i, i2, this.c, 0, 40, 1, r, "video/avc", q());
    }

    public String p() {
        return this.t;
    }

    public final MediaCodecInfo.CodecProfileLevel q() {
        return j.f("Default");
    }

    public final String r() {
        return "OMX.google.h264.encoder";
    }

    public l s() {
        return this.f367f;
    }

    public final boolean t() {
        return false;
    }

    public final void u(int i, MediaCodec.BufferInfo bufferInfo) {
        if (!this.n.get()) {
            Log.w("ScreenRecorder", "muxAudio: Already stopped!");
            return;
        }
        if (!this.p || this.r == -1) {
            this.x.add(Integer.valueOf(i));
            this.y.add(bufferInfo);
            return;
        }
        M(this.r, bufferInfo, this.j.n(i));
        this.j.q(i);
        if ((bufferInfo.flags & 4) != 0) {
            glide.w_.a.m.a.b("ScreenRecorder", "Stop encoder and muxer, since the buffer has been marked with EOS");
            this.r = -1;
            I(true);
        }
    }

    public final void v(int i, MediaCodec.BufferInfo bufferInfo) {
        if (!this.n.get()) {
            Log.w("ScreenRecorder", "muxVideo: Already stopped!");
            return;
        }
        if (!this.p || this.q == -1) {
            this.w.add(Integer.valueOf(i));
            this.z.add(bufferInfo);
            return;
        }
        M(this.q, bufferInfo, this.i.f(i));
        this.i.k(i);
        if ((bufferInfo.flags & 4) != 0) {
            glide.w_.a.m.a.b("ScreenRecorder", "Stop encoder and muxer, since the buffer has been marked with EOS");
            this.q = -1;
            I(true);
        }
    }

    public final void w() {
        h hVar = this.j;
        if (hVar == null) {
            return;
        }
        hVar.r(new c());
        hVar.o();
    }

    public final void x() {
        this.i.l(new b());
        this.i.h();
    }

    public final void y() {
        this.m.set(true);
        if (this.n.get()) {
            I(false);
        } else {
            A();
        }
    }

    public final void z() {
        if (this.n.get() || this.m.get()) {
            throw new IllegalStateException();
        }
        if (this.h == null) {
            throw new IllegalStateException("maybe release");
        }
        this.n.set(true);
        try {
            this.o = new MediaMuxer(this.t, 0);
            x();
            w();
            this.h.setSurface(this.i.n());
            glide.w_.a.m.a.b("ScreenRecorder", "set surface to display: " + this.h.getDisplay());
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }
}
