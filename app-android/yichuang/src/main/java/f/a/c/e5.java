package f.a.c;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.os.Build;
import android.util.DisplayMetrics;
import com.LanSongSDK.box.LSOAIMattingType;
import com.LanSongSDK.box.LSOCameraSizeType;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e5 extends i4 implements Camera.AutoFocusCallback {
    public static LSOCameraSizeType H = LSOCameraSizeType.TYPE_1080P;
    public i0 A;
    public boolean B;
    public f C;
    public LSOAIMattingType D;
    public AtomicBoolean E;
    public boolean F;
    public AtomicBoolean G;

    /* renamed from: d, reason: collision with root package name */
    public int f435d;

    /* renamed from: e, reason: collision with root package name */
    public int f436e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f437f;
    public int g;
    public SurfaceTexture h;
    public h i;
    public Object j;
    public int k;
    public Camera l;
    public u6 m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public Context r;
    public int s;
    public AtomicBoolean t;
    public boolean u;
    public int v;
    public int w;
    public j6 x;
    public AtomicBoolean y;
    public b6 z;

    public e5(Context context, u6 u6Var, int i, int i2, boolean z, int i3) {
        super("Camera");
        this.f437f = new float[16];
        this.g = -1;
        this.i = null;
        this.j = new Object();
        this.n = false;
        this.s = -1;
        this.t = new AtomicBoolean(false);
        this.u = false;
        this.v = 0;
        this.w = -1;
        this.y = new AtomicBoolean(false);
        this.B = false;
        this.C = null;
        this.D = LSOAIMattingType.NONE;
        this.E = new AtomicBoolean(false);
        this.F = false;
        this.G = new AtomicBoolean(false);
        this.r = context;
        this.o = i3;
        this.k = z ? 1 : 0;
        this.l = Camera.open(z ? 1 : 0);
        this.p = i;
        this.q = i2;
        this.m = u6Var;
        this.u = false;
        e(i, i2);
        this.x = new j6();
    }

    public static int d(Camera.Parameters parameters, int i) {
        List<Integer> supportedPreviewFrameRates = parameters.getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates == null || supportedPreviewFrameRates.size() == 0 || supportedPreviewFrameRates.contains(Integer.valueOf(i))) {
            return i;
        }
        if (i >= 25 && supportedPreviewFrameRates.contains(30)) {
            return 30;
        }
        if (i >= 20) {
            if (supportedPreviewFrameRates.contains(25)) {
                return 25;
            }
            if (supportedPreviewFrameRates.contains(20)) {
                return 20;
            }
        }
        int intValue = supportedPreviewFrameRates.get(0).intValue();
        for (int i2 = 1; i2 < supportedPreviewFrameRates.size(); i2++) {
            int intValue2 = supportedPreviewFrameRates.get(i2).intValue();
            if (Math.abs(i - intValue2) < Math.abs(i - intValue)) {
                intValue = intValue2;
            }
        }
        if (intValue > 30) {
            return 30;
        }
        if (intValue < 15) {
            return 15;
        }
        return intValue;
    }

    public static void f(Context context, int i, int i2) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i3 = Build.VERSION.SDK_INT;
        H = (i3 < 30 && ((displayMetrics.widthPixels * displayMetrics.heightPixels <= 2073600 && i * i2 <= 2073600) || i3 != 29) && !t6.a().a) ? LSOCameraSizeType.TYPE_720P : LSOCameraSizeType.TYPE_1080P;
    }

    public static /* synthetic */ boolean h(e5 e5Var) {
        e5Var.n = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    @Override // f.a.c.i4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f.a.c.b6 a() {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.t
            boolean r0 = r0.get()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L13
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.t
            r0.set(r2)
            r15.v = r2
            goto Lb8
        L13:
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.y
            boolean r0 = r0.get()
            if (r0 == 0) goto Lb8
            int r0 = r15.v
            int r0 = r0 + r1
            r15.v = r0
            r3 = 15
            r4 = -1
            if (r0 > r3) goto L29
            int r0 = r15.w
            if (r0 != r4) goto Lb8
        L29:
            f.a.c.i0 r0 = r15.A
            if (r0 == 0) goto L36
            boolean r3 = r15.B
            if (r3 == 0) goto L36
            r15.B = r2
            r0.a()
        L36:
            int r0 = r15.v
            r3 = 20
            if (r0 >= r3) goto L4c
            f.a.c.f r0 = r15.C
            if (r0 == 0) goto L47
            f.a.a.a r0 = r0.a
            if (r0 == 0) goto L47
            r0.b()
        L47:
            f.a.c.j6 r0 = r15.x
            r0.b()
        L4c:
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.E     // Catch: java.lang.Exception -> L98
            boolean r0 = r0.get()     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto L98
            f.a.c.f r0 = r15.C     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto L98
            boolean r0 = f.a.a.b.c()     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto L98
            f.a.c.j6 r0 = r15.x     // Catch: java.lang.Exception -> L98
            r0.b()     // Catch: java.lang.Exception -> L98
            long r5 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L98
            f.a.c.f r0 = r15.C     // Catch: java.lang.Exception -> L98
            int r9 = r15.g     // Catch: java.lang.Exception -> L98
            float[] r10 = r15.f437f     // Catch: java.lang.Exception -> L98
            boolean r11 = r15.n()     // Catch: java.lang.Exception -> L98
            int r13 = r15.f435d     // Catch: java.lang.Exception -> L98
            int r14 = r15.f436e     // Catch: java.lang.Exception -> L98
            f.a.a.a r7 = r0.a     // Catch: java.lang.Exception -> L98
            if (r7 == 0) goto L80
            r8 = 1
            r12 = 1
            int r0 = r7.d(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L98
            goto L81
        L80:
            r0 = -1
        L81:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L98
            java.lang.String r8 = "LSOCameraCamLayer segmentTextureOnGPU "
            r7.<init>(r8)     // Catch: java.lang.Exception -> L98
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L98
            long r8 = r8 - r5
            r7.append(r8)     // Catch: java.lang.Exception -> L98
            java.lang.String r5 = r7.toString()     // Catch: java.lang.Exception -> L98
            f.a.c.s.c(r5)     // Catch: java.lang.Exception -> L98
            goto L99
        L98:
            r0 = -1
        L99:
            if (r0 != r4) goto Lb2
            f.a.c.j6 r5 = r15.x
            int r6 = r15.g
            int r7 = r15.f435d
            int r8 = r15.f436e
            boolean r9 = r15.n()
            int r10 = r15.p
            int r11 = r15.q
            int r0 = r5.a(r6, r7, r8, r9, r10, r11)
            r15.s = r0
            goto Lb4
        Lb2:
            r15.s = r4
        Lb4:
            r15.w = r0
            r15.v = r3
        Lb8:
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.y
            r0.set(r2)
            f.a.c.b6 r0 = r15.z
            if (r0 != 0) goto Lce
            f.a.c.b6 r0 = new f.a.c.b6
            int r2 = r15.w
            int r3 = r15.f435d
            int r4 = r15.f436e
            r0.<init>(r2, r3, r4)
            r15.z = r0
        Lce:
            f.a.c.b6 r0 = r15.z
            int r2 = r15.w
            r0.a = r2
            r0.f415f = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.c.e5.a():f.a.c.b6");
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.G.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.G.set(true);
        m();
        GLES20.glDeleteTextures(1, new int[]{this.g}, 0);
        j6 j6Var = this.x;
        if (j6Var != null) {
            j6Var.b();
            this.x = null;
        }
        f fVar = this.C;
        if (fVar != null) {
            f.a.a.a aVar = fVar.a;
            if (aVar != null) {
                aVar.e();
                fVar.a = null;
            }
            this.C = null;
        }
        SurfaceTexture surfaceTexture = this.h;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.h = null;
        }
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        while (true) {
            Camera.Parameters parameters = this.l.getParameters();
            if (parameters.getSupportedFocusModes().contains("continuous-picture")) {
                parameters.setFocusMode("continuous-picture");
            }
            s.f("setFocusModes: " + parameters.getFocusMode());
            int d2 = d(parameters, this.o);
            parameters.setPreviewFrameRate(d2);
            parameters.setExposureCompensation(0);
            s.f("camera parameter set frame rate is :".concat(String.valueOf(d2)));
            Camera.Size size = null;
            if (this.q > this.p) {
                int i5 = i2;
                i2 = i;
                i = i5;
            }
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            try {
                if (H == LSOCameraSizeType.TYPE_1080P) {
                    size = c5.c(i, i2, supportedPreviewSizes);
                } else if (H == LSOCameraSizeType.TYPE_720P) {
                    size = c5.j(i, i2, supportedPreviewSizes);
                } else if (H == LSOCameraSizeType.TYPE_640P) {
                    size = c5.m(i, i2, supportedPreviewSizes);
                }
                if (size == null) {
                    Iterator<Camera.Size> it = supportedPreviewSizes.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Camera.Size next = it.next();
                        if (next.width == 1280 && next.height == 720) {
                            s.f("force camera size is 720P.");
                            size = next;
                            break;
                        }
                    }
                }
                if (size == null || (i3 = size.width) <= 0 || (i4 = size.height) <= 0) {
                    s.k("find camera  size is error. return null");
                } else {
                    this.f435d = i4;
                    this.f436e = i3;
                    s.f("get camera use size: " + size.width + " x " + size.height + " want size: " + i + " x " + i2 + "; type: " + H + " ; model:" + Build.MODEL);
                    parameters.setPreviewSize(size.width, size.height);
                    this.l.setParameters(parameters);
                }
                int i6 = size.height;
                this.f435d = i6;
                int i7 = size.width;
                this.f436e = i7;
                parameters.setPreviewSize(i7, i6);
                this.l.setParameters(parameters);
                return;
            } catch (Exception e2) {
                s.e("find camera size error.", e2);
                LSOCameraSizeType lSOCameraSizeType = H;
                if (this.u) {
                    s.d("camera not find this camera size :" + H);
                    return;
                }
                H = LSOCameraSizeType.TYPE_720P;
                this.u = true;
                s.f("find camera size error. your set is " + lSOCameraSizeType + " switch to " + H);
                i = this.p;
                i2 = this.q;
            }
        }
    }

    public final void g(LSOAIMattingType lSOAIMattingType) {
        AtomicBoolean atomicBoolean;
        boolean z;
        LSOAIMattingType lSOAIMattingType2 = LSOAIMattingType.AI_MATTING;
        s.f(lSOAIMattingType == lSOAIMattingType2 ? "setAIMattingType is LSOAIMattingType.AI_MATTING start ai matting..." : "setAIMattingType is LSOAIMattingType.NONE. stop ai matting...");
        this.D = lSOAIMattingType;
        if (lSOAIMattingType != lSOAIMattingType2) {
            atomicBoolean = this.E;
            z = false;
        } else {
            if (this.C == null) {
                this.C = new f();
            }
            atomicBoolean = this.E;
            z = true;
        }
        atomicBoolean.set(z);
    }

    public final void k() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        this.g = iArr[0];
        this.h = new SurfaceTexture(this.g);
        l();
        this.h.setOnFrameAvailableListener(new f5(this));
        this.v = 20;
    }

    public final void l() {
        try {
            this.l.setPreviewTexture(this.h);
        } catch (IOException e2) {
            s.d("camera start preview error. ".concat(String.valueOf(e2)));
        }
        this.l.startPreview();
        this.l.setDisplayOrientation(90);
        h hVar = this.i;
        if (hVar != null) {
            hVar.a = null;
            this.i = null;
        }
        h hVar2 = new h(this.r, this.l, n());
        this.i = hVar2;
        hVar2.a(this.p, this.q);
        this.y.set(false);
        s.f("ZSCameraInput start preview...");
    }

    public final void m() {
        synchronized (this) {
            Camera camera = this.l;
            if (camera != null) {
                camera.stopPreview();
                this.l.setPreviewCallback(null);
                this.l.release();
                s.f("camera release ...");
                this.l = null;
                h hVar = this.i;
                if (hVar != null) {
                    hVar.a = null;
                    this.i = null;
                }
            }
        }
    }

    public final boolean n() {
        return this.k == 1;
    }

    public final boolean o() {
        if (!this.F) {
            return true;
        }
        this.F = false;
        this.l = Camera.open(this.k);
        this.u = false;
        e(this.p, this.q);
        l();
        return true;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        if (z) {
            this.l.cancelAutoFocus();
        }
    }
}
