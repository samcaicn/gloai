package com.ss.avframework.livestreamv2.a;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import com.ss.android.ttvecamera.TECameraCapture;
import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ttvecamera.TEFrameRateRange;
import com.ss.android.ttvecamera.TELogUtils;
import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.provider.TECameraProvider;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.a.d;
import com.ss.avframework.livestreamv2.k.e;
import com.ss.avframework.livestreamv2.q;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.avframework.utils.h;
import com.ss.ttm.player.MediaPlayer;
import com.ttnet.org.chromium.net.NetError;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: CameraVideoCapturer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends com.ss.avframework.capture.a.a implements com.ss.avframework.livestreamv2.b.a {
    public static String i = "cameraRhythmAlgorithmParamType";
    public static String j = "algorithmRhythmType";
    static final /* synthetic */ boolean m = true;
    private long A;
    private boolean B;
    private float[] C;
    private final Object D;
    private final Object E;
    private int[] F;
    private com.ss.avframework.buffer.a G;
    private GlRenderDrawer H;
    private Bundle I;
    private int J;
    private int K;
    private int L;
    private int M;
    private int N;
    private int O;
    private boolean P;
    private TELogUtils.ILog Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private q W;
    private int X;
    private int Y;
    private int Z;
    private boolean aa;
    private boolean ab;
    private int ac;
    private volatile int ad;
    private volatile int ae;
    private JSONObject af;
    private String ag;
    private volatile int ah;
    private int ai;
    private int aj;
    private int ak;
    private int al;
    private boolean am;
    private boolean an;
    private e.a[] ao;
    private com.ss.avframework.buffer.a ap;
    private GlRenderDrawer aq;
    private int ar;
    private volatile boolean as;
    private TECameraFrame at;
    private Bundle au;
    private TECameraAlgorithmParam av;
    TECameraProvider.CaptureListener l;
    private Context n;
    private int o;
    private TECameraCapture p;
    private TECameraSettings q;
    private d.a r;
    private SurfaceTexture s;
    private h.d t;
    private Handler u;
    private int v;
    private boolean w;
    private boolean x;
    private int y;
    private int z;
    public static int k = TECameraAlgorithmParam.TECameraAlgorithmType.TE_CAMERA_ALGORITHM_TYPE_RHYTHMIC_MOTION;
    private static final Map<String, Bundle> aw = new HashMap();

    private void a(int i2, int i3, int i4, int i5) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
    }

    public void a(JSONObject jSONObject) {
    }

    /* compiled from: CameraVideoCapturer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    class a implements TECameraCapture.CameraObserver {
        private WeakReference<Object> b;

        public a(WeakReference<Object> weakReference) {
            this.b = weakReference;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.os.Handler r17, boolean r18, com.ss.avframework.capture.a.d.a r19, android.content.Context r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.a.b.<init>(android.os.Handler, boolean, com.ss.avframework.capture.a.d$a, android.content.Context, int, android.os.Bundle):void");
    }

    public boolean a(final GlRenderDrawer glRenderDrawer, final com.ss.avframework.buffer.a aVar) {
        final boolean[] zArr = {false};
        h.a(this.u, new Runnable() { // from class: com.ss.avframework.livestreamv2.a.b.3
            @Override // java.lang.Runnable
            public void run() {
                com.ss.avframework.buffer.a aVar2;
                if (b.this.o <= 0 || glRenderDrawer == null || (aVar2 = aVar) == null || aVar2.c() <= 0) {
                    return;
                }
                if (aVar.a() != b.this.a || aVar.b() != b.this.b) {
                    try {
                        aVar.a(b.this.a, b.this.b);
                    } catch (Exception e2) {
                        AVLog.d("CameraVideoCapturer", "frameBuffer setSize failed (" + e2.getMessage() + ") w " + b.this.a + " h " + b.this.b);
                        return;
                    }
                }
                Matrix a2 = com.ss.avframework.opengl.e.a(b.this.C);
                if (b.this.h()) {
                    b.this.y = 0;
                    if (b.this.z != 1 && b.this.z != 3) {
                        if (b.this.z == 2) {
                            b.this.y = 180;
                        }
                    } else {
                        b bVar = b.this;
                        bVar.y = (bVar.z - 2) * 90;
                        b bVar2 = b.this;
                        bVar2.y = (bVar2.y + 180) % MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_DEMUXER_STALL;
                    }
                }
                if (b.this.y != 0) {
                    Matrix matrix = new Matrix();
                    matrix.reset();
                    matrix.preTranslate(0.5f, 0.5f);
                    matrix.preRotate(-b.this.y);
                    matrix.preTranslate(-0.5f, -0.5f);
                    if (a2 != null) {
                        if (b.this.h()) {
                            matrix.postConcat(a2);
                        } else {
                            matrix.preConcat(a2);
                        }
                    }
                    a2 = matrix;
                }
                AVLog.f("CameraVideoCapturer", "CopyFrame CameraType " + b.this.q.mCameraType + " mRotation " + b.this.y + " dpyRotation " + b.this.z);
                float[] a3 = com.ss.avframework.opengl.e.a(a2);
                try {
                    GLES20.glBindFramebuffer(36160, aVar.c());
                    glRenderDrawer.b(b.this.o, null, a3, 0, 0, b.this.a, b.this.b);
                    GLES20.glFlush();
                    GLES20.glBindFramebuffer(36160, 0);
                    GlUtil.a("CameraVideoCapturer.copyCurrentFrame");
                    zArr[0] = true;
                } catch (Exception e3) {
                    AVLog.h("CameraVideoCapturer", "copyCurrentFrame error: " + e3.toString());
                }
            }
        });
        return zArr[0];
    }

    @Override // com.ss.avframework.capture.a.a, com.ss.avframework.capture.a.d
    public void a(int i2, int i3, int i4) {
        AVLog.e("CameraVideoCapturer", "start(" + i2 + ", " + i3 + ", " + i4 + ")");
        this.a = i2;
        this.b = i3;
        m();
        this.O = Math.min(i2, i3);
        this.N = Math.max(i2, i3);
        this.c = i4;
        synchronized (this.D) {
            if (this.p != null) {
                this.q = new TECameraSettings(this.n, this.J, this.N, this.O);
                int i5 = this.ai;
                if (i5 > 0 && i5 <= 30 && this.c > 0 && this.c <= 30 && this.ai <= this.c) {
                    this.q.mFPSRange = new TEFrameRateRange(this.ai, this.c);
                } else {
                    this.q.mFPSRange = new TEFrameRateRange(this.c < 30 ? this.c : this.q.mFPSRange.min, this.c);
                }
                boolean z = true;
                if (this.aj == 1) {
                    this.q.mCameraFrameRateStrategy = 0;
                } else {
                    this.q.mCameraFrameRateStrategy = 3;
                }
                this.q.mFacing = this.v;
                TECameraSettings tECameraSettings = this.q;
                int i6 = this.ak;
                if (i6 == -1) {
                    i6 = tECameraSettings.mRequiredCameraLevel;
                }
                tECameraSettings.mRequiredCameraLevel = i6;
                TECameraSettings tECameraSettings2 = this.q;
                int i7 = this.al;
                if (i7 == -1) {
                    i7 = tECameraSettings2.mMode;
                }
                tECameraSettings2.mMode = i7;
                this.q.mEnableFallBack = this.ab;
                this.q.mRetryCnt = this.K;
                this.q.mCamera2RetryCnt = this.K;
                this.q.mRetryStartPreviewCnt = this.L;
                this.q.mIsForceCloseCamera = this.P;
                this.q.mIsCameraOpenCloseSync = this.R;
                TECameraSettings tECameraSettings3 = this.q;
                if (this.X != 1) {
                    z = false;
                }
                tECameraSettings3.mEnableStabilization = z;
                this.q.mEnableWideFOV = this.aa;
                this.q.mEnableOpenCamera1Opt = this.S;
                this.q.mExtParameters.putBoolean("enableFrontFacingVideoContinueFocus", this.am);
                this.q.mExtParameters.putInt("useCameraFaceDetect", this.Z);
                this.q.mExtParameters.putBoolean("enablePreviewTemplate", this.an);
                b(false);
                this.A = TimeUtils.b();
                this.B = false;
                int a2 = com.ss.avframework.livestreamv2.k.a.a(this.p, this.q);
                AVLog.b(4, "CameraVideoCapturer", "TECameraCapture: " + this.p + " connect, CameraVideoCapturer: " + this, null);
                if (a2 != 0) {
                    this.r.a(a2, new Exception("Capture connect failed(" + a2 + ")"));
                }
            } else {
                this.r.a(NetError.ERR_CERT_NO_REVOCATION_MECHANISM, new Exception("Capture already release"));
            }
        }
    }

    @Override // com.ss.avframework.capture.a.a, com.ss.avframework.capture.a.d
    public synchronized void c() {
        this.t.a();
        synchronized (this.D) {
            TECameraCapture tECameraCapture = this.p;
            this.p = null;
            this.au = null;
            this.av = null;
            if (tECameraCapture != null) {
                long currentTimeMillis = System.currentTimeMillis();
                try {
                    com.ss.avframework.livestreamv2.k.a.a(tECameraCapture);
                    tECameraCapture.stop();
                    String str = "Close TECamera: " + tECameraCapture + " cost time " + (System.currentTimeMillis() - currentTimeMillis) + " ms";
                    AVLog.f("CameraVideoCapturer", str);
                    AVLog.b(6, "CameraVideoCapturer", str, null);
                } catch (Throwable th) {
                    String str2 = "Close TECamera fail. cost time " + (System.currentTimeMillis() - currentTimeMillis) + " ms";
                    AVLog.c(6, "CameraVideoCapturer", str2, th);
                    AVLog.b(6, "CameraVideoCapturer", str2, th);
                }
                TECameraSettings tECameraSettings = this.q;
                if (tECameraSettings != null) {
                    tECameraSettings.clean();
                }
            }
        }
    }

    public void f() {
        try {
            this.t.a();
            AVLog.e("CameraVideoCapturer", "switchCamera");
            if (this.p == null) {
                this.r.a(NetError.ERR_CERT_UNABLE_TO_CHECK_REVOCATION, new Exception("Capture already release"));
                return;
            }
            int i2 = 1;
            if (i() != 1) {
                AVLog.h("CameraVideoCapturer", "Camera no ready.");
                return;
            }
            boolean g2 = g();
            this.Y = this.Y != 0 ? 1 : 0;
            this.X = this.X != 0 ? 1 : 0;
            if (g2) {
                this.Y = NetError.ERR_CONNECTION_RESET;
            }
            if (!h()) {
                this.Y = -100;
                this.X = -100;
            }
            if (!g2) {
                i2 = this.Y == 1 ? 2 : 0;
            }
            this.v = i2;
            b(false);
            com.ss.avframework.livestreamv2.k.a.a(this.p, this.v);
        } catch (Throwable unused) {
            this.u.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.b.4
                @Override // java.lang.Runnable
                public void run() {
                    b.this.f();
                }
            });
        }
    }

    public boolean g() {
        return this.v != 1;
    }

    public boolean h() {
        return this.J != 1;
    }

    private void b(boolean z) {
        StringBuilder sb;
        try {
            if (z) {
                sb = new StringBuilder();
                sb.append(this.q.mCameraType);
                sb.append("_");
                sb.append(this.q.mFacing);
            } else {
                sb = new StringBuilder();
                sb.append(this.J);
                sb.append("_");
                sb.append(this.v);
            }
            String sb2 = sb.toString();
            Map<String, Bundle> map = aw;
            if (((Bundle) ZeusTransformUtils.preCheckCast(map.get(sb2), Bundle.class, "com.byted.broadcast.lite")) == null) {
                if (!z) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putString("camera_support_fps_range", "");
                this.p.queryFeatures(bundle);
                this.p.getCameraAllFeatures(this.n, bundle);
                map.put(sb2, bundle);
            } else if (z) {
                return;
            }
            Bundle bundle2 = (Bundle) ZeusTransformUtils.preCheckCast(map.get(sb2), Bundle.class, "com.byted.broadcast.lite");
            if (bundle2 == null) {
                AVLog.h("CameraVideoCapturer", "CAMERA_FEATURES[\"" + sb2 + "\"] is null.");
                return;
            }
            AVLog.g("CameraVideoCapturer", "Feature of " + sb2 + "(type_facing): " + bundle2);
            b(z, bundle2);
            c(z, bundle2);
        } catch (Exception e2) {
            AVLog.c(6, "CameraVideoCapturer", "queryFeatures fail. ", e2);
        }
    }

    private void b(boolean z, Bundle bundle) {
        try {
            int i2 = this.ac;
            if (i2 <= 0) {
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("camera_support_fps_range");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                TEFrameRateRange tEFrameRateRange = this.q.mFPSRange;
                String str = "";
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    TEFrameRateRange tEFrameRateRange2 = (TEFrameRateRange) ZeusTransformUtils.preCheckCast(it.next(), TEFrameRateRange.class, "com.byted.broadcast.lite");
                    int i3 = tEFrameRateRange2.max / tEFrameRateRange2.fpsUnitFactor;
                    int i4 = tEFrameRateRange2.min / tEFrameRateRange2.fpsUnitFactor;
                    if (i3 >= i2 && a(tEFrameRateRange2, tEFrameRateRange) < 0) {
                        tEFrameRateRange = new TEFrameRateRange(i4, i3);
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append(str.isEmpty() ? "" : ", ");
                    sb.append("(");
                    sb.append(i4);
                    sb.append(", ");
                    sb.append(i3);
                    sb.append(")");
                    str = sb.toString();
                }
                if (a(tEFrameRateRange, this.q.mFPSRange) != 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Dest fps: ");
                    sb2.append(this.ac);
                    sb2.append(". Fps range list: [");
                    sb2.append(str);
                    sb2.append("]. mCapture.setPreviewFpsRange(");
                    sb2.append(tEFrameRateRange.min);
                    sb2.append(", ");
                    sb2.append(tEFrameRateRange.max);
                    sb2.append(")");
                    sb2.append(z ? " after " : " before ");
                    sb2.append("open camera.");
                    AVLog.g("CameraVideoCapturer", sb2.toString());
                    synchronized (this.D) {
                        this.q.mFPSRange = tEFrameRateRange;
                        if (z) {
                            this.p.setPreviewFpsRange(tEFrameRateRange);
                        }
                        this.c = tEFrameRateRange.max;
                    }
                    return;
                }
                return;
            }
            AVLog.h("CameraVideoCapturer", "TECameraCapture query CAMERA_SUPPORT_FPS_RANGE get null.");
        } catch (Exception unused) {
        }
    }

    private void c(boolean z, Bundle bundle) {
        try {
            if (this.Y == 1 || this.X == 1) {
                boolean z2 = bundle.getBoolean("device_support_wide_angle");
                if (this.Y != 1 || z2) {
                    return;
                }
                this.Y = -1;
            }
        } catch (Exception unused) {
        }
    }

    private int a(TEFrameRateRange tEFrameRateRange, TEFrameRateRange tEFrameRateRange2) {
        TEFrameRateRange tEFrameRateRange3 = (TEFrameRateRange) ZeusTransformUtils.wrapperContextForParams(tEFrameRateRange, TEFrameRateRange.class, "com.byted.broadcast.lite");
        TEFrameRateRange tEFrameRateRange4 = (TEFrameRateRange) ZeusTransformUtils.wrapperContextForParams(tEFrameRateRange2, TEFrameRateRange.class, "com.byted.broadcast.lite");
        int i2 = tEFrameRateRange3.max / tEFrameRateRange3.fpsUnitFactor;
        int i3 = tEFrameRateRange3.min / tEFrameRateRange3.fpsUnitFactor;
        int i4 = tEFrameRateRange4.max / tEFrameRateRange4.fpsUnitFactor;
        return i2 != i4 ? i2 - i4 : i3 - (tEFrameRateRange4.min / tEFrameRateRange4.fpsUnitFactor);
    }

    @Override // com.ss.avframework.capture.a.d
    public float e() {
        q qVar = this.W;
        if (qVar != null) {
            return qVar.b();
        }
        return 0.0f;
    }

    @Override // com.ss.avframework.capture.a.a, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public synchronized void a() {
        if (this.u != null) {
            c();
            this.u.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.a.b.5
                @Override // java.lang.Runnable
                public void run() {
                    b.this.l = null;
                    if (b.this.s != null) {
                        b.this.s.release();
                        b.this.s = null;
                    }
                    b.this.n();
                    if (b.this.ap != null) {
                        b.this.ap.e();
                        b.this.ap = null;
                    }
                    if (b.this.aq != null) {
                        b.this.aq.a();
                        b.this.aq = null;
                    }
                    if (b.this.F[0] > 0) {
                        GLES20.glDeleteTextures(b.this.F.length, b.this.F, 0);
                        b.this.F = new int[]{0, 0, 0};
                    }
                    if (b.this.H != null) {
                        b.this.H.a();
                        b.this.H = null;
                    }
                    if (b.this.G != null) {
                        b.this.G.e();
                        b.this.G = null;
                    }
                }
            });
        }
        this.n = ZeusTransformUtils.wrapperContext(null, "com.byted.broadcast.lite");
        this.W = null;
        super.a();
    }

    @Override // com.ss.avframework.capture.a.a
    public void d() {
        this.t.a();
        this.f455e = true;
        if (this.f454d == 1 && this.w) {
            b(TimeUtils.b());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i2, int i3) {
        this.ad = i2;
        this.ae = i3;
        m();
    }

    private void m() {
        String str = this.ag;
        if (!(str != null && (str.equals("linear_mipmap_linear") || this.ag.equals("linear_mipmap_nearest") || this.ag.equals("nearest_mipmap_nearest") || this.ag.equals("nearest_mipmap_linear")))) {
            this.ah = 0;
            return;
        }
        if (this.a <= 0 || this.b <= 0 || this.ad <= 0 || this.ae <= 0) {
            this.ah = -1;
        } else {
            this.ah = (this.a <= (this.ad << 1) || this.b <= (this.ae << 1)) ? -2 : 1;
        }
    }

    private boolean b(int i2, int i3, int i4) {
        if (this.ah <= 0) {
            return false;
        }
        if (this.G == null) {
            com.ss.avframework.buffer.a aVar = new com.ss.avframework.buffer.a(6408);
            this.G = aVar;
            GLES20.glBindTexture(3553, aVar.d());
            GLES20.glTexParameterf(3553, 10241, GlUtil.c(this.ag));
            if (Build.VERSION.SDK_INT >= 18) {
                GLES20.glTexParameteri(3553, 33084, 0);
                GLES20.glTexParameteri(3553, 33085, 4);
            }
            GLES20.glBindTexture(3553, 0);
        }
        if (i3 != this.G.a() || i4 != this.G.b()) {
            this.G.a(i3, i4);
            GLES20.glBindTexture(3553, this.G.d());
            GLES20.glGenerateMipmap(3553);
            GLES20.glBindTexture(3553, 0);
        }
        if (this.H == null) {
            this.H = new GlRenderDrawer();
        }
        GLES20.glBindFramebuffer(36160, this.G.c());
        this.H.b(i2, null, null, 0, 0, i3, i4);
        GLES20.glFlush();
        GlUtil.a("checkGenerateMipmap drawOes");
        GLES20.glBindTexture(3553, this.G.d());
        GLES20.glGenerateMipmap(3553);
        GLES20.glBindTexture(3553, 0);
        GLES20.glBindFramebuffer(36160, 0);
        GlUtil.a("checkGenerateMipmap glGenerateMipmap");
        return true;
    }

    private void b(long j2) {
        int i2;
        int i3;
        com.ss.avframework.buffer.a aVar;
        if (this.f454d != 1 || !this.w || !this.f455e) {
            StringBuilder sb = new StringBuilder();
            sb.append("mStatus ");
            sb.append(this.f454d);
            sb.append(", !mNewTexture ");
            sb.append(!this.w);
            sb.append(", !mBufferAlreadyReturn");
            sb.append(true ^ this.f455e);
            String sb2 = sb.toString();
            AVLog.a(5, "CameraVideoCapturer", "CameraVideoCapturer.tryDeliverFrame return: " + sb2, null, "CameraVideoCapturer.java:tryDeliverFrame1: " + sb2, 10000);
            return;
        }
        boolean z = false;
        this.w = false;
        try {
            this.s.updateTexImage();
            if (this.x && !h()) {
                this.x = false;
                return;
            }
            this.s.getTransformMatrix(this.C);
            a(this.o, this.N, this.O, this.c);
            if (b(this.o, this.N, this.O) && (aVar = this.G) != null && aVar.d() > 0) {
                z = true;
            }
            if (this.as) {
                this.at = this.p.processAlgorithm(this.at);
                z = true;
            }
            if (h()) {
                Matrix matrix = new Matrix();
                matrix.preTranslate(0.5f, 0.5f);
                matrix.preRotate(this.y);
                matrix.preScale(this.f456f ? -1.0f : 1.0f, this.f457g ? -1.0f : 1.0f);
                matrix.preTranslate(-0.5f, -0.5f);
                matrix.postConcat(com.ss.avframework.opengl.e.a(this.C));
                if (z) {
                    i3 = this.as ? this.at.getTextureID() : this.G.d();
                } else {
                    i3 = this.o;
                }
                a(i3, !z, this.a, this.b, matrix, this.s.getTimestamp() / 1000, null, j2);
                return;
            }
            if (z) {
                i2 = this.as ? this.at.getTextureID() : this.G.d();
            } else {
                i2 = this.o;
            }
            a(i2, !z, this.N, this.O, this.y, this.C, this.s.getTimestamp() / 1000, null, j2);
        } catch (Throwable th) {
            AVLog.a(6, "CameraVideoCapturer", th.getMessage(), null, "CameraVideoCapturer.java:tryDeliverFrame2", 10000);
        }
    }

    @Override // com.ss.avframework.capture.a.d
    public int a(VideoFrame.Buffer buffer, int i2, int i3, int i4, long j2) {
        return super.a((VideoFrame.Buffer) ZeusTransformUtils.wrapperContextForParams(buffer, VideoFrame.Buffer.class, "com.byted.broadcast.lite"), i2, i3, i4, j2);
    }

    @Override // com.ss.avframework.livestreamv2.b.a
    public float j() {
        return e();
    }

    @Override // com.ss.avframework.livestreamv2.b.a
    public JSONObject k() {
        int i2;
        if (this.af == null) {
            this.af = new JSONObject();
        }
        synchronized (this.af) {
            try {
                this.af.put("real_camera_type", this.J);
                int i3 = this.X;
                if (i3 != 0) {
                    this.af.put("stabilization", i3);
                } else {
                    this.af.remove("stabilization");
                }
                int i4 = this.Y;
                if (i4 != 0) {
                    this.af.put("wide_angle", i4);
                    this.af.put("camera_facing", this.v);
                } else {
                    this.af.remove("wide_angle");
                    this.af.remove("camera_facing");
                }
                int i5 = this.Z;
                if (i5 > 0 && i5 < 4) {
                    this.af.put("face_ae", i5);
                } else {
                    this.af.remove("face_ae");
                }
                int i6 = this.q.mFPSRange.max / this.q.mFPSRange.fpsUnitFactor;
                int i7 = this.q.mFPSRange.min / this.q.mFPSRange.fpsUnitFactor;
                this.af.put("fps_range", "(" + i7 + ", " + i6 + ")");
                i2 = this.ah;
            } catch (Exception unused) {
            }
            if (i2 != -2 && i2 != -1) {
                if (i2 == 0) {
                    this.af.remove("mipmap");
                } else if (i2 != 1) {
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(this.ah == 1 ? this.ag : Integer.valueOf(this.ah));
            sb.append(":");
            sb.append(this.a);
            sb.append(",");
            sb.append(this.b);
            sb.append("->");
            sb.append(this.ad);
            sb.append(",");
            sb.append(this.ae);
            this.af.put("mipmap", sb.toString());
        }
        return this.af;
    }

    public int l() {
        TECameraSettings tECameraSettings = this.q;
        if (tECameraSettings == null || tECameraSettings.mFPSRange.fpsUnitFactor <= 0) {
            return 0;
        }
        return this.q.mFPSRange.max / this.q.mFPSRange.fpsUnitFactor;
    }

    public void a(boolean z, Bundle bundle) {
        this.as = z;
        this.au = bundle;
    }
}
