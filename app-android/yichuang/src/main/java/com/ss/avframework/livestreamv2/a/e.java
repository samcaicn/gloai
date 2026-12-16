package com.ss.avframework.livestreamv2.a;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.capture.audio.d;
import com.ss.avframework.livestreamv2.k.a;
import com.ss.avframework.livestreamv2.q;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.h;
import com.ss.texturerender.TextureRenderKeys;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* compiled from: LiveStreamVideoCapture.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e extends com.ss.avframework.capture.a.d implements d.a, com.ss.avframework.livestreamv2.b.a {
    private int A;
    private i B;
    private boolean C;
    private int D;
    private JSONObject E;
    private long F;
    private int G;
    private boolean H;
    private boolean I;
    private int J;
    private int K;
    private int L;
    private Bundle M;
    private InterfaceC0025e a;
    private final a b;
    private com.ss.avframework.opengl.b c;

    /* renamed from: d, reason: collision with root package name */
    private int f530d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f531e;

    /* renamed from: f, reason: collision with root package name */
    private int f532f;

    /* renamed from: g, reason: collision with root package name */
    private int f533g;
    private int i;
    private int j;
    private final Object k;
    private Intent l;
    private int m;
    private int n;
    private GlRenderDrawer o;
    private com.ss.avframework.buffer.a p;
    private boolean q;
    private Runnable r;
    private com.ss.avframework.capture.a.d s;
    private SurfaceTextureHelper t;
    private h.d u;
    private Context v;
    private Bundle w;
    private long x;
    private boolean y;
    private boolean z;

    /* compiled from: LiveStreamVideoCapture.java */
    /* renamed from: com.ss.avframework.livestreamv2.a.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0025e {
        void M();

        void N();

        void b(int i, Exception exc);
    }

    public com.ss.avframework.livestreamv2.b.a g() {
        return this;
    }

    static /* synthetic */ InterfaceC0025e a(e eVar, InterfaceC0025e interfaceC0025e) {
        InterfaceC0025e interfaceC0025e2 = (InterfaceC0025e) ZeusTransformUtils.wrapperContextForParams(interfaceC0025e, InterfaceC0025e.class, "com.byted.broadcast.lite");
        eVar.a = interfaceC0025e2;
        return interfaceC0025e2;
    }

    @Override // com.ss.avframework.livestreamv2.b.a
    public float j() {
        com.ss.avframework.capture.a.d dVar = this.s;
        if (dVar != null) {
            return dVar.e();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.livestreamv2.b.a
    public JSONObject k() {
        com.ss.avframework.livestreamv2.a.b m = m();
        if (m != null) {
            return m.k();
        }
        return null;
    }

    public void a(d.a aVar, int i2) {
        this.f531e.post(new Runnable(this, (d.a) ZeusTransformUtils.wrapperContextForParams(aVar, d.a.class, "com.byted.broadcast.lite"), i2) { // from class: com.ss.avframework.livestreamv2.a.e.1
            final /* synthetic */ d.a a;
            final /* synthetic */ int b;
            final /* synthetic */ e c;

            {
                d.a aVar2 = (d.a) ZeusTransformUtils.wrapperContextForParams(r4, d.a.class, "com.byted.broadcast.lite");
                this.c = this;
                this.a = aVar2;
                this.b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ZeusTransformUtils.instanceOf(this.c.s, com.ss.avframework.capture.a.b.class)) {
                    ((com.ss.avframework.capture.a.b) ZeusTransformUtils.preCheckCast(this.c.s, com.ss.avframework.capture.a.b.class, "com.byted.broadcast.lite")).a(this.a);
                } else if (this.b > 0) {
                    AVLog.h("LiveStreamVideoCapture", "Can not registerScreenAudioPlayBack when not screen capture");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (ZeusTransformUtils.instanceOf(message.obj, b.class)) {
                b bVar = (b) ZeusTransformUtils.preCheckCast(message.obj, b.class, "com.byted.broadcast.lite");
                e.this.l = bVar.a;
                com.ss.avframework.livestreamv2.k.a.a().a(0, bVar.b);
            }
            if (message.what == 10001) {
                boolean z = message.arg1 != 0;
                e.this.F = 0L;
                if (!z) {
                    e.this.b(4);
                    if (e.this.m != 4) {
                        e.this.F = (System.nanoTime() / 1000) - e.this.x;
                        e.this.f531e.post(e.this.r);
                    }
                } else {
                    e.this.f531e.removeCallbacks(e.this.r);
                    if (e.this.A != 0) {
                        e eVar = e.this;
                        eVar.b(eVar.A);
                    }
                }
            }
            com.ss.avframework.livestreamv2.k.a.a().a(0);
        }
    }

    private com.ss.avframework.livestreamv2.a.b m() {
        com.ss.avframework.capture.a.d dVar = this.s;
        if (dVar == null || !ZeusTransformUtils.instanceOf(dVar, com.ss.avframework.livestreamv2.a.b.class)) {
            return null;
        }
        return (com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast(dVar, com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite");
    }

    public int f() {
        com.ss.avframework.livestreamv2.a.b m = m();
        if (m != null) {
            return m.l();
        }
        return this.i;
    }

    private void a(int i2, int i3) {
        com.ss.avframework.livestreamv2.a.b m = m();
        if (m != null) {
            m.a(i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class h extends SurfaceTextureHelper {
        @Override // com.ss.avframework.buffer.SurfaceTextureHelper
        public void handlerExit() {
        }

        public h(Handler handler) {
            super(handler);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class i implements Runnable {
        public int a = 0;
        public Intent b;
        public a.C0038a c;

        public i() {
        }

        public void a(int i, Intent intent) {
            this.a = i;
            this.b = intent;
            this.c = com.ss.avframework.livestreamv2.k.a.a().a(0);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ss.avframework.livestreamv2.k.a.a().a(0, this.c);
            e.this.l = this.b;
            e.this.A = this.a;
            e.this.b(this.a);
            com.ss.avframework.livestreamv2.k.a.a().a(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class c extends com.ss.avframework.livestreamv2.a.b {
        final /* synthetic */ e n;
        private long o;
        private long p;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(com.ss.avframework.livestreamv2.a.e r10, android.os.Handler r11, boolean r12, com.ss.avframework.capture.a.d.a r13, int r14, android.os.Bundle r15) {
            /*
                r9 = this;
                java.lang.Class<com.ss.avframework.capture.a.d$a> r0 = com.ss.avframework.capture.a.d.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r13 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r13, r0, r1)
                r5 = r13
                com.ss.avframework.capture.a.d$a r5 = (com.ss.avframework.capture.a.d.a) r5
                r9.n = r10
                android.content.Context r10 = com.ss.avframework.livestreamv2.a.e.g(r10)
                android.content.Context r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r10, r1)
                java.lang.Class<android.content.Context> r13 = android.content.Context.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r10, r13, r1)
                r6 = r10
                android.content.Context r6 = (android.content.Context) r6
                r2 = r9
                r3 = r11
                r4 = r12
                r7 = r14
                r8 = r15
                r2.<init>(r3, r4, r5, r6, r7, r8)
                r10 = 0
                r9.o = r10
                r9.p = r10
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.e.c.<init>(com.ss.avframework.livestreamv2.a.e, android.os.Handler, boolean, com.ss.avframework.capture.a.d$a, int, android.os.Bundle):void");
        }

        @Override // com.ss.avframework.livestreamv2.a.b, com.ss.avframework.capture.a.d
        public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            VideoFrame.Buffer buffer2 = (VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite");
            if (this.o == 0) {
                this.o = j;
            }
            if (this.p == 0) {
                this.p = TimeUtils.a() / 1000;
                long b = e.b(j);
                if (b > 0) {
                    this.p -= b;
                }
            }
            long j2 = this.p + (j - this.o);
            this.p = j2;
            this.o = j;
            return this.n.a(buffer2, i, i2, i3, j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class g extends com.ss.avframework.capture.a.b {

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f538e;

        /* renamed from: f, reason: collision with root package name */
        private long f539f;

        /* renamed from: g, reason: collision with root package name */
        private long f540g;
        private q i;
        private float[] j;

        private void a(int i, int i2, int i3, int i4) {
        }

        void a(JSONObject jSONObject) {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        g(com.ss.avframework.livestreamv2.a.e r3, android.content.Intent r4, com.ss.avframework.capture.a.d.a r5) {
            /*
                r2 = this;
                java.lang.Class<com.ss.avframework.capture.a.d$a> r0 = com.ss.avframework.capture.a.d.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.ss.avframework.capture.a.d$a r5 = (com.ss.avframework.capture.a.d.a) r5
                r2.f538e = r3
                r2.<init>(r4, r5)
                r3 = 0
                r2.f539f = r3
                r2.f540g = r3
                com.ss.avframework.livestreamv2.q r3 = new com.ss.avframework.livestreamv2.q
                r4 = 1000(0x3e8, float:1.401E-42)
                r3.<init>(r4)
                r2.i = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.e.g.<init>(com.ss.avframework.livestreamv2.a.e, android.content.Intent, com.ss.avframework.capture.a.d$a):void");
        }

        @Override // com.ss.avframework.capture.a.d
        public float e() {
            q qVar = this.i;
            if (qVar != null) {
                return qVar.b();
            }
            return 0.0f;
        }

        @Override // com.ss.avframework.capture.a.d
        public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            VideoFrame.Buffer buffer2 = (VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite");
            VideoFrame.b bVar = (VideoFrame.b) ZeusTransformUtils.preCheckCast(buffer2, VideoFrame.b.class, "com.byted.broadcast.lite");
            a(bVar.c(), bVar.a(), bVar.b(), this.f538e.i);
            if (this.f539f == 0) {
                this.f539f = j;
            }
            if (this.f540g == 0) {
                this.f540g = TimeUtils.a() / 1000;
                long b = e.b(j);
                if (b > 0) {
                    this.f540g -= b;
                }
            }
            q qVar = this.i;
            if (qVar != null) {
                qVar.a();
            }
            long j2 = this.f540g + (j - this.f539f);
            this.f540g = j2;
            this.f539f = j;
            return this.f538e.a(buffer2, i, i2, i3, j2);
        }

        public boolean a(final GlRenderDrawer glRenderDrawer, final com.ss.avframework.buffer.a aVar) {
            if (glRenderDrawer == null || aVar == null) {
                return false;
            }
            com.ss.avframework.utils.h.a(this.f538e.f531e, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.g.1
                @Override // java.lang.Runnable
                public void run() {
                    SurfaceTextureHelper surfaceTextureHelper = g.this.c;
                    if (surfaceTextureHelper == null) {
                        return;
                    }
                    if (g.this.j == null) {
                        g.this.j = new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f};
                    }
                    aVar.a(g.this.a, g.this.b);
                    GLES20.glBindFramebuffer(36160, aVar.c());
                    glRenderDrawer.b(surfaceTextureHelper.getTextureId(), null, g.this.j, 0, 0, g.this.a, g.this.b);
                    if (GLThreadManager.e()) {
                        GLES20.glFinish();
                    } else {
                        GLES20.glFlush();
                    }
                    GlUtil.a("copy screen frame failed with background.");
                    GLES20.glBindFramebuffer(36160, 0);
                }
            });
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class f extends com.ss.avframework.capture.a.a {
        final /* synthetic */ e i;
        private Runnable j;
        private long k;
        private int l;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        f(com.ss.avframework.livestreamv2.a.e r3, com.ss.avframework.capture.a.d.a r4, android.os.Handler r5) {
            /*
                r2 = this;
                java.lang.Class<com.ss.avframework.capture.a.d$a> r0 = com.ss.avframework.capture.a.d.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.ss.avframework.capture.a.d$a r4 = (com.ss.avframework.capture.a.d.a) r4
                r2.i = r3
                r2.<init>(r4, r5)
                r4 = 30
                r2.l = r4
                com.ss.avframework.livestreamv2.a.e.i(r3)
                int r3 = r2.l
                r4 = 1000(0x3e8, float:1.401E-42)
                int r4 = r4 / r3
                long r3 = (long) r4
                r2.k = r3
                com.ss.avframework.livestreamv2.a.-$$Lambda$e$f$F53JWYe8anOe2Mk9ZVs46Ib7t8M r3 = new com.ss.avframework.livestreamv2.a.-$$Lambda$e$f$F53JWYe8anOe2Mk9ZVs46Ib7t8M
                r3.<init>()
                r2.j = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.e.f.<init>(com.ss.avframework.livestreamv2.a.e, com.ss.avframework.capture.a.d$a, android.os.Handler):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            synchronized (this.i.k) {
                this.i.f531e.removeCallbacks(this.j);
                if (this.i.q && i() == 1) {
                    long a = TimeUtils.a() / 1000;
                    long j = (a - this.i.x) / 1000;
                    long j2 = this.k;
                    if (j < j2) {
                        this.i.f531e.postDelayed(this.j, j2 - j);
                        return;
                    }
                    a(this.i.n, false, this.i.C ? this.i.K : this.i.f532f, this.i.C ? this.i.L : this.i.f533g, 0, null, a, null, TimeUtils.b());
                    this.i.f531e.post(this.j);
                }
            }
        }

        @Override // com.ss.avframework.capture.a.d
        public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            return this.i.a((VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite"), i, i2, i3, j);
        }

        @Override // com.ss.avframework.capture.a.a, com.ss.avframework.capture.a.d
        public void a(int i, int i2, int i3) {
            super.a(i, i2, i3);
            this.i.f532f = i;
            this.i.f533g = i2;
            this.c = i3;
            this.l = i3;
            this.k = 1000 / i3;
            this.i.f531e.post(this.j);
            AVLog.f("LiveStreamVideoCapture", "RadioModeVideoCapture started: width:" + i + " height" + i2 + " fps:" + i3);
        }

        @Override // com.ss.avframework.capture.a.a, com.ss.avframework.capture.a.d
        public void c() {
            super.c();
            this.i.f531e.removeCallbacks(this.j);
            AVLog.f("LiveStreamVideoCapture", "RadioModeVideoCapture stopped");
        }

        @Override // com.ss.avframework.capture.a.d
        public float e() {
            return this.l;
        }

        public boolean a(final GlRenderDrawer glRenderDrawer, final com.ss.avframework.buffer.a aVar) {
            if (glRenderDrawer == null || aVar == null) {
                return true;
            }
            com.ss.avframework.utils.h.a(this.i.f531e, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.f.1
                @Override // java.lang.Runnable
                public void run() {
                    aVar.a(f.this.i.f532f, f.this.i.f533g);
                    GLES20.glBindFramebuffer(36160, aVar.c());
                    glRenderDrawer.a(f.this.i.n, null, null, 0, 0, f.this.i.f532f, f.this.i.f533g);
                    if (GLThreadManager.e()) {
                        GLES20.glFinish();
                    } else {
                        GLES20.glFlush();
                    }
                    GlUtil.a();
                    GlUtil.a("copy radio frame failed with background.");
                    GLES20.glBindFramebuffer(36160, 0);
                }
            });
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class d extends com.ss.avframework.capture.a.a {
        float[] i;
        final /* synthetic */ e j;
        private int k;
        private q l;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public d(com.ss.avframework.livestreamv2.a.e r3, com.ss.avframework.capture.a.d.a r4, android.os.Handler r5, boolean r6) {
            /*
                r2 = this;
                java.lang.Class<com.ss.avframework.capture.a.d$a> r0 = com.ss.avframework.capture.a.d.a.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.ss.avframework.capture.a.d$a r4 = (com.ss.avframework.capture.a.d.a) r4
                r2.j = r3
                r2.<init>(r4, r5)
                r3 = 0
                r2.k = r3
                r3 = r6 ^ 1
                r2.a(r3)
                com.ss.avframework.livestreamv2.q r3 = new com.ss.avframework.livestreamv2.q
                r4 = 1000(0x3e8, float:1.401E-42)
                r3.<init>(r4)
                r2.l = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.e.d.<init>(com.ss.avframework.livestreamv2.a.e, com.ss.avframework.capture.a.d$a, android.os.Handler, boolean):void");
        }

        @Override // com.ss.avframework.capture.a.a
        public int a(final int i, final boolean z, final int i2, final int i3, int i4, float[] fArr, final long j, final Bundle bundle, long j2) {
            final int[] iArr = {-1};
            this.l.a();
            if ((!this.f455e && b()) || this.f454d != 1 || this.j.j != 1) {
                AVLog.a(5, "LiveStreamVideoCapture", "drop frame: mBufferAlreadyReturn " + this.f455e + ", mStatus " + this.f454d + ", LiveStreamVideoCapture.this.mStatus " + this.j.j, null, "ExternWrapper.pushVideoFrame1", 10000);
                return iArr[0];
            }
            a("ExternWrapper push texture");
            this.k = i4;
            this.i = fArr;
            com.ss.avframework.utils.h.a(this.j.f531e, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.d.1
                @Override // java.lang.Runnable
                public void run() {
                    if (d.this.j.p != null && d.this.j.o != null) {
                        if (d.this.j.p.b() != i3 || d.this.j.p.a() != i2) {
                            try {
                                d.this.j.p.a(i2, i3);
                            } catch (Exception e2) {
                                AVLog.a(6, "LiveStreamVideoCapture", "drop frame: textureFrameBuffer setSize failed (" + e2.getMessage() + ") w " + i2 + " h " + i3, null, "ExternWrapper.pushVideoFrame3", 10000);
                                InterfaceC0025e interfaceC0025e = d.this.j.a;
                                if (interfaceC0025e != null) {
                                    interfaceC0025e.b(NetError.ERR_CERT_COMMON_NAME_INVALID, e2);
                                    return;
                                }
                                return;
                            }
                        }
                        GLES20.glBindFramebuffer(36160, d.this.j.p.c());
                        try {
                            GlUtil.a("bindFrameBuffer failed");
                            if (i <= 0) {
                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                                GLES20.glClear(16384);
                            } else if (z) {
                                d.this.j.o.b(i, null, null, 0, 0, i2, i3);
                            } else {
                                d.this.j.o.a(i, null, null, 0, 0, i2, i3);
                            }
                            GLES20.glFlush();
                            GLES20.glBindFramebuffer(36160, 0);
                            try {
                                GlUtil.a("drawer is error.");
                                int[] iArr2 = iArr;
                                d dVar = d.this;
                                iArr2[0] = d.super.a(dVar.j.p.d(), false, i2, i3, d.this.k, d.this.i, j, bundle, TimeUtils.b());
                                return;
                            } catch (Throwable unused) {
                                AVLog.a(6, "LiveStreamVideoCapture", "drop frame: Drawer is error with ignore frame timestamp " + j, null, "ExternWrapper.pushVideoFrame5", 10000);
                                return;
                            }
                        } catch (Throwable unused2) {
                            AVLog.a(6, "LiveStreamVideoCapture", "drop frame: bindFrameBuffer faild (tex:" + d.this.j.p.d() + " fb:" + d.this.j.p.c() + " w:" + i2 + " h:" + i3, null, "ExternWrapper.pushVideoFrame4", 10000);
                            return;
                        }
                    }
                    AVLog.a(5, "LiveStreamVideoCapture", "drop frame: mTextureFrameBuffer " + d.this.j.p + ", mDrawer " + d.this.j.o, null, "ExternWrapper.pushVideoFrame2", 10000);
                }
            });
            return iArr[0];
        }

        @Override // com.ss.avframework.capture.a.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
        public synchronized void a() {
            if (!this.f455e) {
                this.j.f531e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.d.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AVLog.g("LiveStreamVideoCapture", "Release texture on new post.");
                        GLES20.glFinish();
                    }
                });
            } else {
                GLES20.glFinish();
            }
            super.a();
        }

        @Override // com.ss.avframework.capture.a.d
        public int a(VideoFrame.Buffer buffer, int i, int i2, int i3, long j) {
            return this.j.a((VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite"), i, i2, i3, j);
        }

        public int b(long j) {
            com.ss.avframework.buffer.a aVar = this.j.p;
            if (aVar == null) {
                return -1;
            }
            int a = aVar.a();
            int b = aVar.b();
            if (a < 1 || b < 1 || !this.f455e) {
                AVLog.c("LiveStreamVideoCapture", this.f455e ? "never push any frame." : "current texture not return.");
                return -1;
            }
            return super.a(aVar.d(), false, aVar.a(), aVar.b(), this.k, this.i, j, null, TimeUtils.b());
        }

        @Override // com.ss.avframework.capture.a.d
        public float e() {
            return this.l.b();
        }
    }

    public void a(int i2, Intent intent) {
        this.f531e.removeCallbacks(this.B);
        this.B.a(i2, intent);
        this.f531e.post(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        if (i2 == this.f530d && this.s != null) {
            AVLog.g("LiveStreamVideoCapture", "Ignore switching to video capture device " + i2 + " which is the same with previous.");
            return;
        }
        this.f530d = i2;
        if (i2 == 0 || this.j == 1) {
            if (i2 == 1 || i2 == 2) {
                a(2 == i2);
                return;
            }
            if (i2 == 3) {
                p();
                return;
            }
            if (i2 == 4) {
                q();
            } else if (i2 == 5) {
                r();
            } else {
                n();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        com.ss.avframework.capture.a.d dVar = this.s;
        if (dVar != null) {
            dVar.c();
            this.s.a();
            this.s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.n == 0) {
            int a2 = GlUtil.a(3553);
            this.n = a2;
            GLES20.glBindTexture(3553, a2);
            Bitmap createBitmap = Bitmap.createBitmap(this.f532f, this.f533g, Bitmap.Config.ARGB_8888);
            GLUtils.texImage2D(3553, 0, createBitmap, 0);
            GLES20.glBindTexture(3553, 0);
            createBitmap.recycle();
            GlUtil.a();
        }
    }

    private void p() {
        n();
        g gVar = new g(this, this.l, this);
        SurfaceTextureHelper surfaceTextureHelper = this.t;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
            this.t = null;
        }
        h hVar = new h(this.f531e);
        this.t = hVar;
        gVar.a(hVar, this.v);
        this.s = gVar;
        ((g) ZeusTransformUtils.preCheckCast(gVar, g.class, "com.byted.broadcast.lite")).a(this.E);
        this.s.a(this.f532f, this.f533g, this.i);
    }

    private void a(boolean z) {
        com.ss.avframework.capture.a.d dVar = this.s;
        if (dVar != null && ZeusTransformUtils.instanceOf(dVar, com.ss.avframework.livestreamv2.a.b.class) && ((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast(this.s, com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite")).g() == z) {
            return;
        }
        boolean z2 = this.w.getBoolean("useCamera2API");
        com.ss.avframework.capture.a.d dVar2 = this.s;
        if (dVar2 != null && ZeusTransformUtils.instanceOf(dVar2, com.ss.avframework.livestreamv2.a.b.class) && this.H && !z2) {
            ((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast(this.s, com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite"), com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite")).f();
            return;
        }
        n();
        if (this.J == 0) {
            com.ss.avframework.utils.h.a(this.f531e, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.2
                @Override // java.lang.Runnable
                public void run() {
                    e.this.J = GlUtil.a(36197);
                }
            });
        }
        c cVar = new c(this, this.f531e, !z, this, this.J, this.w);
        Bundle bundle = this.M;
        if (bundle != null) {
            cVar.a(true, bundle);
        }
        cVar.a(this.E);
        cVar.a(this.K, this.L);
        this.s = cVar;
        s();
        this.s.a(this.f532f, this.f533g, this.i);
    }

    private void q() {
        n();
        this.s = new d(this, this, this.f531e, this.I);
        s();
        this.s.a(this.f532f, this.f533g, this.i);
    }

    private void r() {
        n();
        this.s = new f(this, this, this.f531e);
        s();
        this.s.a(this.f532f, this.f533g, this.i);
    }

    public void a(int i2) {
        this.m = i2;
    }

    public int h() {
        return this.m;
    }

    public int a(ByteBuffer byteBuffer, int i2, int i3, int i4, long j) {
        com.ss.avframework.capture.a.d dVar;
        if ((this.m == 1 || this.q) && (dVar = this.s) != null && ZeusTransformUtils.instanceOf(dVar, d.class)) {
            return ((d) ZeusTransformUtils.preCheckCast(this.s, d.class, "com.byted.broadcast.lite")).a(byteBuffer, i2, i3, i4, TimeUtils.a() / 1000, TimeUtils.b());
        }
        return -1;
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void V_() {
        InterfaceC0025e interfaceC0025e = this.a;
        if (interfaceC0025e != null) {
            interfaceC0025e.M();
        }
        AVLog.b(5, "LiveStreamVideoCapture", "onVideoCaptureStarted,device:" + this.f530d, null);
        AVLog.g("LiveStreamVideoCapture", "onVideoCaptureStarted, device:" + this.f530d + ", status:" + this.j);
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void d() {
        InterfaceC0025e interfaceC0025e = this.a;
        if (interfaceC0025e != null) {
            interfaceC0025e.N();
        }
        AVLog.b(5, "LiveStreamVideoCapture", "onVideoCaptureStopped,device:" + this.f530d, null);
        AVLog.g("LiveStreamVideoCapture", "onVideoCaptureStopped,device:" + this.f530d + ", status:" + this.j);
    }

    @Override // com.ss.avframework.capture.a.d.a
    public void a(int i2, Exception exc) {
        InterfaceC0025e interfaceC0025e = this.a;
        if (interfaceC0025e != null) {
            interfaceC0025e.b(i2, exc);
        }
        AVLog.b(5, "LiveStreamVideoCapture", "onVideoCaptureError,code:" + i2 + ",device:" + this.f530d, exc);
        AVLog.g("LiveStreamVideoCapture", "onVideoCaptureError,code:" + i2 + ",device:" + this.f530d + ", status:" + this.j);
    }

    public e(int i2, Handler handler, InterfaceC0025e interfaceC0025e, com.ss.avframework.livestreamv2.i iVar) {
        this(i2, handler, (InterfaceC0025e) ZeusTransformUtils.wrapperContextForParams(interfaceC0025e, InterfaceC0025e.class, "com.byted.broadcast.lite"), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.H = iVar.bd();
        this.I = iVar.aS();
        this.C = iVar.A().aB;
        this.w.putBoolean("useCamera2API", iVar.l());
        this.w.putInt("cameraType", iVar.m());
        this.w.putBoolean("enableCameraStabilization", iVar.be());
        this.w.putInt("camera_open_retry_cnt", iVar.bf());
        this.w.putInt("camera_retry_start_preview_cnt", iVar.bg());
        this.w.putInt("destFps", iVar.bh() ? iVar.ae() : 0);
        this.w.putBoolean("enableWideFov", iVar.bi());
        this.w.putBoolean("enableFallback", iVar.bj());
        this.w.putInt("cameraFaceAEStrategy", iVar.bk());
        this.w.putBoolean("enableWideAngle", iVar.bl());
        this.w.putInt("cameraFrameFormat", iVar.bo());
        this.w.putBoolean("isForceCloseCamera", iVar.bm());
        this.w.putInt("camera_log_level", iVar.n());
        this.w.putBoolean("is_camera_open_close_sync", iVar.bn());
        this.w.putString("textureMinFilter", iVar.bp());
        this.w.putInt("videoCaptureMinFps", iVar.I());
        this.w.putInt("cameraFrameRateStrategy", iVar.J());
        this.w.putBoolean("enableOpenCamera1Opt", iVar.o());
        this.w.putInt("requiredCameraLevel", iVar.K());
        this.w.putInt("cameraMode", iVar.L());
        this.w.putBoolean("enableFrontFacingVideoContinueFocus", iVar.M());
        this.w.putBoolean("enablePreviewTemplate", iVar.N());
    }

    public e(int i2, Handler handler, InterfaceC0025e interfaceC0025e, Context context) {
        InterfaceC0025e interfaceC0025e2 = (InterfaceC0025e) ZeusTransformUtils.wrapperContextForParams(interfaceC0025e, InterfaceC0025e.class, "com.byted.broadcast.lite");
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.c = null;
        this.k = new Object();
        this.n = 0;
        this.w = new Bundle();
        this.x = 0L;
        this.y = false;
        this.z = false;
        this.A = 0;
        this.C = true;
        this.D = 3;
        this.G = 0;
        this.H = true;
        this.I = false;
        this.M = null;
        this.f530d = i2;
        this.f531e = handler;
        this.a = interfaceC0025e2;
        this.j = 0;
        this.q = true;
        this.v = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        this.A = this.f530d;
        Handler handler2 = this.f531e;
        if (handler2 == null) {
            com.ss.avframework.opengl.b b2 = com.ss.avframework.utils.g.b("liveStreamVideoSource");
            this.c = b2;
            b2.start();
            this.f531e = this.c.e();
        } else {
            com.ss.avframework.utils.h.a(handler2, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.3
                @Override // java.lang.Runnable
                public void run() {
                    if (!GlUtil.nativeIsOpenGlThread()) {
                        throw new AndroidRuntimeException("Not a gl thread.");
                    }
                }
            });
        }
        this.r = new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.4
            @Override // java.lang.Runnable
            public void run() {
                synchronized (e.this.k) {
                    if (!e.this.q && e.this.i() == 1) {
                        e.this.f531e.removeCallbacks(e.this.r);
                        int i3 = e.this.G != 0 ? e.this.G : e.this.i;
                        if (i3 <= 0) {
                            i3 = 30;
                        }
                        long j = 1000 / i3;
                        long nanoTime = (System.nanoTime() / 1000) - e.this.F;
                        long j2 = (nanoTime - e.this.x) / 1000;
                        if (j2 < j) {
                            e.this.f531e.postDelayed(e.this.r, j - j2);
                            return;
                        }
                        if (!ZeusTransformUtils.instanceOf(e.this.s, d.class)) {
                            e.this.f531e.post(e.this.r);
                            return;
                        }
                        if (e.this.m == 2 && ((d) ZeusTransformUtils.preCheckCast(e.this.s, d.class, "com.byted.broadcast.lite")).b(nanoTime) >= 0) {
                            e.this.f531e.post(e.this.r);
                            return;
                        }
                        AVLog.a(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture background push video", null, "LiveStreamVideoCapture.java:mBackgroundPushVideoFrameRunable", 10000);
                        int i4 = e.this.C ? e.this.K : e.this.f532f;
                        int i5 = e.this.C ? e.this.L : e.this.f533g;
                        if (e.this.n > 0) {
                            ((d) ZeusTransformUtils.preCheckCast(e.this.s, d.class, "com.byted.broadcast.lite")).a(e.this.n, false, i4, i5, 0, null, nanoTime, null, TimeUtils.b());
                        } else {
                            AVLog.a(6, "LiveStreamVideoCapture", "Did not run setBackGroundPhotoPath,push null frame...", null, "LiveStreamVideoCapture.java:NotSetBackGroundPhotoPath", 10000);
                            ((d) ZeusTransformUtils.preCheckCast(e.this.s, d.class, "com.byted.broadcast.lite")).a(-1, false, i4, i5, 0, null, nanoTime, null, TimeUtils.b());
                        }
                        e.this.f531e.post(e.this.r);
                    }
                }
            }
        };
        if (this.f531e == null) {
            this.f531e = this.c.e();
        }
        com.ss.avframework.utils.h.a(this.f531e, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.5
            @Override // java.lang.Runnable
            public void run() {
                e.this.u = new h.d();
                e.this.o = new GlRenderDrawer();
                e.this.p = new com.ss.avframework.buffer.a(6408);
            }
        });
        this.b = new a(this.f531e.getLooper());
        this.B = new i();
    }

    public static long b(long j) {
        long currentTimeMillis = (System.currentTimeMillis() * 1000) - j;
        if (Math.abs(currentTimeMillis) < 5000000) {
            return currentTimeMillis;
        }
        long nanoTime = (System.nanoTime() / 1000) - j;
        if (Math.abs(nanoTime) < 5000000) {
            return nanoTime;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveStreamVideoCapture.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public class b {
        Intent a;
        a.C0038a b;

        b() {
        }
    }

    public void l() {
        synchronized (this.k) {
            AVLog.f("LiveStreamVideoCapture", "Pause capture, status " + i());
            this.q = false;
            if (this.m == 2) {
                this.f531e.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.6
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ZeusTransformUtils.instanceOf(e.this.s, c.class)) {
                            ((c) ZeusTransformUtils.preCheckCast(e.this.s, c.class, "com.byted.broadcast.lite")).a(e.this.o, e.this.p);
                        } else if (ZeusTransformUtils.instanceOf(e.this.s, g.class)) {
                            ((g) ZeusTransformUtils.preCheckCast((g) ZeusTransformUtils.preCheckCast(e.this.s, g.class, "com.byted.broadcast.lite"), g.class, "com.byted.broadcast.lite")).a(e.this.o, e.this.p);
                        } else if (ZeusTransformUtils.instanceOf(e.this.s, f.class)) {
                            ((f) ZeusTransformUtils.preCheckCast((f) ZeusTransformUtils.preCheckCast(e.this.s, f.class, "com.byted.broadcast.lite"), f.class, "com.byted.broadcast.lite")).a(e.this.o, e.this.p);
                        }
                    }
                });
            }
            this.b.removeMessages(10001);
            b bVar = new b();
            bVar.a = this.l;
            bVar.b = com.ss.avframework.livestreamv2.k.a.a().a(0);
            this.b.sendMessage(this.b.obtainMessage(10001, 0, 0, bVar));
        }
    }

    public void a(Intent intent) {
        this.l = intent;
    }

    @Override // com.ss.avframework.engine.VideoSource
    public void a(int i2, int i3, int i4, boolean z) {
        this.G = i4;
        this.K = i2;
        this.L = i3;
        a(i2, i3);
        super.nativeAdaptedOutputFormat(this.K, this.L, this.G, z);
        AVLog.b(5, "LiveStreamVideoCapture", "Adapted output format " + this.K + TextureRenderKeys.KEY_IS_X + this.L + "@" + i4 + "fps(" + z + ")", null);
    }

    @Override // com.ss.avframework.capture.a.d
    public void a(int i2, int i3, int i4) {
        this.f532f = i2;
        this.f533g = i3;
        this.i = i4;
        synchronized (this.k) {
            if (this.j == 1) {
                return;
            }
            this.j = 1;
            a(this.f530d, this.l);
        }
    }

    public void b(int i2, int i3, int i4) {
        this.f532f = i2;
        this.f533g = i3;
        this.i = i4;
        synchronized (this.k) {
            if (this.j == 1) {
                return;
            }
            this.j = 1;
            AVLog.f("LiveStreamVideoCapture", "startOnBackground: width " + i2 + ", height " + i3 + ", fps " + i4);
            l();
        }
    }

    @Override // com.ss.avframework.capture.a.d
    public void c() {
        synchronized (this.k) {
            if (this.j == 2) {
                return;
            }
            this.j = 2;
            this.b.removeMessages(10001);
            this.f531e.removeCallbacks(this.B);
            this.f531e.removeCallbacks(this.r);
            this.f531e.post(new a.b(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.-$$Lambda$e$-Pyk7BFt8m1kke4Py3-j_F1QQjw
                @Override // java.lang.Runnable
                public final void run() {
                    e.this.n();
                }
            }, new int[]{0}));
        }
    }

    @Override // com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        c();
        Handler handler = this.f531e;
        if (handler != null) {
            com.ss.avframework.utils.h.a(handler, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.e.7
                @Override // java.lang.Runnable
                public void run() {
                    if (e.this.J > 0) {
                        GLES20.glDeleteTextures(0, new int[]{e.this.J}, 0);
                        e.this.J = 0;
                    }
                    if (e.this.n != 0) {
                        GLES20.glDeleteTextures(1, new int[]{e.this.n}, 0);
                    }
                    if (e.this.p != null) {
                        e.this.p.e();
                        e.this.p = null;
                    }
                    if (e.this.o != null) {
                        e.this.o.a();
                        e.this.o = null;
                    }
                    e.a(e.this, (InterfaceC0025e) null);
                }
            });
        }
        com.ss.avframework.utils.g.a(this.c);
        super.a();
    }

    @Override // com.ss.avframework.capture.a.d
    public int a(VideoFrame.Buffer buffer, int i2, int i3, int i4, long j) {
        VideoFrame.Buffer buffer2 = (VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite");
        try {
            this.u.a();
        } catch (Exception e2) {
            AVLog.c("LiveStreamVideoCapture", e2.toString());
        }
        long j2 = j - this.x;
        if (j2 <= 0) {
            AVLog.a(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture.onFrame drop frame: diffUs " + j2, null, "LiveStreamVideoCapture.java:onFrame1", 10000);
            return -1;
        }
        this.x = j;
        synchronized (this.k) {
            if (i() != 1) {
                String str = "status " + i();
                AVLog.a(5, "LiveStreamVideoCapture", "LiveStreamVideoCapture.onFrame drop frame: " + str, null, "LiveStreamVideoCapture.java:onFrame2: " + str, 10000);
                return -1;
            }
            return super.a(buffer2, i2, i3, i4, j);
        }
    }

    public void a(JSONObject jSONObject) {
        this.E = jSONObject;
        com.ss.avframework.livestreamv2.a.b m = m();
        if (m != null) {
            m.a(jSONObject);
        }
    }

    @Override // com.ss.avframework.engine.a
    public int i() {
        return this.j;
    }

    private void s() {
        com.ss.avframework.capture.a.d dVar = this.s;
        if (dVar == null || !ZeusTransformUtils.instanceOf(dVar, com.ss.avframework.capture.a.a.class)) {
            return;
        }
        String str = "setupMirror: mHorizontalMirror " + this.y + ", mVerticalMirror " + this.z + ". ";
        if (ZeusTransformUtils.instanceOf(dVar, com.ss.avframework.livestreamv2.a.b.class)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("With ");
            sb.append(((com.ss.avframework.livestreamv2.a.b) ZeusTransformUtils.preCheckCast(dVar, com.ss.avframework.livestreamv2.a.b.class, "com.byted.broadcast.lite")).g() ? "back camera. " : "front camera. ");
            str = sb.toString();
        }
        AVLog.c(4, "LiveStreamVideoCapture", str, new Throwable());
        ((com.ss.avframework.capture.a.a) ZeusTransformUtils.preCheckCast(dVar, com.ss.avframework.capture.a.a.class, "com.byted.broadcast.lite")).a(this.y, true);
        ((com.ss.avframework.capture.a.a) ZeusTransformUtils.preCheckCast(dVar, com.ss.avframework.capture.a.a.class, "com.byted.broadcast.lite")).a(this.z, false);
    }
}
