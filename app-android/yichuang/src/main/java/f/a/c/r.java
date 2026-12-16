package f.a.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.opengl.GLES20;
import android.os.Build;
import android.view.Surface;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r implements Runnable {
    public static Thread X;
    public g0 D;
    public h0 E;
    public t0 F;
    public int J;
    public int K;
    public l6 b;

    /* renamed from: c, reason: collision with root package name */
    public w1 f542c;

    /* renamed from: f, reason: collision with root package name */
    public int f545f;
    public int g;
    public Context h;
    public x4 k;
    public q0 l;
    public e0 n;
    public long p;
    public o u;
    public final Object a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public AtomicBoolean f543d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public boolean f544e = false;
    public o m = null;
    public p1 o = null;
    public AtomicBoolean q = new AtomicBoolean(false);
    public long r = 0;
    public LinkedList<Runnable> s = new LinkedList<>();
    public LinkedList<f.a.a.d> t = new LinkedList<>();
    public long v = Long.MAX_VALUE;
    public boolean w = false;
    public long x = 0;
    public long y = 0;
    public long z = 0;
    public List<y1> A = new ArrayList();
    public List<o> B = new ArrayList();
    public long C = 0;
    public int G = 0;
    public long H = -1;
    public q6 I = null;
    public byte[] L = null;
    public long M = 0;
    public int N = 0;
    public s0 O = null;
    public s0 P = null;
    public LSODataFormatType Q = LSODataFormatType.NV21;
    public LSODataSizeType R = LSODataSizeType.TYPE_720P;
    public w0 S = null;
    public Object T = new Object();
    public Runnable U = null;
    public boolean V = false;
    public int W = 0;
    public p4 i = new p4();
    public p4 j = new p4();

    public r(Context context, int i, int i2) {
        this.h = context;
        this.f545f = i;
        this.g = i2;
        i0();
        s.f("LSOLayerRenderRunnable new ....Model is :" + Build.MODEL + " build:  " + y.a);
    }

    public static /* synthetic */ String P(r rVar) {
        rVar.W++;
        return "BackGroundLayer#" + rVar.W;
    }

    public static /* synthetic */ void l0(r rVar) {
        rVar.Q();
        if (c5.r() - rVar.z >= 10) {
            if (s.h()) {
                s.c(rVar.getClass().getName() + "  drawOneFrameEvent. interval is " + (c5.r() - rVar.z) + " ms");
            }
            GLES20.glFinish();
            h0 h0Var = rVar.E;
            if (h0Var != null) {
                try {
                    h0Var.a();
                } catch (Exception e2) {
                    s.e("extern code error.onBeforeOneFrameOnGPUThread()", e2);
                }
            }
            rVar.Q();
            rVar.h();
            rVar.z = c5.r();
            s.c(rVar.getClass().getName() + " start drawOneFrameEvent...windowSurfaceList:" + rVar.A.size());
            rVar.i.d(rVar.V());
            rVar.j.d(rVar.V());
            LSONativeShaderLib.gxo2(rVar.f545f, rVar.g);
            LSONativeShaderLib.gxo1();
            rVar.i.h();
            for (o oVar : rVar.j.m()) {
                if (oVar.F() && rVar.E(oVar)) {
                    try {
                        oVar.m();
                    } catch (Exception e3) {
                        s.e(oVar + " drawWithFbo fbo on gpu catch error:", e3);
                    }
                }
            }
            int size = rVar.j.m().size();
            if (size > 12) {
                s.k("Too dangerous, the current number of layers has reached " + size + ", it is recommended to lower than 12");
            }
            if (rVar.w) {
                rVar.w = false;
            } else if (rVar.S != null) {
                rVar.f0();
            } else {
                rVar.d0();
            }
            if (c5.r() - rVar.C >= 40) {
                rVar.C = c5.r();
                Iterator<y1> it = rVar.A.iterator();
                while (it.hasNext()) {
                    rVar.m(it.next());
                }
            }
            rVar.i.k();
            rVar.j.k();
            rVar.x = c5.r() - rVar.z;
            s.c(rVar.getClass().getName() + "  drawOneFrameEvent finish.drawOneFrameTimeMs :" + rVar.x);
            rVar.Q();
            g0 g0Var = rVar.D;
            if (g0Var != null) {
                try {
                    g0Var.a();
                } catch (Exception e4) {
                    s.e("extern code error.onAfterOneFrameOnGPUThread()", e4);
                }
            }
            t0 t0Var = rVar.F;
            if (t0Var != null) {
                t0Var.a(rVar.V());
            }
        }
    }

    public void A(String str, e0 e0Var) {
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(str);
            mediaPlayer.setOnPreparedListener(new v2(this, str, mediaPlayer, e0Var));
            mediaPlayer.setOnErrorListener(new x2(this, e0Var, str));
            mediaPlayer.prepareAsync();
        } catch (Exception e2) {
            s.d("addVideoLayer error. catch exception is :".concat(String.valueOf(e2)));
            if (e0Var != null) {
                e0Var.onError("addVideoLayer error. path is:".concat(String.valueOf(str)));
            }
        }
    }

    public void A0(t0 t0Var) {
        this.F = t0Var;
    }

    public void B(int i, int i2, int i3, e0 e0Var) {
        if (this.f542c != null && b0() && i > 0 && i2 > 0 && i % 4 == 0 && i2 % 4 == 0) {
            n(new b3(this, i, i2, i3, e0Var));
            return;
        }
        if (e0Var != null) {
            e0Var.onError("addNv420Layer error. width and height must be 4x;, input is :" + i + " x " + i2);
        }
    }

    public void B0(LSODataSizeType lSODataSizeType, w0 w0Var) {
        s.c("setOnRenderTextureOutListener...");
        if (b0()) {
            return;
        }
        this.R = lSODataSizeType;
        this.S = w0Var;
    }

    public void C0(int i) {
        synchronized (this.T) {
            s.c("setPlayOutDataAngle  angle:".concat(String.valueOf(i)));
            if (i != 90 && i != 180 && i != 270) {
                s.d("out nv21 data only support 90/180/270");
            }
            this.N = i;
        }
    }

    public void D0(int i, int i2) {
        this.i.c(i, i2);
        this.j.c(i, i2);
    }

    public final boolean E(o oVar) {
        Iterator<y1> it = this.A.iterator();
        while (it.hasNext()) {
            if (it.next().g.contains(oVar)) {
                return true;
            }
        }
        return this.B.contains(oVar);
    }

    public boolean E0() {
        if (X != null) {
            s.d("LSOLayerRenderRunnable start error. have one LSOLayerRenderRunnable object is running...");
            return false;
        }
        if (this.f543d.get()) {
            return true;
        }
        Thread thread = new Thread(this);
        X = thread;
        thread.setName("LSOLayerRenderThread");
        X.start();
        synchronized (this.a) {
            try {
                this.a.wait(100L);
            } catch (InterruptedException e2) {
                s.e("LayerRenderRunnable wait out.", e2);
            }
        }
        return this.f544e;
    }

    public void F0(SurfaceTexture surfaceTexture, List<o> list) {
        n(new t1(this, surfaceTexture, list));
    }

    public final void G() {
        q6 q6Var = this.I;
        if (q6Var != null) {
            q6Var.c();
            this.I = null;
        }
        this.L = null;
        long j = this.M;
        if (j != 0) {
            LSONativeShaderLib.gaoReadPixelRelease(j);
            this.M = 0L;
        }
    }

    public void H() {
        w1 w1Var = this.f542c;
        if (w1Var == null || w1Var.b.V) {
            return;
        }
        w1Var.sendMessage(w1Var.obtainMessage(1));
    }

    public final void J() {
        this.r = System.currentTimeMillis();
        this.q.set(true);
    }

    public final void L() {
        this.q.set(false);
        this.r = 0L;
        s.c("cancelAddingBackgroundFlag...");
    }

    public final void M() {
        this.i.q();
        this.j.q();
        if (c5.r() - this.z <= 100 || this.f542c == null) {
            return;
        }
        s.c(" update texture force to drawWithFbo one frame time :" + (c5.r() - this.z));
        this.f542c.a();
    }

    public void O() {
        this.w = true;
        p0();
    }

    public final void Q() {
        p1 p1Var;
        p1 p1Var2 = this.o;
        if (p1Var2 != null) {
            if (!p1Var2.s0) {
                int i = this.f545f;
                int i2 = this.g;
                p1Var2.c(i, i2, i, i2);
                this.o.V(LSOScaleType.CROP_FILL_COMPOSITION);
                p1 p1Var3 = this.o;
                p1Var3.n = this.v;
                p1Var3.a();
            }
            if (this.o.Z() && (p1Var = this.o) != null && !p1Var.B()) {
                p1 p1Var4 = this.o;
                this.u = p1Var4;
                i(p1Var4);
                this.o.V(LSOScaleType.CROP_FILL_COMPOSITION);
                e0 e0Var = this.n;
                if (e0Var != null) {
                    e0Var.a(this.o);
                }
                this.o = null;
            }
            p1 p1Var5 = this.o;
            if ((p1Var5 != null && p1Var5.Y()) || c5.r() - this.p > 6000) {
                StringBuilder sb = this.o.Y() ? new StringBuilder("MediaPlayer error  path:") : new StringBuilder("set back ground video path time out. path is:");
                sb.append(this.o.t());
                s.d(sb.toString());
                this.i.m().remove(this.o);
                this.o.y();
                L();
                this.o = null;
                e0 e0Var2 = this.n;
                if (e0Var2 != null) {
                    e0Var2.onError("set back ground time out...");
                }
            }
        }
        if (this.q.get() && this.r > 0 && System.currentTimeMillis() - this.r > 6000) {
            L();
        }
        h();
        M();
    }

    public o R() {
        return this.m;
    }

    public long S() {
        return this.y;
    }

    public long T() {
        return this.x;
    }

    public o U(float f2, float f3) {
        synchronized (this) {
            List<o> list = this.B;
            if (list == null || list.size() <= 0) {
                return this.j.a(f2, f3);
            }
            o oVar = null;
            for (o oVar2 : this.B) {
                if (p4.g(oVar2, f2, f3)) {
                    oVar = oVar2;
                }
            }
            return oVar;
        }
    }

    public final long V() {
        long j = this.H;
        long r = c5.r() * 1000;
        if (j != -1) {
            return r - this.H;
        }
        this.H = r;
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        r4.J = r2;
        r4.K = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        r4.J = r3;
        r4.K = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r4.f545f > r4.g) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r4.f545f > r4.g) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0 > r1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y() {
        /*
            r4 = this;
            com.LanSongSDK.box.LSODataSizeType r0 = r4.R
            com.LanSongSDK.box.LSODataSizeType r1 = com.LanSongSDK.box.LSODataSizeType.TYPE_FULL
            if (r0 != r1) goto Lf
            int r0 = r4.f545f
            r4.J = r0
            int r0 = r4.g
            r4.K = r0
            goto L41
        Lf:
            com.LanSongSDK.box.LSODataSizeType r1 = com.LanSongSDK.box.LSODataSizeType.TYPE_720P
            if (r0 != r1) goto L27
            int r0 = r4.f545f
            int r1 = r4.g
            r2 = 1280(0x500, float:1.794E-42)
            r3 = 720(0x2d0, float:1.009E-42)
            if (r0 <= r1) goto L22
        L1d:
            r4.J = r2
            r4.K = r3
            goto L41
        L22:
            r4.J = r3
            r4.K = r2
            goto L41
        L27:
            com.LanSongSDK.box.LSODataSizeType r1 = com.LanSongSDK.box.LSODataSizeType.TYPE_1080P
            if (r0 != r1) goto L36
            int r0 = r4.f545f
            int r1 = r4.g
            r2 = 1920(0x780, float:2.69E-42)
            r3 = 1080(0x438, float:1.513E-42)
            if (r0 <= r1) goto L22
            goto L1d
        L36:
            int r0 = r4.f545f
            int r1 = r4.g
            r2 = 640(0x280, float:8.97E-43)
            r3 = 360(0x168, float:5.04E-43)
            if (r0 <= r1) goto L22
            goto L1d
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.c.r.Y():void");
    }

    public boolean Z() {
        return this.q.get();
    }

    public boolean a0(SurfaceTexture surfaceTexture) {
        return surfaceTexture != null && this.A.contains(surfaceTexture);
    }

    public boolean b0() {
        return this.f543d.get();
    }

    public final void d0() {
        int i = this.G + 1;
        this.G = i;
        if (i < 5) {
            return;
        }
        this.G = 40;
        synchronized (this.T) {
            Runnable runnable = this.U;
            if (runnable != null) {
                runnable.run();
                this.U = null;
                G();
                this.O = this.P;
            }
        }
        if (this.O == null || this.B == null) {
            return;
        }
        if (this.I == null) {
            Y();
            this.I = new q6(this.J, this.K, this.f545f, this.g);
            if (this.Q == LSODataFormatType.RGBA) {
                this.L = new byte[(this.J * this.K) << 2];
            } else {
                this.L = new byte[((this.J * this.K) * 3) / 2];
            }
            s.f("drawOutDataWithPBO...result bytes us glReadPixel()...");
        }
        List<o> list = this.B;
        if (list == null || list.size() <= 0) {
            s.c("overlay drawOnGPU pbo out size is 0. error");
        } else {
            s.c("overlay drawOnGPU pbo out size:" + this.B.size());
            for (o oVar : this.B) {
                if (oVar != null && this.j.m().contains(oVar) && oVar.F()) {
                    try {
                        oVar.m();
                    } catch (Exception e2) {
                        s.e(oVar + " drawWithFbo fbo on gpu catch error:", e2);
                    }
                }
            }
        }
        this.I.a();
        LSONativeShaderLib.a(0.0f, 0.0f, 0.0f, 0.0f);
        this.i.p();
        boolean z = false;
        List<o> list2 = this.B;
        if (list2 != null && list2.size() > 0) {
            for (o oVar2 : this.B) {
                if (oVar2 != null && this.j.m().contains(oVar2) && oVar2.F()) {
                    oVar2.D();
                    oVar2.z();
                    oVar2.E();
                    z = true;
                }
            }
        }
        if (!z) {
            s.c("overlay drawOnGPU pbo error. current no layer can drawing ...maybe not display or has released...");
        }
        LSONativeShaderLib.c();
        GLES20.glFinish();
        long currentTimeMillis = System.currentTimeMillis();
        this.M = LSONativeShaderLib.gaoReadPixel(this.M, this.J, this.K, this.L, this.N, this.Q.value());
        int i2 = this.N;
        if (i2 == 90 || i2 == 270) {
            j(this.Q, this.L, this.K, this.J);
        } else {
            j(this.Q, this.L, this.J, this.K);
        }
        this.I.b();
        this.y = System.currentTimeMillis() - currentTimeMillis;
        s.c("after glFinish,read pixel from gpu  time is :" + this.y);
    }

    public final void f0() {
        boolean z;
        if (this.B != null) {
            if (this.I == null) {
                Y();
                this.I = new q6(this.J, this.K, this.f545f, this.g);
                if (this.Q == LSODataFormatType.RGBA) {
                    this.L = new byte[(this.J * this.K) << 2];
                } else {
                    this.L = new byte[((this.J * this.K) * 3) / 2];
                }
            }
            List<o> list = this.B;
            if (list == null || list.size() <= 0) {
                s.c("overlay drawOnGPU pbo out size is 0. error");
            } else {
                s.c("overlay drawOnGPU pbo out size:" + this.B.size());
                for (o oVar : this.B) {
                    if (oVar != null && this.j.m().contains(oVar) && oVar.F()) {
                        try {
                            oVar.m();
                        } catch (Exception e2) {
                            s.e(oVar + " drawWithFbo fbo on gpu catch error:", e2);
                        }
                    }
                }
            }
            this.I.a();
            LSONativeShaderLib.a(0.0f, 0.0f, 0.0f, 0.0f);
            this.i.p();
            List<o> list2 = this.B;
            if (list2 == null || list2.size() <= 0) {
                z = false;
            } else {
                z = false;
                for (o oVar2 : this.B) {
                    if (oVar2 != null && this.j.m().contains(oVar2) && oVar2.F()) {
                        oVar2.D();
                        oVar2.z();
                        oVar2.E();
                        z = true;
                    }
                }
            }
            if (!z) {
                s.c("overlay drawOnGPU pbo error. current no layer can drawing ...maybe not display or has released...");
            }
            LSONativeShaderLib.c();
            GLES20.glFinish();
            this.I.b();
            if (this.S != null) {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    GLES20.glGetError();
                    w0 w0Var = this.S;
                    q6 q6Var = this.I;
                    w0Var.b(q6Var.b[0], q6Var.f538c, q6Var.f539d);
                    GLES20.glFinish();
                    GLES20.glGetError();
                    if (GLES20.glGetError() != 0) {
                        s.d("onRenderTextureOutListener error. glGetError:" + GLES20.glGetError());
                    }
                    this.y = System.currentTimeMillis() - currentTimeMillis;
                } catch (Exception e3) {
                    s.e("onRenderTextureOutListener error. ", e3);
                }
                s.c("after glFinish,read pixel from gpu  time is :" + this.y);
            }
        }
    }

    public void finalize() {
        super.finalize();
    }

    public final void h() {
        synchronized (this.t) {
            for (int i = 0; i < this.t.size(); i++) {
                if (i == this.t.size() - 1) {
                    try {
                        this.t.get(i);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                } else {
                    this.t.get(i);
                }
            }
            this.t.clear();
        }
        synchronized (this.s) {
            while (!this.s.isEmpty()) {
                try {
                    this.s.removeFirst().run();
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public final void h0() {
        synchronized (this.a) {
            this.a.notify();
        }
    }

    public final void i(o oVar) {
        Iterator<o> it = this.i.m().iterator();
        while (it.hasNext()) {
            it.next().y();
        }
        this.i.m().clear();
        this.i.e(oVar);
        this.m = oVar;
        L();
    }

    public final void i0() {
        File file = new File(this.h.getFilesDir().getAbsolutePath() + "/ZenGifComp/");
        if (file.exists() && file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                if (file2.exists() && file2.isDirectory()) {
                    for (File file3 : file2.listFiles()) {
                        file3.delete();
                    }
                }
                file2.delete();
            }
        }
    }

    public final void j(LSODataFormatType lSODataFormatType, byte[] bArr, int i, int i2) {
        if (this.O != null) {
            long currentTimeMillis = System.currentTimeMillis();
            this.O.a(lSODataFormatType, bArr, i, i2, 0L);
            long r = c5.r() - currentTimeMillis;
            if (s.h() || r > 12) {
                s.c(r.class.getName() + "  onPlayerDataOutListener time is " + r + " ms");
            }
        }
    }

    public final void m(y1 y1Var) {
        o oVar;
        if (y1Var == null) {
            return;
        }
        y1Var.e();
        LSONativeShaderLib.gxo2(y1Var.f602d, y1Var.f603e);
        boolean z = false;
        if (!LSONativeShaderLib.a(0.0f, 0.0f, 0.0f, 0.0f)) {
            q0 q0Var = this.l;
            if (q0Var != null) {
                q0Var.a(1204);
            }
            H();
            this.f543d.set(false);
            return;
        }
        int i = y1Var.h.a;
        if (this.i.m().size() > 0 && y1Var.h.b && (oVar = this.i.m().get(0)) != null && oVar.F()) {
            oVar.z();
        }
        List<o> list = y1Var.g;
        if (list != null && list.size() > 0) {
            for (o oVar2 : list) {
                if (this.j.m().contains(oVar2) && oVar2.F()) {
                    oVar2.g(i);
                    z = true;
                }
            }
        }
        if (!z) {
            s.c("this window no overlay layer available...nothing to do.");
        }
        LSONativeShaderLib.c();
        y1Var.c(V());
        y1Var.f();
    }

    public void m0() {
        H();
    }

    public final void n(Runnable runnable) {
        synchronized (this.s) {
            this.s.addLast(runnable);
        }
    }

    public void n0(o oVar, v0 v0Var) {
        if (oVar != null && this.f543d.get()) {
            n(new h3(this, oVar, v0Var));
            return;
        }
        if (v0Var != null) {
            if (oVar == null) {
                v0Var.onError("releaseLayer error. layer is null");
                return;
            }
            v0Var.onError("releaseLayer error. layer is " + oVar + " isReleased:" + oVar.B());
        }
    }

    public void o(Bitmap bitmap, e0 e0Var) {
        if (this.f543d.get()) {
            new a(bitmap).e(new e3(this, e0Var, bitmap));
        } else if (e0Var != null) {
            e0Var.onError("add BitmapLayer from bmp error.bmp error. input is:".concat(String.valueOf(bitmap)));
        }
    }

    public void o0(SurfaceTexture surfaceTexture) {
        n(new v1(this, surfaceTexture));
    }

    public void p(String str, boolean z, e0 e0Var) {
        if (this.f543d.get()) {
            new a(str).e(new c3(this, z, e0Var, str));
        } else if (e0Var != null) {
            e0Var.onError("add BitmapLayer from path error. running is no.");
        }
    }

    public void p0() {
        s.c(r.class.getName() + "  request render from out...");
        if (this.f542c == null || !this.f543d.get()) {
            return;
        }
        this.f542c.a();
    }

    public void q(o oVar, boolean z, e0 e0Var) {
        if (oVar != null) {
            n(new p2(this, oVar, z, e0Var));
        } else if (e0Var != null) {
            s.d("addCopyLayer error layer is null or not surface layer");
            e0Var.onError("addCopyLayer error layer is null or not surface layer");
        }
    }

    public void q0() {
        this.i.b();
        this.j.b();
    }

    public void r(SurfaceTexture surfaceTexture, int i, int i2, List<o> list, p pVar) {
        n(new r1(this, surfaceTexture, i, i2, list, pVar));
    }

    public void r0(Bitmap bitmap, e0 e0Var) {
        if (!Z()) {
            J();
            new a(bitmap).e(new l3(this, e0Var));
        } else {
            s.d("setBackGroundBitmapPath error.is adding");
            if (e0Var != null) {
                e0Var.onError("setBackGroundBitmapPath error.is adding");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c7, code lost:
    
        if (r0 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x015f, code lost:
    
        i0();
        h0();
        f.a.c.s.f(f.a.c.r.class.getName() + " released... ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x017f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x015a, code lost:
    
        r0.a();
        r9.b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0158, code lost:
    
        if (r0 == null) goto L45;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.c.r.run():void");
    }

    public void s(Surface surface, int i, int i2, List<o> list, p pVar) {
        n(new s1(this, surface, i, i2, list, pVar));
    }

    public void s0(String str, e0 e0Var) {
        if (!Z()) {
            a aVar = new a(str);
            J();
            aVar.e(new j3(this, e0Var, str));
        } else {
            s.d("setBackGroundBitmapPath error.is adding");
            if (e0Var != null) {
                e0Var.onError("setBackGroundBitmapPath error.is adding");
            }
        }
    }

    public void t(String str, e0 e0Var) {
        if (!this.f543d.get()) {
            e0Var.onError("Render running is false.");
            return;
        }
        long openFile = LSONativeGifDecoder.openFile(str);
        if (openFile == 0) {
            if (e0Var != null) {
                e0Var.onError("addGifLayer error. maybe not support this file:".concat(String.valueOf(str)));
            }
        } else {
            R r = new R(str);
            if (r.a(this.h, openFile)) {
                r.a(new q2(this, r, e0Var));
            } else {
                e0Var.onError("gif file is error. file path ".concat(String.valueOf(str)));
            }
        }
    }

    public void t0(String str, e0 e0Var) {
        if (Z()) {
            if (e0Var != null) {
                s.d("setBackGroundGifPath error.is adding");
                e0Var.onError("setBackGroundGifPath error.is adding");
                return;
            }
            return;
        }
        long openFile = LSONativeGifDecoder.openFile(str);
        if (openFile == 0) {
            if (e0Var != null) {
                e0Var.onError("addGifLayer error. maybe not support this file:".concat(String.valueOf(str)));
            }
        } else {
            R r = new R(str);
            if (!r.a(this.h, openFile)) {
                e0Var.onError("gif file is error. file path ".concat(String.valueOf(str)));
            } else {
                J();
                r.a(new l1(this, r, e0Var));
            }
        }
    }

    public void u(String str, e0 e0Var) {
        if (c5.p(str)) {
            p(str, true, e0Var);
            return;
        }
        MediaPlayer mediaPlayer = new MediaPlayer();
        try {
            mediaPlayer.setDataSource(str);
            mediaPlayer.setOnPreparedListener(new s2(this, str, mediaPlayer, e0Var));
            mediaPlayer.setOnErrorListener(new u2(this, e0Var, str));
            mediaPlayer.prepareAsync();
        } catch (Exception unused) {
            if (e0Var != null) {
                e0Var.onError("add Video Error. video is :".concat(String.valueOf(str)));
            }
        }
    }

    public void u0(String str, float f2, boolean z, e0 e0Var) {
        if (Z()) {
            s.d("setBackGroundVideoPath error.is adding");
            if (e0Var != null) {
                e0Var.onError("setBackGroundVideoPath error.is adding");
                return;
            }
            return;
        }
        r4 r4Var = new r4(str);
        if (r4Var.a() && r4Var.b()) {
            J();
            n(new a3(this, e0Var, r4Var, f2, z, str));
        } else {
            s.d("set background video error. not support this video".concat(String.valueOf(str)));
            if (e0Var != null) {
                e0Var.onError("not support this video:".concat(String.valueOf(str)));
            }
        }
    }

    public void v(int i, int i2, int i3, e0 e0Var) {
        if (this.f542c != null && b0() && i > 0 && i2 > 0 && i % 4 == 0 && i2 % 4 == 0) {
            n(new z2(this, i, i2, i3, e0Var));
            return;
        }
        if (e0Var != null) {
            e0Var.onError("addNv12Layer error. width and height must be 4x;, input is :" + i + " x " + i2);
        }
    }

    public void v0(g0 g0Var) {
        this.D = g0Var;
    }

    public void w(int i, int i2, int i3, e0 e0Var) {
        if (this.f542c != null && b0() && i > 0 && i2 > 0 && i % 4 == 0 && i2 % 4 == 0) {
            n(new y2(this, i, i2, i3, e0Var));
            return;
        }
        if (e0Var != null) {
            e0Var.onError("addNv21Layer error. width and height must be 4x;, input is :" + i + " x " + i2);
        }
    }

    public void w0(h0 h0Var) {
        this.E = h0Var;
    }

    public void x(int i, int i2, e0 e0Var) {
        if (this.f543d.get()) {
            n(new g3(this, i, i2, e0Var));
        } else if (e0Var != null) {
            e0Var.onError("add addRGBALayer error. running is no.");
        }
    }

    public void x0(q0 q0Var) {
        this.l = q0Var;
    }

    public o y(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            s.d("addSurfaceLayer error. width height is " + i + " x " + i2);
            return null;
        }
        c2 c2Var = new c2(this.h, i, i2, null, this.f542c);
        n(new o2(this, c2Var));
        if (this.f542c != null && this.f543d.get()) {
            this.f542c.a();
        }
        c2Var.Y();
        return c2Var;
    }

    public void y0(LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        s.c("setOnPlayerDataOutListener  LSODataFormatType:" + lSODataFormatType + " LSODataSizeType " + lSODataSizeType);
        synchronized (this.T) {
            this.U = new i3(this, lSODataFormatType, lSODataSizeType, s0Var);
        }
    }

    public void z(int i, int i2, f0 f0Var) {
        if (i > 0 && i2 > 0) {
            n(new n2(this, i, i2, f0Var));
            return;
        }
        f0Var.d("addSurfaceLayer error. width height is " + i + " x " + i2);
    }

    public void z0(List<o> list) {
        if (list == null || list.size() <= 0) {
            s.d("setOnPlayerOutLayers error. ...layers is null or layers size is 0");
        } else {
            n(new u1(this, list));
        }
    }
}
