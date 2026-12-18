package glide.a_.c_;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.HandlerThread;
import android.provider.CloudMediaProviderContract;
import android.view.Surface;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import com.LanSongSDK.box.LSOCopyNodeType;
import com.LanSongSDK.box.LSODataAlignType;
import com.LanSongSDK.box.LSODataFormatType;
import com.LanSongSDK.box.LSODataSizeType;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.LSOScaleType;
import com.LanSongSDK.box.R;
import com.LanSongSDK.box.decoder.LSONativeGifDecoder;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import com.mediatek.boostfwk.identify.launch.LaunchConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class n1 extends l implements Runnable {
    public static AtomicBoolean M0 = new AtomicBoolean(false);
    public i C;
    public int E;
    public int F;
    public int G;
    public int H;
    public SurfaceTexture I;

    /* renamed from: J, reason: collision with root package name */
    public Thread f75458J;
    public long J0;
    public volatile boolean O;
    public i0 P;
    public e0 Q;
    public r0 W;
    public g0 d0;
    public h0 e0;

    /* renamed from: g, reason: collision with root package name */
    public g5 f75459g;

    /* renamed from: h, reason: collision with root package name */
    public e5 f75460h;

    /* renamed from: i, reason: collision with root package name */
    public x5 f75461i;

    /* renamed from: j, reason: collision with root package name */
    public m1 f75462j;

    /* renamed from: l, reason: collision with root package name */
    public int f75464l;
    public HandlerThread l0;

    /* renamed from: m, reason: collision with root package name */
    public int f75465m;
    public w5 m0;

    /* renamed from: n, reason: collision with root package name */
    public l6 f75466n;
    public int n0;
    public int o0;

    /* renamed from: q, reason: collision with root package name */
    public int f75469q;

    /* renamed from: r, reason: collision with root package name */
    public int f75470r;

    /* renamed from: s, reason: collision with root package name */
    public Context f75471s;
    public SurfaceTexture v;
    public b5 w;
    public int w0;
    public x4 x;
    public int x0;

    /* renamed from: k, reason: collision with root package name */
    public final Object f75463k = new Object();

    /* renamed from: o, reason: collision with root package name */
    public boolean f75467o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f75468p = false;
    public o y = null;
    public o z = null;
    public LinkedList<Runnable> A = new LinkedList<>();
    public l4 B = null;
    public AtomicBoolean D = new AtomicBoolean(false);
    public Thread K = null;
    public boolean L = false;
    public long M = 0;
    public Timer N = null;
    public AtomicBoolean R = new AtomicBoolean(false);
    public long S = 0;
    public List<c4> T = new ArrayList();
    public List<m1> U = new ArrayList();
    public m0 V = null;
    public long X = Long.MAX_VALUE;
    public AtomicBoolean Y = new AtomicBoolean(false);
    public boolean Z = false;
    public int a0 = 30;
    public long b0 = 33;
    public AtomicBoolean c0 = new AtomicBoolean(false);
    public Runnable f0 = null;
    public u0 g0 = null;
    public long h0 = 0;
    public int i0 = 0;
    public long j0 = -1;
    public Object k0 = new Object();
    public AtomicBoolean p0 = new AtomicBoolean(false);
    public long q0 = -1;
    public long r0 = 0;
    public q6 s0 = null;
    public y4 t0 = null;
    public byte[] u0 = null;
    public byte[] v0 = null;
    public int y0 = 0;
    public s0 z0 = null;
    public LSODataFormatType A0 = LSODataFormatType.NV21;
    public LSODataSizeType B0 = LSODataSizeType.TYPE_720P;
    public LSODataAlignType C0 = LSODataAlignType.BOTTOM;
    public s0 D0 = null;
    public int E0 = 0;
    public int F0 = 0;
    public int G0 = 0;
    public Runnable H0 = null;
    public p1 I0 = null;
    public int K0 = 0;
    public int L0 = 0;

    /* renamed from: t, reason: collision with root package name */
    public p4 f75472t = new p4();
    public d4 u = new d4();

    public n1(Context context, int i2, int i3) {
        this.f75471s = context;
        this.f75469q = i2;
        this.f75470r = i3;
        this.f75464l = i2;
        this.f75465m = i3;
        e5.f(context, i2, i3);
        E0();
        s.f(n1.class.getName() + " new ....Model is :" + Build.MODEL + " build:  " + y.f75789a);
    }

    public static /* synthetic */ String D0(n1 n1Var) {
        n1Var.K0++;
        return "ForeGroundLayer#" + n1Var.K0;
    }

    public static /* synthetic */ Thread H(n1 n1Var) {
        n1Var.K = null;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void p(glide.a_.c_.n1 r18) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.n1.p(glide.a_.c_.n1):void");
    }

    public static /* synthetic */ String x0(n1 n1Var) {
        n1Var.L0++;
        return "BackGroundLayer#" + n1Var.L0;
    }

    public final void A() {
        synchronized (this.A) {
            while (!this.A.isEmpty()) {
                try {
                    this.A.removeFirst().run();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        Iterator<m1> iterator2 = this.u.i().iterator2();
        while (iterator2.getHasNext()) {
            try {
                iterator2.next().x();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        synchronized (this.A) {
            for (c4 c4Var : this.T) {
                if (c4Var != null) {
                    this.u.d(c4Var);
                }
            }
            this.T.clear();
        }
    }

    public final void B(o oVar) {
        if (this.B == null) {
            Iterator<o> iterator2 = this.f75472t.m().iterator2();
            while (iterator2.getHasNext()) {
                iterator2.next().y();
            }
            this.f75472t.m().clear();
            this.f75472t.e(oVar);
            this.y = oVar;
            Z();
            return;
        }
        if (this.f75472t.m().size() > 2) {
            for (int size = this.f75472t.m().size() - 2; size >= 0; size--) {
                o oVar2 = this.f75472t.m().get(size);
                oVar2.y();
                this.f75472t.m().remove(oVar2);
            }
        }
        this.f75472t.e(oVar);
        o oVar3 = this.y;
        if (oVar3 != null) {
            l4 l4Var = this.B;
            o4 o4Var = oVar3.a0;
            if (o4Var != null) {
                if (o4Var.f75516d.get()) {
                    s.f("animation is running....");
                    return;
                } else {
                    oVar3.a0.c();
                    oVar3.a0 = null;
                }
            }
            if (l4Var != null) {
                oVar3.a0 = new o4(l4Var);
                oVar3.b0 = oVar;
            }
        }
    }

    public final void C0() {
        synchronized (this.f75463k) {
            this.f75463k.notify();
        }
    }

    public final void E(Runnable runnable) {
        synchronized (this.A) {
            this.A.addLast(runnable);
            if (this.f75461i != null && M0.get()) {
                this.f75461i.d();
            }
        }
    }

    public final void E0() {
        File file = new File(this.f75471s.getFilesDir().getAbsolutePath() + "/ZenGifComp/");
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

    public void F(d0 d0Var) {
        if (s0()) {
            E(new v5(this, d0Var));
        } else if (d0Var != null) {
            d0Var.onError("addForeGroundLayer error. not running...");
        }
    }

    public void F0(boolean z) {
        StringBuilder sb;
        String str;
        this.f75399b.set(z);
        this.f75472t.f(z);
        this.u.e();
        if (z) {
            sb = new StringBuilder();
            sb.append(n1.class.getName());
            str = "onActivity Paused...";
        } else {
            sb = new StringBuilder();
            sb.append(n1.class.getName());
            str = "onActivity resume...";
        }
        sb.append(str);
        s.f(sb.toString());
        Thread thread = this.K;
        if (thread != null) {
            try {
                thread.join(LaunchConfig.ACTIVITY_CONSIDERED_RESUME);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            this.K = null;
        }
        this.K = z ? new Thread(new e4(this)) : new Thread(new l5(this));
        this.K.start();
    }

    public void J0(m1 m1Var, v0 v0Var) {
        String str;
        if (m1Var != null && M0.get()) {
            E(new g4(this, m1Var, v0Var));
            return;
        }
        if (v0Var != null) {
            if (m1Var == null) {
                str = "releaseLayer error. layer is null";
            } else {
                str = "releaseLayer error. layer is " + ((Object) m1Var) + " isReleased:" + m1Var.d0();
            }
            s.d(str);
            v0Var.onError(str);
        }
    }

    public void K0() {
        if (M0.get()) {
            E(new h4(this));
        }
    }

    public void M() {
        x5 x5Var = this.f75461i;
        if (x5Var != null) {
            x5Var.removeMessages(102);
            x5Var.removeMessages(103);
            x5Var.sendMessage(x5Var.obtainMessage(101));
        }
    }

    public void M0(LSOAIMattingType lSOAIMattingType) {
        e5 e5Var = this.f75460h;
        if (e5Var != null) {
            e5Var.g(lSOAIMattingType);
        } else {
            s.d("setAIMattingType error. camera  is null");
        }
    }

    public void N() {
        if (this.f75459g == null || this.O) {
            s.f("changeCamera error. ");
            return;
        }
        this.O = true;
        this.f75472t.f(true);
        this.u.e();
        e5 e5Var = this.f75460h;
        synchronized (e5Var.f75215j) {
            e5Var.m();
            e5Var.y.set(false);
            e5Var.f75219n = false;
            h hVar = e5Var.f75214i;
            if (hVar != null) {
                hVar.f75280a = null;
                e5Var.f75214i = null;
            }
            if (e5Var.f75216k == 1) {
                e5Var.f75216k = 0;
            } else {
                e5Var.f75216k = 1;
            }
            e5Var.f75217l = Camera.open(e5Var.f75216k);
            e5Var.u = false;
            e5Var.e(e5Var.f75221p, e5Var.f75222q);
            e5Var.l();
            e5Var.f75225t.set(true);
            e5Var.B = true;
            e5Var.y.set(false);
        }
        this.f75467o = this.f75460h.n();
        this.u.e();
        this.f75472t.f(false);
        this.O = false;
        m0 m0Var = this.V;
        if (m0Var != null) {
            e5 e5Var2 = this.f75460h;
            m0Var.a(e5Var2.f75209d, e5Var2.f75210e);
        }
    }

    public void N0(boolean z) {
        this.L = z;
    }

    public void O() {
        e5 e5Var = this.f75460h;
        if (e5Var != null) {
            synchronized (e5Var.f75215j) {
                h hVar = e5Var.f75214i;
                if (hVar != null) {
                    if (hVar.f75285f) {
                        Camera camera = hVar.f75280a;
                        if (camera != null) {
                            try {
                                Camera.Parameters parameters = camera.getParameters();
                                if (parameters != null) {
                                    List<String> supportedFlashModes = parameters.getSupportedFlashModes();
                                    String flashMode = parameters.getFlashMode();
                                    if (supportedFlashModes != null && !"off".equals(flashMode) && supportedFlashModes.contains("off")) {
                                        parameters.setFlashMode("off");
                                        hVar.f75280a.setParameters(parameters);
                                        hVar.f75285f = false;
                                    }
                                }
                            } catch (Exception e2) {
                                e2.printStackTrace();
                                s.e("camera  turn light off error", e2);
                            }
                        }
                    } else {
                        Camera camera2 = hVar.f75280a;
                        if (camera2 != null) {
                            try {
                                Camera.Parameters parameters2 = camera2.getParameters();
                                List<String> supportedFlashModes2 = parameters2.getSupportedFlashModes();
                                if (supportedFlashModes2 != null && !Camera.Parameters.FLASH_MODE_TORCH.equals(parameters2.getFlashMode()) && supportedFlashModes2.contains(Camera.Parameters.FLASH_MODE_TORCH)) {
                                    parameters2.setFlashMode(Camera.Parameters.FLASH_MODE_TORCH);
                                    hVar.f75280a.setParameters(parameters2);
                                    hVar.f75285f = true;
                                }
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    public boolean O0(List<String> list, long j2) {
        if (j2 < 20000) {
            s.d("setBackGroundAnimationWhenOut error. is durationUs must bigger than 20ms...");
            return false;
        }
        E(new n5(this, list, j2));
        return true;
    }

    public void P(m1 m1Var, LSOCopyNodeType lSOCopyNodeType, d0 d0Var) {
        if (!s0()) {
            if (d0Var != null) {
                d0Var.onError("addForeGroundLayer error. not running...");
            }
        } else if (m1Var == null || m1Var.d0()) {
            if (d0Var != null) {
                d0Var.onError("copyForeGroundLayer error. input layer object is null or is released...");
            }
        } else if (!m1Var.Z()) {
            E(new f4(this, m1Var, lSOCopyNodeType, d0Var));
        } else if (d0Var != null) {
            d0Var.onError("copyForeGroundLayer error. input layer object is copy layer..");
        }
    }

    public void P0(Bitmap bitmap, e0 e0Var) {
        if (!o0()) {
            a aVar = new a(bitmap);
            W();
            aVar.e(new q5(this, e0Var));
        } else if (e0Var != null) {
            s.d("setBackGroundBitmapPath error.is adding");
            e0Var.onError("setBackGroundBitmapPath error.is adding");
        }
    }

    public void Q0(String str, e0 e0Var) {
        if (!o0()) {
            a aVar = new a(str);
            W();
            aVar.e(new o5(this, e0Var, str));
        } else if (e0Var != null) {
            s.d("setBackGroundBitmapPath error.is adding");
            e0Var.onError("setBackGroundBitmapPath error.is adding");
        }
    }

    public final void R() {
        Timer timer = this.N;
        if (timer != null) {
            timer.cancel();
            this.N = null;
        }
        s.f(n1.class.getName() + " stop auto flush timer...");
    }

    public void R0(String str, e0 e0Var) {
        if (o0()) {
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
            R r2 = new R(str);
            if (!r2.a(this.f75471s, openFile)) {
                e0Var.onError("gif file is error. file path ".concat(String.valueOf(str)));
            } else {
                W();
                r2.a(new s5(this, r2, e0Var));
            }
        }
    }

    public void S(int i2, int i3) {
        e5 e5Var = this.f75460h;
        if (e5Var != null) {
            synchronized (e5Var.f75215j) {
                h hVar = e5Var.f75214i;
                if (hVar != null) {
                    Camera camera = hVar.f75280a;
                    if (camera != null) {
                        try {
                            Camera.Parameters parameters = camera.getParameters();
                            r6 r6Var = hVar.f75281b;
                            if (r6Var.f75644b == null) {
                                ArrayList arrayList = new ArrayList();
                                r6Var.f75644b = arrayList;
                                arrayList.add(new Camera.Area(new Rect(), 1));
                            }
                            r6Var.f75644b.get(0).rect = r6Var.a(i2, i3, (int) (Math.min(r6Var.f75643a.width(), r6Var.f75643a.height()) * 0.2f));
                            parameters.setFocusAreas(r6Var.f75644b);
                            r6 r6Var2 = hVar.f75281b;
                            if (r6Var2.f75645c == null) {
                                ArrayList arrayList2 = new ArrayList();
                                r6Var2.f75645c = arrayList2;
                                arrayList2.add(new Camera.Area(new Rect(), 1));
                            }
                            r6Var2.f75645c.get(0).rect = r6Var2.a(i2, i3, (int) (Math.min(r6Var2.f75643a.width(), r6Var2.f75643a.height()) * 0.3f));
                            parameters.setMeteringAreas(r6Var2.f75645c);
                            parameters.setExposureCompensation(0);
                            hVar.f75280a.setParameters(parameters);
                            hVar.f75282c = false;
                        } catch (Exception unused) {
                        }
                    } else {
                        s.f("camera do focus...ERROR..." + ((Object) hVar.f75280a) + " isFocusing:false");
                    }
                }
            }
        }
    }

    public void S0(String str, float f2, AudioAttributes audioAttributes, boolean z, e0 e0Var) {
        if (o0()) {
            s.d("setBackGroundVideoPath error.is adding");
            if (e0Var != null) {
                e0Var.onError("setBackGroundVideoPath error.is adding");
                return;
            }
            return;
        }
        r4 r4Var = new r4(str);
        if (r4Var.a() && r4Var.b()) {
            W();
            E(new u5(this, e0Var, r4Var, audioAttributes, f2, z, str));
        } else if (e0Var != null) {
            e0Var.onError("not support this video:".concat(String.valueOf(str)));
        }
    }

    public void T0(LSOCameraSizeType lSOCameraSizeType) {
        if (this.Y.get() || lSOCameraSizeType == e5.H) {
            return;
        }
        e5.H = lSOCameraSizeType;
        if (M0.get()) {
            this.O = true;
            this.Y.set(true);
        }
    }

    public final void U() {
        q6 q6Var = this.s0;
        if (q6Var != null) {
            q6Var.c();
            this.s0 = null;
        }
        y4 y4Var = this.t0;
        if (y4Var != null) {
            y4Var.a();
            this.t0 = null;
        }
        this.u0 = null;
        this.v0 = null;
    }

    public void U0(LSODataAlignType lSODataAlignType) {
        synchronized (this.k0) {
            this.C0 = lSODataAlignType;
        }
    }

    public void V0() {
        this.Z = true;
    }

    public final void W() {
        this.S = System.currentTimeMillis();
        this.R.set(true);
    }

    public void W0(SurfaceTexture surfaceTexture, int i2, int i3) {
        this.v = surfaceTexture;
        this.f75464l = i2;
        this.f75465m = i3;
        this.D.set(false);
        s.f(n1.class.getName() + " setDisplaySurface ....");
    }

    public void X() {
        if (this.f75461i == null || this.c0.get()) {
            return;
        }
        this.c0.set(true);
        this.f75461i.c();
    }

    public void X0(glide.a_.b_.c cVar) {
        g5 g5Var = this.f75459g;
        if (g5Var != null) {
            g5Var.l0(cVar);
        }
    }

    public void Y0(int i2, int i3) {
        int i4;
        if (i2 <= 192 || i3 <= 192) {
            i4 = 0;
            this.E0 = 0;
        } else {
            this.E0 = c5.a(i2);
            i4 = c5.a(i3);
        }
        this.F0 = i4;
    }

    public final void Z() {
        this.R.set(false);
        this.S = 0L;
    }

    public void Z0(List<m1> list) {
        synchronized (this.U) {
            if (list != null) {
                if (list.size() > 0) {
                    this.U.clear();
                    this.U.addAll(list);
                }
            }
        }
    }

    public LSOAIMattingType a0() {
        e5 e5Var = this.f75460h;
        return e5Var != null ? e5Var.D : LSOAIMattingType.NONE;
    }

    public void a1(int i2) {
        this.a0 = i2;
        if (i2 > 0) {
            this.b0 = 1000 / i2;
            s.f(n1.class.getName() + "set frame Rate is :" + i2 + " frame interval " + this.b0);
        }
    }

    public o b0() {
        return this.y;
    }

    public void b1(boolean z) {
        this.f75467o = z;
    }

    @Override // glide.a_.c_.f6.b
    public void c() {
        M();
    }

    public Camera c0() {
        e5 e5Var = this.f75460h;
        if (e5Var != null) {
            return e5Var.f75217l;
        }
        return null;
    }

    public void c1(float f2, float f3, float f4, float f5) {
        g5 g5Var = this.f75459g;
        if (g5Var != null) {
            g5Var.o0(f2, f3, f4, f5);
        }
    }

    public m1 d0() {
        return this.f75459g;
    }

    public void d1(LSOGreenMattingType lSOGreenMattingType) {
        g5 g5Var = this.f75459g;
        if (g5Var != null) {
            g5Var.p0(lSOGreenMattingType);
        } else {
            s.d("setGreenMatting error. camera  layer is null");
        }
    }

    public LSOCameraSizeType e0() {
        return e5.H;
    }

    public void e1(m1 m1Var, int i2) {
        synchronized (this.A) {
            this.T.add(new c4(m1Var, i2));
        }
    }

    public LSOGreenMattingType f0() {
        g5 g5Var = this.f75459g;
        return g5Var != null ? g5Var.G() : LSOGreenMattingType.NONE;
    }

    public void f1(g0 g0Var) {
        this.d0 = g0Var;
    }

    @Override // glide.a_.c_.f6.b
    public void finalize() {
        super.finalize();
    }

    public MediaPlayer g0() {
        p1 p1Var;
        o oVar = this.z;
        if (oVar == null || !(oVar instanceof p1)) {
            o oVar2 = this.y;
            if (oVar2 == null || !(oVar2 instanceof p1)) {
                return null;
            }
            p1Var = (p1) oVar2;
        } else {
            p1Var = (p1) oVar;
            s.f(n1.class.getName() + " call getMediaPlayer return switching media player(About to display)...");
        }
        return p1Var.X();
    }

    public void g1(h0 h0Var) {
        this.e0 = h0Var;
    }

    public List<m1> h0() {
        d4 d4Var = this.u;
        if (d4Var != null) {
            return d4Var.j();
        }
        return null;
    }

    public void h1(i0 i0Var) {
        this.P = i0Var;
        e5 e5Var = this.f75460h;
        if (e5Var != null) {
            e5Var.A = i0Var;
        }
    }

    public long i0() {
        return this.h0;
    }

    public void i1(r0 r0Var) {
        this.W = r0Var;
        g5 g5Var = this.f75459g;
        if (g5Var != null) {
            g5Var.x0(r0Var);
        }
    }

    public m1 j0(float f2, float f3) {
        m1 a2;
        m1 a3 = this.u.a(f2, f3);
        if (a3 != null) {
            return a3;
        }
        g5 g5Var = this.f75459g;
        if (g5Var != null) {
            v D = g5Var.D();
            float f4 = D.f75718a;
            if (f2 >= f4 && f2 <= f4 + D.f75720c) {
                float f5 = D.f75719b;
                if (f3 >= f5 && f3 <= f5 + D.f75721d && this.f75459g.Y() && this.f75459g.U()) {
                    return this.f75459g;
                }
            }
        }
        if (!this.L || (a2 = this.u.a(f2, f3)) == null) {
            return null;
        }
        return a2;
    }

    public void j1(m0 m0Var) {
        this.V = m0Var;
    }

    public void k1(LSODataFormatType lSODataFormatType, LSODataSizeType lSODataSizeType, s0 s0Var) {
        synchronized (this.k0) {
            this.H0 = new k5(this, lSODataFormatType, lSODataSizeType, s0Var);
        }
    }

    public final void l0() {
        synchronized (this.U) {
            List<m1> list = this.U;
            if (list != null && list.size() > 0) {
                this.u.i().clear();
                this.u.j().clear();
                Iterator<m1> iterator2 = this.U.iterator2();
                while (iterator2.getHasNext()) {
                    this.u.c(iterator2.next());
                }
                this.U.clear();
            }
        }
    }

    public void l1(int i2) {
        synchronized (this.k0) {
            if (i2 == 90 || i2 == 180 || i2 == 270) {
                this.G0 = i2;
            } else {
                s.d("out nv21 data only support 90/180/270");
            }
        }
    }

    public void m1(int i2, int i3, SurfaceTexture surfaceTexture, int i4, int i5) {
        s.f(n1.class.getName() + " setDisplaySurface ....");
        if (this.D.get() || !M0.get() || surfaceTexture == null || i2 <= 0 || i3 <= 0 || i4 <= 0 || i5 <= 0) {
            if (surfaceTexture == null) {
                s.d("set surface error.  surfaceTexture is null");
                return;
            }
            s.f(" switchCompSurface method not work  is Running is:" + M0.get());
            return;
        }
        if (i2 == this.f75469q && i3 == this.f75470r && i4 == this.f75464l && i5 == this.f75465m && surfaceTexture == this.v) {
            s.f("all value is same  switchCompSurface method not work ");
            return;
        }
        this.I = surfaceTexture;
        this.E = i2;
        this.F = i3;
        this.G = i4;
        this.H = i5;
        this.D.set(true);
        StringBuilder sb = new StringBuilder("switchCompSurface work . newSurface != this.surface is: ");
        sb.append(this.I != this.v);
        s.f(sb.toString());
    }

    public final void n0() {
        SurfaceTexture surfaceTexture;
        e5 e5Var = this.f75460h;
        if (e5Var != null && (surfaceTexture = e5Var.f75213h) != null && e5Var.f75219n) {
            try {
                e5Var.f75219n = false;
                surfaceTexture.updateTexImage();
                e5Var.f75213h.getTransformMatrix(e5Var.f75211f);
            } catch (Exception e2) {
                e2.printStackTrace();
                s.d("Camera input updateTexImage error. ");
            }
        }
        this.f75472t.q();
        if (c5.r() - this.M <= 100 || this.f75461i == null) {
            return;
        }
        s.c(" update texture force to drawWithFbo one frame time :" + (c5.r() - this.M));
        this.f75461i.c();
    }

    public boolean n1() {
        StringBuilder sb;
        String str;
        if (M0.get()) {
            s.d(n1.class.getName() + "is not released. start last instance");
            M();
        }
        for (int i2 = 0; M0.get() && i2 < 200; i2++) {
            c5.o();
        }
        Thread thread = this.f75458J;
        if (thread != null) {
            try {
                thread.join(LaunchConfig.ACTIVITY_CONSIDERED_RESUME);
                this.f75458J = null;
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
        if (this.f75458J != null) {
            s.f(n1.class.getName() + " start failed  after more time wait. but entry thread always available...");
            return false;
        }
        Thread thread2 = new Thread(this);
        this.f75458J = thread2;
        thread2.start();
        synchronized (this.f75463k) {
            try {
                this.f75463k.wait(3000L);
            } catch (InterruptedException e3) {
                s.e("Camera Runnable wait out.", e3);
            }
        }
        if (this.f75468p) {
            sb = new StringBuilder();
            sb.append(n1.class.getName());
            str = " start success... ";
        } else {
            sb = new StringBuilder();
            sb.append(n1.class.getName());
            str = " start failed maybe OpenGLES context prepare error...";
        }
        sb.append(str);
        s.f(sb.toString());
        return this.f75468p;
    }

    public boolean o0() {
        return this.R.get();
    }

    public void o1(boolean z, u0 u0Var) {
        if (this.C == null) {
            synchronized (this.k0) {
                this.f0 = new i5(this, z, u0Var);
            }
        }
    }

    public boolean p0() {
        return this.B != null;
    }

    public void p1() {
        if (this.C != null) {
            synchronized (this.k0) {
                this.f0 = new j5(this);
            }
        }
    }

    public boolean q0() {
        l4 l4Var = this.B;
        return l4Var != null && l4Var.f75414d.get();
    }

    public boolean r0() {
        return this.C != null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x01bf, code lost:
    
        if (r0 == null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x024c, code lost:
    
        r20.v = null;
        r20.f75459g = null;
        r20.f75458J = null;
        C0();
        E0();
        glide.a_.c_.n1.M0.set(false);
        glide.a_.c_.s.f(glide.a_.c_.n1.class.getName() + " released... ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0278, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0247, code lost:
    
        r0.a();
        r20.f75466n = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0245, code lost:
    
        if (r0 == null) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01b8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: glide.a_.c_.n1.run():void");
    }

    public boolean s0() {
        return this.f75461i != null && M0.get();
    }

    public final void u0() {
        if (this.B != null) {
            o oVar = null;
            for (int i2 = 0; i2 < this.f75472t.m().size(); i2++) {
                o oVar2 = this.f75472t.m().get(i2);
                if (oVar2.j()) {
                    oVar = oVar2.r();
                }
            }
            if (oVar != null) {
                for (int size = this.f75472t.m().size() - 1; size >= 0; size--) {
                    o oVar3 = this.f75472t.m().get(size);
                    if (oVar3 != oVar) {
                        oVar3.y();
                        this.f75472t.m().remove(oVar3);
                    }
                }
                this.f75472t.e(oVar);
                this.z = null;
                this.y = oVar;
                Z();
            }
        }
    }

    public final void w0() {
        LSOGreenMattingType lSOGreenMattingType;
        int i2;
        p1 p1Var;
        p1 p1Var2;
        n0();
        p1 p1Var3 = this.I0;
        if (p1Var3 != null) {
            if (p1Var3.Z() && (p1Var2 = this.I0) != null && !p1Var2.B()) {
                p1 p1Var4 = this.I0;
                this.z = p1Var4;
                B(p1Var4);
                this.I0.V(LSOScaleType.CROP_FILL_COMPOSITION);
                e0 e0Var = this.Q;
                if (e0Var != null) {
                    e0Var.a(this.I0);
                }
                this.I0 = null;
            }
            if (c5.r() - this.J0 > 6000 || ((p1Var = this.I0) != null && p1Var.Y())) {
                s.d("set back ground video path time out. release background layer maybe path is error.");
                this.f75472t.m().remove(this.I0);
                this.I0.y();
                Z();
                this.I0 = null;
                e0 e0Var2 = this.Q;
                if (e0Var2 != null) {
                    e0Var2.onError("set back ground time out...");
                }
            }
        }
        if (this.R.get() && this.S > 0 && System.currentTimeMillis() - this.S > 6500) {
            Z();
        }
        A();
        if (this.Y.get()) {
            LSOGreenMattingType lSOGreenMattingType2 = LSOGreenMattingType.NONE;
            g5 g5Var = this.f75459g;
            if (g5Var != null) {
                lSOGreenMattingType = g5Var.G();
                i2 = this.f75459g.F();
            } else {
                lSOGreenMattingType = lSOGreenMattingType2;
                i2 = 80;
            }
            int indexOf = this.u.i().contains(this.f75459g) ? this.u.i().indexOf(this.f75459g) : 0;
            this.u.f(this.f75459g);
            this.f75467o = this.f75460h.n();
            this.f75459g = null;
            m6 m6Var = this.w;
            if (m6Var != null || (m6Var = this.x) != null) {
                m6Var.e();
            }
            try {
                e5 e5Var = new e5(this.f75471s, this.f75461i, this.f75469q, this.f75470r, this.f75467o, this.a0);
                this.f75460h = e5Var;
                e5Var.k();
                e5 e5Var2 = this.f75460h;
                e5Var2.A = this.P;
                g5 g5Var2 = new g5(this.f75471s, e5Var2, this.f75469q, this.f75470r, this.f75464l, this.f75465m);
                this.f75459g = g5Var2;
                e5 e5Var3 = this.f75460h;
                g5Var2.e(e5Var3.f75209d, e5Var3.f75210e);
                g5 g5Var3 = this.f75459g;
                g5Var3.A = true;
                g5Var3.w0(CloudMediaProviderContract.AlbumColumns.ALBUM_ID_CAMERA);
                g5 g5Var4 = this.f75459g;
                LSOScaleType lSOScaleType = LSOScaleType.CROP_FILL_COMPOSITION;
                g5Var4.C0(lSOScaleType);
                this.f75459g.m(this.f75460h);
                this.f75459g.x0(this.W);
                this.f75459g.f(this.f75469q, this.f75470r, this.f75464l, this.f75465m);
                this.f75460h.k();
                this.f75459g.C0(lSOScaleType);
                this.f75459g.p0(lSOGreenMattingType);
                if (lSOGreenMattingType != lSOGreenMattingType2) {
                    this.f75459g.n0(i2);
                }
                g5 g5Var5 = this.f75459g;
                g5Var5.M = true;
                g5Var5.x0(this.W);
                this.f75460h.A = this.P;
                if (indexOf < 0 || indexOf > this.u.i().size() - 1) {
                    indexOf = 0;
                }
                this.u.i().add(indexOf, this.f75459g);
                this.Y.set(false);
                this.O = false;
                m0 m0Var = this.V;
                if (m0Var != null) {
                    e5 e5Var4 = this.f75460h;
                    m0Var.a(e5Var4.f75209d, e5Var4.f75210e);
                }
            } catch (Exception e2) {
                s.d("Open Camera error." + e2.toString());
            }
        }
        u0();
        y0();
        l0();
    }

    public final void y0() {
        SurfaceTexture surfaceTexture;
        if (!this.D.get() || (surfaceTexture = this.I) == null || this.H <= 0 || this.G <= 0) {
            return;
        }
        if (surfaceTexture != this.v) {
            b5 b5Var = this.w;
            if (b5Var != null) {
                b5Var.h();
                this.w = null;
            }
            b5 b5Var2 = new b5(this.f75466n, new Surface(this.I));
            this.w = b5Var2;
            if (!b5Var2.g()) {
                l6 l6Var = this.f75466n;
                if (l6Var != null) {
                    l6Var.a();
                    this.f75466n = null;
                }
                s.d(n1.class.getName() + " build window surface error.");
                d(1202);
            }
        }
        this.f75469q = this.E;
        this.f75470r = this.F;
        this.f75464l = this.G;
        this.f75465m = this.H;
        this.w.e();
        LSONativeShaderLib.gxo2(this.f75464l, this.f75465m);
        a7.i();
        a7.r(16384);
        synchronized (this.u) {
            Iterator<m1> iterator2 = this.u.i().iterator2();
            while (iterator2.getHasNext()) {
                iterator2.next().f(this.f75469q, this.f75470r, this.f75464l, this.f75465m);
            }
        }
        this.D.set(false);
    }

    public final long z0() {
        long j2 = this.j0;
        long r2 = c5.r() * 1000;
        if (j2 != -1) {
            return r2 - this.j0;
        }
        this.j0 = r2;
        return 0L;
    }
}
