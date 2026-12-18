package com.luxin.yichuang.view.langsong;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.reflect.TypeToken;
import com.luxin.yichuang.R;
import com.luxin.yichuang.pop.LocusAnimPop;
import com.luxin.yichuang.template.db.entity.BgBean;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.view.LocusView;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.a_.c_.d0;
import glide.a_.c_.m1;
import glide.a_.c_.u;
import glide.a_.c_.v;
import glide.a_.c_.v0;
import glide.a_.c_.y0;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class LSOLayerTouchViewCustom extends View {
    public static int j0 = 0;
    public static int k0 = 1;
    public static int l0 = 2;
    public static int m0 = 3;
    public static int n0 = 4;
    public static int o0 = 5;
    public static int p0 = 6;
    public static boolean q0 = true;
    public static boolean r0;
    public static Bitmap s0;
    public static Bitmap t0;
    public static Bitmap u0;
    public static Bitmap v0;
    public static Bitmap w0;
    public static Bitmap x0;
    public static Bitmap y0;
    public LSOSegmentLiveTest A;
    public m1 B;
    public m1 C;
    public m1 D;
    public m1 E;
    public m1 F;
    public m1 G;
    public m1 H;
    public m1 I;
    public int J;
    public boolean K;
    public LocusAnimPop L;
    public boolean M;
    public LSOSegmentLiveTest N;
    public m1 O;
    public boolean P;
    public volatile boolean Q;
    public boolean R;
    public boolean S;
    public Timer T;
    public final Path U;
    public final Paint V;
    public final List<BgBean.locusAnimBean> W;
    public int a;
    public final List<LocusView> a0;
    public int b;
    public boolean b0;
    public r c;
    public boolean c0;
    public float d;
    public final List<LocusView> d0;
    public float e;
    public s e0;

    /* renamed from: f, reason: collision with root package name */
    public float f239f;
    public boolean f0;
    public float g;
    public String g0;
    public Paint h;
    public Runnable h0;
    public LinkedHashMap<Integer, r> i;
    public final Handler i0;
    public Point j;
    public boolean k;
    public boolean l;
    public float m;
    public float n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public q v;
    public p w;
    public glide.q_.a.a x;
    public o y;
    public Map<String, PendantCustomEntity> z;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements d0 {

        /* renamed from: com.luxin.yichuang.view.langsong.LSOLayerTouchViewCustom$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class C0136a extends TimerTask {
            public final /* synthetic */ m1 a;

            public C0136a(m1 m1Var) {
                this.a = m1Var;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                glide.w_.a.m.a.b("aaat", "addLayerFrameTimer_执行");
                if (LSOLayerTouchViewCustom.this.C == null) {
                    glide.w_.a.m.a.b("aaat", "djwLayerFrame == null_循环设置边框:");
                    LSOLayerTouchViewCustom.this.x0(this.a);
                }
            }
        }

        public a() {
        }

        public void a(m1 m1Var) {
            glide.w_.a.m.a.b("aaat", "addForeGroundLayer_onSuccess:");
            if (LSOLayerTouchViewCustom.this.T != null) {
                LSOLayerTouchViewCustom.this.T.cancel();
                LSOLayerTouchViewCustom.this.T = null;
            }
            LSOLayerTouchViewCustom.this.T = new Timer();
            LSOLayerTouchViewCustom.this.T.schedule(new C0136a(m1Var), 0L, 600L);
        }

        public void onError(String str) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.onTouchOutSide();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.onLayerTouchUp();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class d extends TypeToken<List<BgBean.locusAnimBean>> {
        public d(LSOLayerTouchViewCustom lSOLayerTouchViewCustom) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class e implements Runnable {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        public e(float f2, float f3) {
            this.a = f2;
            this.b = f3;
        }

        @Override // java.lang.Runnable
        public void run() {
            m1 touchPointLayer;
            if (!LSOLayerTouchViewCustom.this.i.isEmpty() || LSOLayerTouchViewCustom.this.N == null || (touchPointLayer = LSOLayerTouchViewCustom.this.N.getTouchPointLayer(this.a, this.b)) == null) {
                return;
            }
            if (touchPointLayer instanceof m1) {
                LSOLayerTouchViewCustom.this.t = touchPointLayer.hashCode();
                if ((LSOLayerTouchViewCustom.this.t != LSOLayerTouchViewCustom.this.o && LSOLayerTouchViewCustom.this.M) || LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.p || LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.q || LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.r || LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.s) {
                    return;
                }
                if (LSOLayerTouchViewCustom.this.C != null && LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.C.hashCode()) {
                    return;
                }
                if (LSOLayerTouchViewCustom.this.e0(touchPointLayer)) {
                    if (LSOLayerTouchViewCustom.this.K && !TextUtils.equals(LSOLayerTouchViewCustom.this.g0, "P")) {
                        return;
                    }
                    if ((touchPointLayer.D().c >= LSOLayerTouchViewCustom.this.m || touchPointLayer.D().d > LSOLayerTouchViewCustom.this.n) && LSOLayerTouchViewCustom.this.w != null) {
                        LSOLayerTouchViewCustom.this.w.a(true);
                    }
                    if (LSOLayerTouchViewCustom.this.w != null) {
                        LSOLayerTouchViewCustom.this.w.e(true);
                    }
                } else if (LSOLayerTouchViewCustom.this.z != null && !TextUtils.isEmpty(touchPointLayer.T())) {
                    PendantCustomEntity pendantCustomEntity = (PendantCustomEntity) LSOLayerTouchViewCustom.this.z.get(touchPointLayer.T());
                    if (pendantCustomEntity != null && LSOLayerTouchViewCustom.this.K && !TextUtils.equals(LSOLayerTouchViewCustom.this.g0, pendantCustomEntity.getTier())) {
                        return;
                    }
                    if (pendantCustomEntity != null && pendantCustomEntity.getIsFullScreen()) {
                        if (LSOLayerTouchViewCustom.this.w != null) {
                            LSOLayerTouchViewCustom.this.w.b(pendantCustomEntity, true);
                            return;
                        }
                        return;
                    } else if (LSOLayerTouchViewCustom.this.w != null) {
                        LSOLayerTouchViewCustom.this.w.b(pendantCustomEntity, true);
                    }
                }
            }
            LSOLayerTouchViewCustom lSOLayerTouchViewCustom = LSOLayerTouchViewCustom.this;
            lSOLayerTouchViewCustom.c = lSOLayerTouchViewCustom.u0(lSOLayerTouchViewCustom.N, touchPointLayer, true);
            LSOLayerTouchViewCustom.this.r0(touchPointLayer);
            Vibrator vibrator = (Vibrator) LSOLayerTouchViewCustom.this.getContext().getSystemService("vibrator");
            if (vibrator != null) {
                vibrator.vibrate(200L);
                LSOLayerTouchViewCustom.this.performHapticFeedback(0, 2);
            }
            LSOLayerTouchViewCustom.this.b = LSOLayerTouchViewCustom.k0;
            LSOLayerTouchViewCustom.this.d = this.a;
            LSOLayerTouchViewCustom.this.e = this.b;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class f implements Runnable {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a) {
                LSOLayerTouchViewCustom.this.v0("P");
            } else {
                LSOLayerTouchViewCustom.this.W();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class g implements y0 {
        public final /* synthetic */ m1 a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements v0 {
            public a() {
            }

            public void onError(String str) {
                glide.w_.a.m.a.b("aaat", "releaseLayer_onError:：" + str);
            }

            public void onSuccess() {
                glide.w_.a.m.a.b("aaat", "releaseLayer_onSuccess:：");
                LSOLayerTouchViewCustom lSOLayerTouchViewCustom = LSOLayerTouchViewCustom.this;
                lSOLayerTouchViewCustom.setIsShowDjwFrame(lSOLayerTouchViewCustom.Q);
            }
        }

        public g(m1 m1Var) {
            this.a = m1Var;
        }

        public void a(m1 m1Var, int i, int i2) {
            if (LSOLayerTouchViewCustom.this.T != null) {
                LSOLayerTouchViewCustom.this.T.cancel();
                LSOLayerTouchViewCustom.this.T = null;
            }
            LSOLayerTouchViewCustom.this.C = m1Var;
            if (LSOLayerTouchViewCustom.this.w != null) {
                LSOLayerTouchViewCustom.this.w.d(m1Var);
            }
            if (LSOLayerTouchViewCustom.this.B != null) {
                int i3 = glide.w_.a.m.c.i(16.0f);
                double I = LSOLayerTouchViewCustom.this.B.I();
                double y = glide.w_.a.m.c.y();
                if (I < 0.9d * y) {
                    i3 = glide.w_.a.m.c.i(14.0f);
                }
                if (I < 0.8d * y) {
                    i3 = glide.w_.a.m.c.i(12.0f);
                }
                if (I < 0.7d * y) {
                    i3 = glide.w_.a.m.c.i(10.0f);
                }
                if (I < 0.6d * y) {
                    i3 = glide.w_.a.m.c.i(8.0f);
                }
                if (I < 0.5d * y) {
                    i3 = glide.w_.a.m.c.i(6.0f);
                }
                if (I < 0.4d * y) {
                    i3 = glide.w_.a.m.c.i(4.0f);
                }
                if (I < 0.3d * y) {
                    i3 = glide.w_.a.m.c.i(3.0f);
                }
                if (I < 0.2d * y) {
                    i3 = glide.w_.a.m.c.i(2.0f);
                }
                if (I < y * 0.1d) {
                    i3 = glide.w_.a.m.c.i(1.0f);
                }
                LSOLayerTouchViewCustom.this.C.k0(LSOLayerTouchViewCustom.this.B.O(), LSOLayerTouchViewCustom.this.B.P());
                float f2 = i3;
                LSOLayerTouchViewCustom.this.C.D0(LSOLayerTouchViewCustom.this.B.I() + f2, LSOLayerTouchViewCustom.this.B.H() + f2);
                LSOLayerTouchViewCustom.this.U(m1Var);
            }
        }

        public void onError(String str) {
            if (LSOLayerTouchViewCustom.this.T != null) {
                LSOLayerTouchViewCustom.this.T.cancel();
                LSOLayerTouchViewCustom.this.T = null;
            }
            glide.w_.a.m.a.b("aaat", "addForeGroundLayer_onError:：" + str);
            LSOLayerTouchViewCustom.this.A.releaseLayer(this.a, new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class h extends Thread {
        public final /* synthetic */ List a;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < LSOLayerTouchViewCustom.this.a0.size(); i++) {
                    LocusView locusView = (LocusView) LSOLayerTouchViewCustom.this.a0.get(i);
                    if (i < h.this.a.size()) {
                        BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) h.this.a.get(i);
                        locusView.setIndex(i);
                        locusView.setWH(locusanimbean.getLayerWidth(), locusanimbean.getLayerHeight());
                        locusView.setLoop(LSOLayerTouchViewCustom.this.c0);
                        locusView.setTime(LSOLayerTouchViewCustom.this.W, locusanimbean, i);
                        locusView.setIsSel(false);
                        ViewGroup viewGroup = (ViewGroup) locusView.getParent();
                        if (viewGroup != null) {
                            viewGroup.removeView(locusView);
                        }
                        LSOLayerTouchViewCustom.this.A.addView(locusView, i + 2);
                    }
                }
                LSOLayerTouchViewCustom.this.invalidate();
            }
        }

        public h(List list) {
            this.a = list;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            LSOLayerTouchViewCustom.this.a0.clear();
            for (int i = 0; i < LSOLayerTouchViewCustom.this.W.size(); i++) {
                LSOLayerTouchViewCustom.this.V((BgBean.locusAnimBean) this.a.get(i));
                LSOLayerTouchViewCustom.this.a0.add(LSOLayerTouchViewCustom.this.d0.size() > 0 ? (LocusView) LSOLayerTouchViewCustom.this.d0.remove(LSOLayerTouchViewCustom.this.d0.size() - 1) : new LocusView(LSOLayerTouchViewCustom.this.getContext()));
            }
            LSOLayerTouchViewCustom.this.post(new a());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class i implements Runnable {
        public final /* synthetic */ m1 a;

        public i(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.onLayerSelected(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class j implements Runnable {
        public final /* synthetic */ m1 a;

        public j(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.onLayerDeleted(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class k implements Runnable {
        public final /* synthetic */ m1 a;

        public k(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.a(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class l implements Runnable {
        public final /* synthetic */ m1 a;

        public l(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            u B = this.a.B();
            LSOLayerTouchViewCustom.this.e0.onLayerMove(this.a, B.a, B.b);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class m implements Runnable {
        public final /* synthetic */ m1 a;

        public m(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            v D = this.a.D();
            s sVar = LSOLayerTouchViewCustom.this.e0;
            m1 m1Var = this.a;
            sVar.onLayerScaleRotate(m1Var, D.c, D.d, m1Var.Q());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class n implements Runnable {
        public final /* synthetic */ m1 a;

        public n(m1 m1Var) {
            this.a = m1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            LSOLayerTouchViewCustom.this.e0.onLayerMirror(this.a);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface o {
        void a(boolean z);

        void b();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface p {
        void a(boolean z);

        void b(PendantCustomEntity pendantCustomEntity, boolean z);

        void c(m1 m1Var, boolean z);

        void d(m1 m1Var);

        void e(boolean z);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface q {
        void a(String str);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class r {
        public float A;
        public float B;
        public float C;
        public float D;
        public float E;
        public float F;
        public float G;
        public float H;
        public float I;
        public float J;
        public float K;
        public float L;
        public float M;
        public float N;
        public float O;
        public float P;
        public float Q;
        public m1 a;
        public RectF b;
        public Rect c;
        public RectF d;
        public RectF e;

        /* renamed from: f, reason: collision with root package name */
        public RectF f240f;
        public RectF g;
        public RectF h;
        public RectF i;
        public RectF j;
        public RectF k;
        public Matrix l;
        public Paint n;
        public Paint p;
        public RectF q;
        public RectF r;
        public RectF s;
        public RectF t;
        public RectF u;
        public RectF v;
        public RectF w;
        public float z;
        public float m = 0.0f;
        public Paint o = new Paint();
        public float x = 0.0f;
        public float y = 0.0f;
        public final Map<m1, Float[]> R = new HashMap();
        public final Map<m1, Float[]> S = new HashMap();

        public r(Context context, int i, int i2) {
            this.n = new Paint();
            this.p = new Paint();
            this.o.setColor(-1);
            this.o.setStyle(Paint.Style.STROKE);
            this.o.setAntiAlias(true);
            this.o.setStrokeWidth(6.0f);
            Paint paint = new Paint();
            this.n = paint;
            paint.setColor(-65536);
            this.n.setAlpha(120);
            Paint paint2 = new Paint();
            this.p = paint2;
            paint2.setColor(-16711936);
            this.p.setAlpha(120);
            if (LSOLayerTouchViewCustom.t0 == null) {
                LSOLayerTouchViewCustom.t0 = BitmapFactory.decodeResource(context.getResources(), 2131231550);
            }
            if (LSOLayerTouchViewCustom.u0 == null) {
                LSOLayerTouchViewCustom.u0 = BitmapFactory.decodeResource(context.getResources(), 2131231847);
            }
            if (LSOLayerTouchViewCustom.s0 == null) {
                LSOLayerTouchViewCustom.s0 = BitmapFactory.decodeResource(context.getResources(), 2131231295);
            }
            if (LSOLayerTouchViewCustom.v0 == null) {
                LSOLayerTouchViewCustom.v0 = BitmapFactory.decodeResource(context.getResources(), 2131232285);
            }
            if (LSOLayerTouchViewCustom.w0 == null) {
                LSOLayerTouchViewCustom.w0 = BitmapFactory.decodeResource(context.getResources(), 2131231633);
            }
            if (LSOLayerTouchViewCustom.x0 == null) {
                LSOLayerTouchViewCustom.x0 = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record);
            }
            if (LSOLayerTouchViewCustom.y0 == null) {
                LSOLayerTouchViewCustom.y0 = BitmapFactory.decodeResource(context.getResources(), R.drawable.icon_portrait_record_cancel);
            }
        }

        public final void a() {
            RectF rectF = this.k;
            rectF.left -= 10.0f;
            rectF.right += 10.0f;
            rectF.top -= 10.0f;
            rectF.bottom += 10.0f;
        }

        public void b(Canvas canvas) {
            canvas.save();
            canvas.rotate(this.m, this.k.centerX(), this.k.centerY());
            if (LSOLayerTouchViewCustom.q0 && !LSOLayerTouchViewCustom.r0 && LSOLayerTouchViewCustom.this.l) {
                canvas.drawRect(this.k, this.o);
                if (!LSOLayerTouchViewCustom.this.e0(this.a) && !LSOLayerTouchViewCustom.this.K) {
                    boolean z = glide.r_.a.n.d.e;
                }
                if (LSOLayerTouchViewCustom.this.D == null || LSOLayerTouchViewCustom.this.D.hashCode() != this.a.hashCode()) {
                    canvas.drawBitmap(LSOLayerTouchViewCustom.v0, this.c, this.g, (Paint) null);
                }
                if (LSOLayerTouchViewCustom.this.k) {
                    canvas.drawBitmap(LSOLayerTouchViewCustom.w0, this.c, this.h, (Paint) null);
                }
            }
            canvas.restore();
        }

        public void c(m1 m1Var, View view) {
            this.a = m1Var;
            v D = m1Var.D();
            new Rect(0, 0, (int) D.c, (int) D.d);
            int i = (int) D.c;
            int i2 = (int) D.d;
            this.b = new RectF((int) D.a, (int) D.b, r3 + i, r5 + i2);
            Matrix matrix = new Matrix();
            this.l = matrix;
            RectF rectF = this.b;
            matrix.postTranslate(rectF.left, rectF.top);
            Matrix matrix2 = this.l;
            float f2 = i / ((int) D.c);
            float f3 = i2 / ((int) D.d);
            RectF rectF2 = this.b;
            matrix2.postScale(f2, f3, rectF2.left, rectF2.top);
            view.getWidth();
            LSOLayerTouchViewCustom.q0 = true;
            this.k = new RectF(this.b);
            a();
            this.c = new Rect(0, 0, LSOLayerTouchViewCustom.s0.getWidth(), LSOLayerTouchViewCustom.s0.getHeight());
            RectF rectF3 = this.k;
            float f4 = rectF3.left;
            float f5 = rectF3.top;
            this.d = new RectF(f4 - 30.0f, f5 - 30.0f, f4 + 30.0f, f5 + 30.0f);
            RectF rectF4 = this.k;
            float f6 = rectF4.left;
            float f7 = rectF4.bottom;
            this.e = new RectF(f6 - 30.0f, f7 - 30.0f, f6 + 30.0f, f7 + 30.0f);
            RectF rectF5 = this.k;
            float f8 = rectF5.right;
            float f9 = rectF5.top;
            this.f240f = new RectF(f8 - 30.0f, f9 - 30.0f, f8 + 30.0f, f9 + 30.0f);
            RectF rectF6 = this.k;
            float f10 = rectF6.right;
            float f11 = rectF6.bottom;
            this.g = new RectF(f10 - 30.0f, f11 - 30.0f, f10 + 30.0f, f11 + 30.0f);
            RectF rectF7 = this.k;
            float f12 = rectF7.left;
            float f13 = rectF7.bottom;
            this.h = new RectF(f12 - 30.0f, f13 - 30.0f, f12 + 30.0f, f13 + 30.0f);
            float width = LSOLayerTouchViewCustom.x0.getWidth() * 1.5f;
            RectF rectF8 = this.k;
            float f14 = rectF8.left;
            float f15 = f14 + (((rectF8.right - f14) - width) / 2.0f);
            float i3 = rectF8.top + glide.w_.a.m.c.i(8.0f);
            RectF rectF9 = this.k;
            float f16 = rectF9.left;
            float f17 = f16 + (((rectF9.right - f16) - width) / 2.0f) + width;
            float i4 = rectF9.top + glide.w_.a.m.c.i(8.0f) + (LSOLayerTouchViewCustom.x0.getHeight() * 1.5f);
            glide.w_.a.m.a.b("ddd", "a:" + f15);
            glide.w_.a.m.a.b("ddd", "b:" + i3);
            glide.w_.a.m.a.b("ddd", "c:" + f17);
            glide.w_.a.m.a.b("ddd", "d:" + i4);
            glide.w_.a.m.a.b("ddd", "portraitRecordBmp.getWidth():" + LSOLayerTouchViewCustom.x0.getWidth());
            glide.w_.a.m.a.b("ddd", "portraitRecordBmp.getHeight():" + LSOLayerTouchViewCustom.x0.getHeight());
            this.i = new RectF(f15, i3, f17, i4);
            RectF rectF10 = this.k;
            float f18 = rectF10.left;
            float f19 = f18 + (((rectF10.right - f18) - width) / 2.0f);
            float i5 = (rectF10.bottom - glide.w_.a.m.c.i(8.0f)) - (LSOLayerTouchViewCustom.x0.getHeight() * 1.5f);
            RectF rectF11 = this.k;
            float f20 = rectF11.left;
            this.j = new RectF(f19, i5, f20 + (((rectF11.right - f20) - width) / 2.0f) + width, rectF11.bottom - glide.w_.a.m.c.i(8.0f));
            this.q = new RectF(this.g);
            this.r = new RectF(this.f240f);
            this.s = new RectF(this.e);
            this.t = new RectF(this.d);
            this.u = new RectF(this.h);
            this.v = new RectF(this.i);
            this.w = new RectF(this.j);
            float Q = m1Var.Q();
            this.m = Q;
            this.l.postRotate(Q, this.b.centerX(), this.b.centerY());
            f();
        }

        public final boolean d() {
            m1 m1Var = this.a;
            return m1Var == null || !(m1Var instanceof m1) || LSOLayerTouchViewCustom.this.A == null || !LSOLayerTouchViewCustom.this.A.getOverLayerList().contains(m1Var);
        }

        public void e() {
            this.x = 0.0f;
        }

        public final void f() {
            g(this.q, this.b.centerX(), this.b.centerY(), this.m);
            g(this.t, this.b.centerX(), this.b.centerY(), this.m);
            g(this.r, this.b.centerX(), this.b.centerY(), this.m);
            g(this.s, this.b.centerX(), this.b.centerY(), this.m);
            g(this.u, this.b.centerX(), this.b.centerY(), this.m);
            g(this.v, this.b.centerX(), this.b.centerY(), this.m);
            g(this.w, this.b.centerX(), this.b.centerY(), this.m);
        }

        public void g(RectF rectF, float f2, float f3, float f4) {
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            double d = f4;
            float sin = (float) Math.sin(Math.toRadians(d));
            float cos = (float) Math.cos(Math.toRadians(d));
            float f5 = centerX - f2;
            float f6 = centerY - f3;
            rectF.offset(((f2 + (f5 * cos)) - (f6 * sin)) - centerX, ((f3 + (f6 * cos)) + (f5 * sin)) - centerY);
        }

        public void h(RectF rectF, float f2) {
            float width = rectF.width();
            float height = rectF.height();
            float f3 = ((f2 * width) - width) / 2.0f;
            float f4 = ((f2 * height) - height) / 2.0f;
            rectF.left -= f3;
            rectF.top -= f4;
            rectF.right += f3;
            rectF.bottom += f4;
        }

        public final void i() {
            if (LSOLayerTouchViewCustom.this.C == null || LSOLayerTouchViewCustom.this.B == null) {
                return;
            }
            int i = glide.w_.a.m.c.i(16.0f);
            double I = LSOLayerTouchViewCustom.this.B.I();
            double y = glide.w_.a.m.c.y();
            if (I < 0.9d * y) {
                i = glide.w_.a.m.c.i(14.0f);
            }
            if (I < 0.8d * y) {
                i = glide.w_.a.m.c.i(12.0f);
            }
            if (I < 0.7d * y) {
                i = glide.w_.a.m.c.i(10.0f);
            }
            if (I < 0.6d * y) {
                i = glide.w_.a.m.c.i(8.0f);
            }
            if (I < 0.5d * y) {
                i = glide.w_.a.m.c.i(6.0f);
            }
            if (I < 0.4d * y) {
                i = glide.w_.a.m.c.i(4.0f);
            }
            if (I < 0.3d * y) {
                i = glide.w_.a.m.c.i(3.0f);
            }
            if (I < 0.2d * y) {
                i = glide.w_.a.m.c.i(2.0f);
            }
            if (I < y * 0.1d) {
                i = glide.w_.a.m.c.i(1.0f);
            }
            LSOLayerTouchViewCustom.this.C.k0(LSOLayerTouchViewCustom.this.B.O(), LSOLayerTouchViewCustom.this.B.P());
            float f2 = i;
            LSOLayerTouchViewCustom.this.C.D0(LSOLayerTouchViewCustom.this.B.I() + f2, LSOLayerTouchViewCustom.this.B.H() + f2);
        }

        public void j(float f2, float f3) {
            float centerX = f2 - this.b.centerX();
            float centerY = f3 - this.b.centerY();
            float sqrt = (float) Math.sqrt((centerX * centerX) + (centerY * centerY));
            if (this.x == 0.0f) {
                this.x = sqrt;
                this.y = sqrt;
                this.z = this.a.S();
                this.A = this.a.R();
                if (LSOLayerTouchViewCustom.this.E != null && TextUtils.equals("gs", LSOLayerTouchViewCustom.this.E.J())) {
                    this.B = LSOLayerTouchViewCustom.this.E.I();
                    this.C = LSOLayerTouchViewCustom.this.E.H();
                    this.D = LSOLayerTouchViewCustom.this.E.O() - this.a.O();
                    this.E = LSOLayerTouchViewCustom.this.E.P() - this.a.P();
                }
                if (LSOLayerTouchViewCustom.this.F != null) {
                    this.L = LSOLayerTouchViewCustom.this.F.I();
                    this.M = LSOLayerTouchViewCustom.this.F.H();
                    this.F = LSOLayerTouchViewCustom.this.F.O() - this.a.O();
                    this.G = LSOLayerTouchViewCustom.this.F.P() - this.a.P();
                }
                if (LSOLayerTouchViewCustom.this.G != null) {
                    this.N = LSOLayerTouchViewCustom.this.G.I();
                    this.O = LSOLayerTouchViewCustom.this.G.H();
                    this.H = LSOLayerTouchViewCustom.this.G.O() - this.a.O();
                    this.I = LSOLayerTouchViewCustom.this.G.P() - this.a.P();
                }
                if (LSOLayerTouchViewCustom.this.H != null) {
                    this.P = LSOLayerTouchViewCustom.this.H.I();
                    this.Q = LSOLayerTouchViewCustom.this.H.H();
                    this.J = LSOLayerTouchViewCustom.this.H.O() - this.a.O();
                    this.K = LSOLayerTouchViewCustom.this.H.P() - this.a.P();
                }
                this.R.clear();
                this.S.clear();
                for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
                    Iterator<m1> it = LSOLayerTouchViewCustom.this.A.getOverLayerList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            m1 next = it.next();
                            if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T())) {
                                this.R.put(next, new Float[]{Float.valueOf(next.I()), Float.valueOf(next.H())});
                                this.S.put(next, new Float[]{Float.valueOf(next.O() - this.a.O()), Float.valueOf(next.P() - this.a.P())});
                                break;
                            }
                        }
                    }
                }
            }
            float f4 = sqrt / this.y;
            float width = this.b.width() * f4;
            if (LSOLayerTouchViewCustom.this.e0(this.a)) {
                if (width / LSOLayerTouchViewCustom.this.m < 0.001f) {
                    if (LSOLayerTouchViewCustom.this.v != null) {
                        this.a.D0(LSOLayerTouchViewCustom.this.m * 0.001f, LSOLayerTouchViewCustom.this.n * 0.001f);
                        LSOLayerTouchViewCustom.this.v.a("已经不能再缩小了~");
                        return;
                    }
                    return;
                }
                if (width / LSOLayerTouchViewCustom.this.m > 100.0f) {
                    if (LSOLayerTouchViewCustom.this.v != null) {
                        LSOLayerTouchViewCustom.this.v.a("已经不能再放大了~");
                        return;
                    }
                    return;
                }
            } else if (width < LSOLayerTouchViewCustom.this.J) {
                return;
            }
            this.y = sqrt;
            float f5 = this.x;
            if (f5 != 0.0f) {
                float f6 = sqrt / f5;
                this.a.D0(this.z * f6, this.A * f6);
                if (LSOLayerTouchViewCustom.this.A != null) {
                    if (LSOLayerTouchViewCustom.this.B != null && LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.B.hashCode()) {
                        i();
                    }
                    if (LSOLayerTouchViewCustom.this.e0(this.a)) {
                        if (LSOLayerTouchViewCustom.this.K && LSOLayerTouchViewCustom.this.I != null && LSOLayerTouchViewCustom.this.I.f0()) {
                            m1 cameraLayer = LSOLayerTouchViewCustom.this.A.getCameraLayer();
                            LSOLayerTouchViewCustom.this.I.D0(cameraLayer.I(), cameraLayer.H());
                            LSOLayerTouchViewCustom.this.I.k0(cameraLayer.O(), cameraLayer.P());
                        }
                        if (LSOLayerTouchViewCustom.this.E != null && TextUtils.equals("gs", LSOLayerTouchViewCustom.this.E.J())) {
                            LSOLayerTouchViewCustom.this.E.D0(this.B * f6, this.C * f6);
                            LSOLayerTouchViewCustom.this.E.k0(this.a.O() + (this.D * f6), this.a.P() + (this.E * f6));
                        }
                        if (LSOLayerTouchViewCustom.this.F != null) {
                            LSOLayerTouchViewCustom.this.F.D0(this.L * f6, this.M * f6);
                            LSOLayerTouchViewCustom.this.F.k0(this.a.O() + (this.F * f6), this.a.P() + (this.G * f6));
                        }
                        if (LSOLayerTouchViewCustom.this.G != null) {
                            LSOLayerTouchViewCustom.this.G.D0(this.N * f6, this.O * f6);
                            LSOLayerTouchViewCustom.this.G.k0(this.a.O() + (this.H * f6), this.a.P() + (this.I * f6));
                        }
                        if (LSOLayerTouchViewCustom.this.H != null) {
                            LSOLayerTouchViewCustom.this.H.D0(this.P * f6, this.Q * f6);
                            LSOLayerTouchViewCustom.this.H.k0(this.a.O() + (this.J * f6), this.a.P() + (this.K * f6));
                        }
                        for (m1 m1Var : this.R.keySet()) {
                            Float[] fArr = this.R.get(m1Var);
                            Float[] fArr2 = this.S.get(m1Var);
                            if (fArr != null && fArr.length == 2) {
                                m1Var.D0(fArr[0].floatValue() * f6, fArr[1].floatValue() * f6);
                                if (fArr2 != null && fArr2.length == 2) {
                                    m1Var.k0(this.a.O() + (fArr2[0].floatValue() * f6), this.a.P() + (fArr2[1].floatValue() * f6));
                                }
                            }
                        }
                    }
                }
            }
            this.l.postScale(f4, f4, this.b.centerX(), this.b.centerY());
            h(this.b, f4);
            this.k.set(this.b);
            a();
            m();
            f();
        }

        public void k(float f2) {
            this.l.postScale(f2, f2, this.b.centerX(), this.b.centerY());
            h(this.b, f2);
            this.k.set(this.b);
            a();
            m();
            f();
        }

        public void l(float f2, float f3, boolean z) {
            this.l.postTranslate(f2, f3);
            this.b.offset(f2, f3);
            this.k.offset(f2, f3);
            this.f240f.offset(f2, f3);
            this.e.offset(f2, f3);
            this.d.offset(f2, f3);
            this.g.offset(f2, f3);
            this.h.offset(f2, f3);
            this.i.offset(f2, f3);
            this.j.offset(f2, f3);
            this.q.offset(f2, f3);
            this.r.offset(f2, f3);
            this.s.offset(f2, f3);
            this.t.offset(f2, f3);
            this.u.offset(f2, f3);
            this.v.offset(f2, f3);
            this.w.offset(f2, f3);
            RectF rectF = this.b;
            float width = rectF.left + (rectF.width() / 2.0f);
            RectF rectF2 = this.b;
            this.a.k0(width, rectF2.top + (rectF2.height() / 2.0f));
            if (d() || !z) {
                return;
            }
            if (LSOLayerTouchViewCustom.this.B != null && LSOLayerTouchViewCustom.this.t == LSOLayerTouchViewCustom.this.B.hashCode()) {
                i();
            }
            if (LSOLayerTouchViewCustom.this.e0(this.a)) {
                if (LSOLayerTouchViewCustom.this.K && LSOLayerTouchViewCustom.this.I != null && LSOLayerTouchViewCustom.this.I.f0()) {
                    m1 cameraLayer = LSOLayerTouchViewCustom.this.A.getCameraLayer();
                    LSOLayerTouchViewCustom.this.I.k0(cameraLayer.O(), cameraLayer.P());
                }
                if (LSOLayerTouchViewCustom.this.E != null && TextUtils.equals("gs", LSOLayerTouchViewCustom.this.E.J())) {
                    LSOLayerTouchViewCustom.this.E.k0(LSOLayerTouchViewCustom.this.E.O() + f2, LSOLayerTouchViewCustom.this.E.P() + f3);
                }
                if (LSOLayerTouchViewCustom.this.F != null) {
                    LSOLayerTouchViewCustom.this.F.k0(LSOLayerTouchViewCustom.this.F.O() + f2, LSOLayerTouchViewCustom.this.F.P() + f3);
                }
                if (LSOLayerTouchViewCustom.this.G != null) {
                    LSOLayerTouchViewCustom.this.G.k0(LSOLayerTouchViewCustom.this.G.O() + f2, LSOLayerTouchViewCustom.this.G.P() + f3);
                }
                if (LSOLayerTouchViewCustom.this.H != null) {
                    LSOLayerTouchViewCustom.this.H.k0(LSOLayerTouchViewCustom.this.H.O() + f2, LSOLayerTouchViewCustom.this.H.P() + f3);
                }
                for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
                    Iterator<m1> it = LSOLayerTouchViewCustom.this.A.getOverLayerList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            m1 next = it.next();
                            if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T())) {
                                next.k0(next.O() + f2, next.P() + f3);
                                break;
                            }
                        }
                    }
                }
            }
        }

        public final void m() {
            RectF rectF = this.g;
            RectF rectF2 = this.k;
            rectF.offsetTo(rectF2.right - 30.0f, rectF2.bottom - 30.0f);
            RectF rectF3 = this.d;
            RectF rectF4 = this.k;
            rectF3.offsetTo(rectF4.left - 30.0f, rectF4.top - 30.0f);
            RectF rectF5 = this.e;
            RectF rectF6 = this.k;
            rectF5.offsetTo(rectF6.left - 30.0f, rectF6.bottom - 30.0f);
            RectF rectF7 = this.f240f;
            RectF rectF8 = this.k;
            rectF7.offsetTo(rectF8.right - 30.0f, rectF8.top - 30.0f);
            RectF rectF9 = this.h;
            RectF rectF10 = this.k;
            rectF9.offsetTo(rectF10.left - 30.0f, rectF10.bottom - 30.0f);
            RectF rectF11 = this.k;
            float f2 = rectF11.left;
            float width = f2 + (((rectF11.right - f2) - (LSOLayerTouchViewCustom.x0.getWidth() * 1.5f)) / 2.0f);
            float i = this.k.top + glide.w_.a.m.c.i(8.0f);
            this.i.offsetTo(width, i);
            this.v.offsetTo(width, i);
            RectF rectF12 = this.k;
            float f3 = rectF12.left;
            float width2 = f3 + (((rectF12.right - f3) - (LSOLayerTouchViewCustom.x0.getWidth() * 1.5f)) / 2.0f);
            float i2 = (this.k.bottom - glide.w_.a.m.c.i(8.0f)) - (LSOLayerTouchViewCustom.x0.getHeight() * 1.5f);
            this.j.offsetTo(width2, i2);
            this.w.offsetTo(width2, i2);
            RectF rectF13 = this.q;
            RectF rectF14 = this.k;
            rectF13.offsetTo(rectF14.right - 30.0f, rectF14.bottom - 30.0f);
            RectF rectF15 = this.t;
            RectF rectF16 = this.k;
            rectF15.offsetTo(rectF16.left - 30.0f, rectF16.top - 30.0f);
            RectF rectF17 = this.s;
            RectF rectF18 = this.k;
            rectF17.offsetTo(rectF18.left - 30.0f, rectF18.bottom - 30.0f);
            RectF rectF19 = this.r;
            RectF rectF20 = this.k;
            rectF19.offsetTo(rectF20.right - 30.0f, rectF20.top - 30.0f);
            RectF rectF21 = this.u;
            RectF rectF22 = this.k;
            rectF21.offsetTo(rectF22.left - 30.0f, rectF22.bottom - 30.0f);
        }

        public void n(float f2) {
            m1 m1Var = this.a;
            if (m1Var != null) {
                m1Var.B0(m1Var.Q() + f2);
                if (LSOLayerTouchViewCustom.this.e0(this.a)) {
                    if (LSOLayerTouchViewCustom.this.K && LSOLayerTouchViewCustom.this.I != null && LSOLayerTouchViewCustom.this.I.f0()) {
                        LSOLayerTouchViewCustom.this.I.B0(LSOLayerTouchViewCustom.this.A.getCameraLayer().Q());
                    }
                    if (LSOLayerTouchViewCustom.this.E != null && TextUtils.equals("gs", LSOLayerTouchViewCustom.this.E.J())) {
                        LSOLayerTouchViewCustom.this.E.B0(LSOLayerTouchViewCustom.this.E.Q() + f2);
                    }
                    if (LSOLayerTouchViewCustom.this.F != null) {
                        LSOLayerTouchViewCustom.this.F.B0(LSOLayerTouchViewCustom.this.F.Q() + f2);
                    }
                    if (LSOLayerTouchViewCustom.this.G != null) {
                        LSOLayerTouchViewCustom.this.G.B0(LSOLayerTouchViewCustom.this.G.Q() + f2);
                    }
                    if (LSOLayerTouchViewCustom.this.H != null) {
                        LSOLayerTouchViewCustom.this.H.B0(LSOLayerTouchViewCustom.this.H.Q() + f2);
                    }
                    for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
                        Iterator<m1> it = LSOLayerTouchViewCustom.this.A.getOverLayerList().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                m1 next = it.next();
                                if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T())) {
                                    next.B0(next.Q() + f2);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            this.m += f2;
            this.l.postRotate(f2, this.b.centerX(), this.b.centerY());
            f();
        }

        public boolean o(float f2, float f3, float f4, float f5) {
            float centerX = this.b.centerX();
            float centerY = this.b.centerY();
            float centerX2 = this.q.centerX();
            float centerY2 = this.q.centerY();
            float f6 = centerX2 + f4;
            float f7 = centerY2 + f5;
            float f8 = centerX2 - centerX;
            float f9 = centerY2 - centerY;
            float f10 = f6 - centerX;
            float f11 = f7 - centerY;
            float sqrt = (float) Math.sqrt((f8 * f8) + (f9 * f9));
            float sqrt2 = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            float f12 = sqrt2 / sqrt;
            float width = this.b.width() * f12;
            int hashCode = LSOLayerTouchViewCustom.this.B != null ? LSOLayerTouchViewCustom.this.B.hashCode() : 0;
            if (!LSOLayerTouchViewCustom.this.e0(this.a)) {
                if (width < LSOLayerTouchViewCustom.this.J) {
                    f12 = LSOLayerTouchViewCustom.this.J / this.b.width();
                }
                m1 m1Var = this.a;
                if (m1Var != null) {
                    m1Var.D0(m1Var.S() * f12, this.a.R() * f12);
                }
                this.l.postScale(f12, f12, this.b.centerX(), this.b.centerY());
                h(this.b, f12);
                if (this.a.hashCode() == hashCode) {
                    i();
                }
            } else if (width / LSOLayerTouchViewCustom.this.m >= 0.001f && width / LSOLayerTouchViewCustom.this.m <= 100.0f) {
                m1 m1Var2 = this.a;
                if (m1Var2 != null) {
                    m1Var2.D0(m1Var2.S() * f12, this.a.R() * f12);
                }
                this.l.postScale(f12, f12, this.b.centerX(), this.b.centerY());
                h(this.b, f12);
                if (LSOLayerTouchViewCustom.this.A != null && LSOLayerTouchViewCustom.this.e0(this.a)) {
                    if (LSOLayerTouchViewCustom.this.K && LSOLayerTouchViewCustom.this.I != null && LSOLayerTouchViewCustom.this.I.f0()) {
                        m1 cameraLayer = LSOLayerTouchViewCustom.this.A.getCameraLayer();
                        LSOLayerTouchViewCustom.this.I.D0(cameraLayer.I(), cameraLayer.H());
                        LSOLayerTouchViewCustom.this.I.k0(cameraLayer.O(), cameraLayer.P());
                    }
                    if (LSOLayerTouchViewCustom.this.E != null && TextUtils.equals("gs", LSOLayerTouchViewCustom.this.E.J())) {
                        float O = LSOLayerTouchViewCustom.this.E.O() - this.a.O();
                        float P = LSOLayerTouchViewCustom.this.E.P() - this.a.P();
                        LSOLayerTouchViewCustom.this.E.D0(LSOLayerTouchViewCustom.this.E.S() * f12, LSOLayerTouchViewCustom.this.E.R() * f12);
                        LSOLayerTouchViewCustom.this.E.k0(this.a.O() + (O * f12), this.a.P() + (P * f12));
                    }
                    if (LSOLayerTouchViewCustom.this.F != null) {
                        float O2 = LSOLayerTouchViewCustom.this.F.O() - this.a.O();
                        float P2 = LSOLayerTouchViewCustom.this.F.P() - this.a.P();
                        LSOLayerTouchViewCustom.this.F.D0(LSOLayerTouchViewCustom.this.F.S() * f12, LSOLayerTouchViewCustom.this.F.R() * f12);
                        LSOLayerTouchViewCustom.this.F.k0(this.a.O() + (O2 * f12), this.a.P() + (P2 * f12));
                    }
                    if (LSOLayerTouchViewCustom.this.G != null) {
                        float O3 = LSOLayerTouchViewCustom.this.G.O() - this.a.O();
                        float P3 = LSOLayerTouchViewCustom.this.G.P() - this.a.P();
                        LSOLayerTouchViewCustom.this.G.D0(LSOLayerTouchViewCustom.this.G.S() * f12, LSOLayerTouchViewCustom.this.G.R() * f12);
                        LSOLayerTouchViewCustom.this.G.k0(this.a.O() + (O3 * f12), this.a.P() + (P3 * f12));
                    }
                    if (LSOLayerTouchViewCustom.this.H != null) {
                        float O4 = LSOLayerTouchViewCustom.this.H.O() - this.a.O();
                        float P4 = LSOLayerTouchViewCustom.this.H.P() - this.a.P();
                        LSOLayerTouchViewCustom.this.H.D0(LSOLayerTouchViewCustom.this.H.S() * f12, LSOLayerTouchViewCustom.this.H.R() * f12);
                        LSOLayerTouchViewCustom.this.H.k0(this.a.O() + (O4 * f12), this.a.P() + (P4 * f12));
                    }
                    for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
                        Iterator<m1> it = LSOLayerTouchViewCustom.this.A.getOverLayerList().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                m1 next = it.next();
                                if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T())) {
                                    float O5 = next.O() - this.a.O();
                                    float P5 = next.P() - this.a.P();
                                    next.D0(next.I() * f12, next.H() * f12);
                                    next.k0(this.a.O() + (O5 * f12), this.a.P() + (P5 * f12));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            this.k.set(this.b);
            a();
            m();
            double d = ((f8 * f10) + (f9 * f11)) / (sqrt * sqrt2);
            if (d > 1.0d || d < -1.0d) {
                return false;
            }
            float degrees = ((f8 * f11) - (f10 * f9) > 0.0f ? 1 : -1) * ((float) Math.toDegrees(Math.acos(d)));
            if (this.a.hashCode() != hashCode) {
                n(degrees);
            }
            return true;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface s {
        void a(m1 m1Var);

        void onLayerDeleted(m1 m1Var);

        void onLayerMirror(m1 m1Var);

        void onLayerMove(m1 m1Var, float f2, float f3);

        void onLayerScaleRotate(m1 m1Var, float f2, float f3, float f4);

        void onLayerSelected(m1 m1Var);

        void onLayerTouchUp();

        void onTouchOutSide();
    }

    public LSOLayerTouchViewCustom(Context context) {
        super(context);
        this.h = new Paint();
        this.i = new LinkedHashMap<>();
        this.j = new Point(0, 0);
        this.k = false;
        this.J = 100;
        this.Q = true;
        this.U = new Path();
        this.V = new Paint();
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = null;
        this.f0 = true;
        this.i0 = new Handler(Looper.myLooper());
        d0(context);
    }

    public LSOLayerTouchViewCustom(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.h = new Paint();
        this.i = new LinkedHashMap<>();
        this.j = new Point(0, 0);
        this.k = false;
        this.J = 100;
        this.Q = true;
        this.U = new Path();
        this.V = new Paint();
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = null;
        this.f0 = true;
        this.i0 = new Handler(Looper.myLooper());
        d0(context);
    }

    public LSOLayerTouchViewCustom(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.h = new Paint();
        this.i = new LinkedHashMap<>();
        this.j = new Point(0, 0);
        this.k = false;
        this.J = 100;
        this.Q = true;
        this.U = new Path();
        this.V = new Paint();
        this.W = new ArrayList();
        this.a0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = null;
        this.f0 = true;
        this.i0 = new Handler(Looper.myLooper());
        d0(context);
    }

    public static void k0(Point point, float f2, float f3, float f4) {
        double d2 = f4;
        float sin = (float) Math.sin(Math.toRadians(d2));
        float cos = (float) Math.cos(Math.toRadians(d2));
        int i2 = point.x;
        int i3 = point.y;
        point.set((int) ((((i2 - f2) * cos) + f2) - ((i3 - f3) * sin)), (int) (f3 + ((i3 - f3) * cos) + ((i2 - f2) * sin)));
    }

    public void U(m1 m1Var) {
        m1 m1Var2;
        glide.w_.a.m.a.b("aaat", "addDjwLayerFrameOk_isShowDjwFrame:" + this.Q);
        if (!this.Q) {
            m1Var.G0(false);
        } else if (this.S && (m1Var2 = this.B) != null && m1Var2.f0()) {
            m1Var.G0(true);
        } else {
            m1Var.G0(false);
        }
    }

    public final void V(BgBean.locusAnimBean locusanimbean) {
        float centerX = locusanimbean.getCenterX(false);
        float centerY = locusanimbean.getCenterY(false);
        float layerWidth = locusanimbean.getLayerWidth(false);
        float layerHeight = locusanimbean.getLayerHeight(false);
        glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_centerX:" + centerX);
        glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_centerY:" + centerY);
        glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_layerWidth:" + layerWidth);
        glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_layerHeight:" + layerHeight);
        if (!glide.r_.a.g.a.a) {
            List<Float> c2 = glide.r_.a.g.a.c(glide.w_.a.m.c.y(), glide.w_.a.m.c.x(), glide.r_.a.g.a.c, glide.r_.a.g.a.d, centerX, centerY, true);
            centerX = c2.get(1).floatValue();
            centerY = c2.get(2).floatValue();
            layerWidth *= c2.get(0).floatValue();
            layerHeight *= c2.get(0).floatValue();
            glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_centerX_change:" + centerX);
            glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_centerY_change:" + centerY);
            glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_layerWidth_change:" + layerWidth);
            glide.w_.a.m.a.b("aaax", "lsoLayer_change16bi9Position_lso_layerHeight_change:" + layerHeight);
        }
        locusanimbean.setCenterX2(centerX);
        locusanimbean.setCenterY2(centerY);
        locusanimbean.setLayerWidth2(layerWidth);
        locusanimbean.setLayerHeight2(layerHeight);
    }

    public void W() {
        p pVar = this.w;
        if (pVar != null) {
            pVar.a(false);
        }
        this.l = false;
        this.i.clear();
        invalidate();
    }

    public void X() {
        this.l = false;
        this.i.clear();
        invalidate();
    }

    public boolean Y(RectF rectF, float f2, float f3) {
        float f4 = rectF.left;
        float f5 = rectF.right;
        if (f4 < f5) {
            float f6 = rectF.top;
            float f7 = rectF.bottom;
            if (f6 < f7 && f2 >= f4 - 10.0f && f2 < f5 + 10.0f && f3 >= f6 - 10.0f && f3 < f7 + 10.0f) {
                return true;
            }
        }
        return false;
    }

    public final boolean Z(r rVar, float f2, float f3) {
        this.j.set((int) f2, (int) f3);
        k0(this.j, rVar.k.centerX(), rVar.k.centerY(), -rVar.m);
        RectF rectF = rVar.k;
        Point point = this.j;
        return rectF.contains(point.x, point.y);
    }

    public void a0() {
        if (this.B != null) {
            glide.w_.a.m.a.b("aaat", "djwIsConnect:" + this.S + ",isShowDjwFrame:" + this.Q + ",djwLayer.isVisibility():" + this.B.f0());
            if (!this.S || !this.Q || !this.B.f0()) {
                if (!this.R) {
                    this.B.t();
                }
                m1 m1Var = this.C;
                if (m1Var != null) {
                    m1Var.G0(false);
                    return;
                }
                return;
            }
            File externalFilesDir = glide.w_.a.b.c.i().j().getExternalFilesDir("frame_fillet");
            File file = new File(externalFilesDir.getAbsolutePath() + "/alpha_corners3.png");
            if (!file.exists()) {
                glide.w_.a.m.c.a("alpha_corners3.png", "/alpha_corners3.png", externalFilesDir);
            }
            this.B.r0(BitmapFactory.decodeFile(file.getAbsolutePath()), true);
            m1 m1Var2 = this.C;
            if (m1Var2 != null) {
                m1Var2.G0(true);
            }
        }
    }

    public void b0() {
        m1 m1Var;
        if (this.Q) {
            a0();
            return;
        }
        if (!this.R && (m1Var = this.B) != null) {
            m1Var.t();
        }
        m1 m1Var2 = this.C;
        if (m1Var2 != null) {
            m1Var2.G0(false);
        }
    }

    public final m1 c0(String str) {
        PendantCustomEntity pendantCustomEntity;
        Iterator<PendantCustomEntity> it = glide.r_.a.n.d.g().iterator();
        while (true) {
            if (!it.hasNext()) {
                pendantCustomEntity = null;
                break;
            }
            pendantCustomEntity = it.next();
            if (TextUtils.equals(str, pendantCustomEntity.getTier())) {
                break;
            }
        }
        if (pendantCustomEntity == null || pendantCustomEntity.getIsFullScreen()) {
            return null;
        }
        try {
            for (m1 m1Var : this.A.getOverLayerList()) {
                String T = m1Var.T();
                String valueOf = String.valueOf(pendantCustomEntity.getId());
                if (!TextUtils.isEmpty(T) && TextUtils.equals(T, valueOf) && m1Var.f0()) {
                    return m1Var;
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final void d0(Context context) {
        this.b = j0;
        this.h.setColor(-65536);
        this.h.setAlpha(100);
        r0 = false;
    }

    public boolean e0(m1 m1Var) {
        if (m1Var == null) {
            return false;
        }
        return TextUtils.equals("Camera", m1Var.J()) || TextUtils.equals("ts", m1Var.J());
    }

    public boolean f0() {
        return this.R;
    }

    public boolean g0() {
        return this.Q;
    }

    public boolean h0() {
        return this.l;
    }

    public void i0(boolean z, m1 m1Var) {
        if (this.L == null || !this.b0) {
            return;
        }
        List list = (List) glide.w_.a.m.f.c().fromJson(glide.w_.a.m.f.c().toJson(this.L.a2()), new d(this).getType());
        int e2 = this.L.e2();
        if (list != null) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                BgBean.locusAnimBean locusanimbean = (BgBean.locusAnimBean) list.get(i2);
                if (e2 == i2) {
                    if (m1Var != null) {
                        l0(locusanimbean, m1Var);
                    }
                    this.P = true;
                }
                V(locusanimbean);
                if (this.a0.size() > i2) {
                    this.a0.get(i2).setxy(locusanimbean);
                }
            }
            if (this.P) {
                this.U.reset();
                this.W.clear();
                this.W.addAll(list);
                if (z) {
                    invalidate();
                }
            }
        }
    }

    public void j0() {
        if (this.N != null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams.height == this.N.getViewHeight() && layoutParams.width == this.N.getViewWidth()) {
                return;
            }
            layoutParams.height = this.N.getViewHeight();
            layoutParams.width = this.N.getViewWidth();
            setLayoutParams(layoutParams);
        }
    }

    public final void l0(BgBean.locusAnimBean locusanimbean, m1 m1Var) {
        float O = m1Var.O();
        float P = m1Var.P();
        float I = m1Var.I();
        float H = m1Var.H();
        glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_centerX:" + O);
        glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_centerY:" + P);
        glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_layerWidth:" + I);
        glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_layerHeight:" + H);
        if (!glide.r_.a.g.a.a) {
            int y = glide.w_.a.m.c.y();
            if (glide.r_.a.g.a.c > 0.0f) {
                List<Float> b2 = glide.r_.a.g.a.b(y, glide.r_.a.g.a.b, glide.r_.a.g.a.c, glide.r_.a.g.a.d, O, P);
                O = b2.get(1).floatValue();
                P = b2.get(2).floatValue();
                I *= b2.get(0).floatValue();
                H *= b2.get(0).floatValue();
                glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_修改_centerX:" + O);
                glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_修改_centerY:" + P);
                glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_修改_layerWidth:" + I);
                glide.w_.a.m.a.b("aaax", "lsoLayer_saveFullScreenPosition_修改_layerHeight:" + H);
            }
        }
        locusanimbean.setCenterX(O);
        locusanimbean.setCenterY(P);
        locusanimbean.setLayerWidth(I);
        locusanimbean.setLayerHeight(H);
        locusanimbean.setCenterX2(O);
        locusanimbean.setCenterY2(P);
        locusanimbean.setLayerWidth2(I);
        locusanimbean.setLayerHeight2(H);
    }

    public final void m0(m1 m1Var) {
        if (this.K || this.e0 == null) {
            return;
        }
        post(new j(m1Var));
    }

    public final void n0(m1 m1Var) {
        if (this.e0 != null) {
            post(new n(m1Var));
        }
    }

    public final void o0(m1 m1Var) {
        if (this.e0 != null) {
            post(new l(m1Var));
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d0.clear();
        this.a0.clear();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Iterator<Integer> it = this.i.keySet().iterator();
        while (it.hasNext()) {
            this.i.get(it.next()).b(canvas);
        }
        if (this.P) {
            for (int i2 = 0; i2 < this.W.size(); i2++) {
                BgBean.locusAnimBean locusanimbean = this.W.get(i2);
                if (i2 == 0) {
                    this.U.moveTo(locusanimbean.getCenterX(), locusanimbean.getCenterY());
                }
                this.U.lineTo(locusanimbean.getCenterX(), locusanimbean.getCenterY());
            }
            this.P = false;
        }
        canvas.drawPath(this.U, this.V);
        glide.w_.a.m.a.b("aaae", "onDraw111");
    }

    @Override // android.view.View
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        LSOSegmentLiveTest lSOSegmentLiveTest;
        p pVar;
        m1 m1Var;
        Runnable runnable;
        LSOSegmentLiveTest lSOSegmentLiveTest2;
        m1 touchPointLayer;
        String str;
        PendantCustomEntity pendantCustomEntity;
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        boolean z = false;
        if (!this.f0) {
            return false;
        }
        if (this.K && (TextUtils.equals(this.g0, "前景") || TextUtils.equals(this.g0, "背景"))) {
            return false;
        }
        LocusAnimPop locusAnimPop = this.L;
        if (locusAnimPop != null && locusAnimPop.m2()) {
            return false;
        }
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int i2 = action & NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    if ((Math.abs(x - motionEvent.getX()) > 10.0f || Math.abs(y - motionEvent.getY()) > 10.0f) && (runnable = this.h0) != null) {
                        this.i0.removeCallbacks(runnable);
                    }
                    int i3 = this.b;
                    if (i3 == k0) {
                        float f2 = x - this.d;
                        float f3 = y - this.e;
                        r rVar = this.c;
                        if (rVar != null) {
                            rVar.l(f2, f3, true);
                            o0(this.c.a);
                            if (Math.abs(this.f239f - motionEvent.getX()) > 10.0f || Math.abs(this.g - motionEvent.getY()) > 10.0f) {
                                i0(false, this.c.a);
                            }
                            invalidate();
                            p pVar2 = this.w;
                            if (pVar2 != null) {
                                pVar2.c(this.O, false);
                            }
                        }
                        this.d = x;
                        this.e = y;
                    } else if (i3 == m0) {
                        float f4 = this.d;
                        float f5 = x - f4;
                        float f6 = this.e;
                        float f7 = y - f6;
                        r rVar2 = this.c;
                        if (rVar2 != null) {
                            rVar2.o(f4, f6, f5, f7);
                            q0(this.c.a);
                            invalidate();
                        }
                        this.d = x;
                        this.e = y;
                    } else if (i3 == n0) {
                        boolean z2 = this.t == this.o || !this.M;
                        m1 m1Var2 = this.D;
                        if (m1Var2 != null && m1Var2.hashCode() == this.t) {
                            z2 = false;
                        }
                        int i4 = this.t;
                        if (i4 == this.p || i4 == this.q) {
                            z2 = false;
                        }
                        if (i4 == this.r || i4 == this.s) {
                            z2 = false;
                        }
                        m1 m1Var3 = this.C;
                        if (m1Var3 != null && i4 == m1Var3.hashCode()) {
                            z2 = false;
                        }
                        if (this.i.isEmpty() && (lSOSegmentLiveTest2 = this.N) != null && (touchPointLayer = lSOSegmentLiveTest2.getTouchPointLayer(x, y)) != null) {
                            if (!(touchPointLayer instanceof m1) || this.z == null || TextUtils.isEmpty(touchPointLayer.T()) || (pendantCustomEntity = this.z.get(touchPointLayer.T())) == null || !pendantCustomEntity.getIsFullScreen()) {
                                str = "";
                            } else {
                                str = pendantCustomEntity.getTier();
                                z = true;
                            }
                            if (!e0(touchPointLayer) ? !(!this.K || TextUtils.equals(this.g0, str)) : !(!this.K || TextUtils.equals(this.g0, "P"))) {
                                z = true;
                            }
                            if (!z && z2) {
                                this.t = touchPointLayer.hashCode();
                                if (this.c == null) {
                                    this.c = u0(this.N, touchPointLayer, true);
                                    r0(touchPointLayer);
                                }
                            }
                        }
                        r rVar3 = this.c;
                        if (rVar3 != null && z2) {
                            rVar3.j(x, y);
                            q0(this.c.a);
                            invalidate();
                        }
                    }
                } else if (i2 != 3) {
                    if (i2 == 5) {
                        Runnable runnable2 = this.h0;
                        if (runnable2 != null) {
                            this.i0.removeCallbacks(runnable2);
                        }
                        this.b = n0;
                        if (this.c != null) {
                            return onTouchEvent;
                        }
                        Iterator<Integer> it = this.i.keySet().iterator();
                        while (it.hasNext()) {
                            r rVar4 = this.i.get(it.next());
                            if (Z(rVar4, x, y)) {
                                if (this.c != null) {
                                    q0 = false;
                                }
                                this.c = rVar4;
                                q0 = true;
                                this.b = k0;
                                this.d = x;
                                this.e = y;
                                onTouchEvent = true;
                            }
                        }
                        if (onTouchEvent || this.c == null || this.b != j0) {
                            return onTouchEvent;
                        }
                        q0 = false;
                        this.c = null;
                        invalidate();
                        return onTouchEvent;
                    }
                    if (i2 != 6) {
                        return onTouchEvent;
                    }
                }
            }
            Log.e("aaaa", "ACTION_UP,ACTION_CANCEL,ACTION_POINTER_UP");
            Runnable runnable3 = this.h0;
            if (runnable3 != null) {
                this.i0.removeCallbacks(runnable3);
            }
            if (this.K && TextUtils.equals(this.g0, "P")) {
                v0("P");
            }
            if (this.b == n0 || this.l) {
                if ((Math.abs(motionEvent.getX() - this.f239f) > 10.0f || Math.abs(motionEvent.getY() - this.g) > 10.0f) && (pVar = this.w) != null) {
                    pVar.c(this.O, true);
                }
                if (this.x != null && this.O != null && (Math.abs(motionEvent.getX() - this.f239f) > 10.0f || Math.abs(motionEvent.getY() - this.g) > 10.0f)) {
                    this.x.a(this.O);
                    if (this.y != null && e0(this.O)) {
                        if (!this.K && (m1Var = this.I) != null && m1Var.f0()) {
                            m1 cameraLayer = this.A.getCameraLayer();
                            cameraLayer.k0(this.I.O(), this.I.P());
                            cameraLayer.D0(this.I.I(), this.I.H());
                            cameraLayer.B0(this.I.Q());
                        }
                        this.y.a(true);
                    }
                    o oVar = this.y;
                    if (oVar != null) {
                        oVar.b();
                    }
                }
            }
            if (!this.K && !glide.r_.a.n.d.e && i2 == 1) {
                this.l = false;
                W();
                this.c = null;
            }
            if (this.b == n0 && !this.l) {
                W();
                this.c = null;
            }
            r rVar5 = this.c;
            if (rVar5 != null) {
                rVar5.e();
            }
            t0();
            this.b = j0;
            return false;
        }
        this.f239f = motionEvent.getX();
        this.g = motionEvent.getY();
        Runnable runnable4 = this.h0;
        if (runnable4 != null) {
            this.i0.removeCallbacks(runnable4);
            this.h0 = null;
        }
        e eVar = new e(x, y);
        this.h0 = eVar;
        this.i0.removeCallbacks(eVar);
        this.i0.postDelayed(this.h0, 1000L);
        int i5 = -1;
        if (!this.i.isEmpty() || (lSOSegmentLiveTest = this.N) == null) {
            Runnable runnable5 = this.h0;
            if (runnable5 != null) {
                this.i0.removeCallbacks(runnable5);
            }
            Iterator<Integer> it2 = this.i.keySet().iterator();
            boolean z3 = false;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Integer next = it2.next();
                r rVar6 = this.i.get(next);
                if (!rVar6.t.contains(x, y)) {
                    if (!rVar6.r.contains(x, y)) {
                        if (!rVar6.s.contains(x, y)) {
                            if (!Y(rVar6.q, x, y)) {
                                if (rVar6.u.contains(x, y) && this.k) {
                                    this.c = rVar6;
                                    q0 = true;
                                    this.d = x;
                                    this.e = y;
                                    this.b = o0;
                                    n0(rVar6.a);
                                    invalidate();
                                    break;
                                }
                                if (Z(rVar6, x, y)) {
                                    this.c = rVar6;
                                    q0 = true;
                                    this.b = k0;
                                    this.d = x;
                                    this.e = y;
                                    invalidate();
                                    break;
                                }
                                p0();
                                z3 = true;
                            } else {
                                this.c = rVar6;
                                q0 = true;
                                this.b = m0;
                                this.d = x;
                                this.e = y;
                                break;
                            }
                        } else {
                            q0 = true;
                            this.c = rVar6;
                            this.b = p0;
                            s0(rVar6.a);
                            break;
                        }
                    } else {
                        i5 = next.intValue();
                        this.b = l0;
                        m0(rVar6.a);
                        break;
                    }
                } else {
                    W();
                    r rVar7 = this.c;
                    if (rVar7 != null) {
                        rVar7.e();
                        this.c = null;
                    }
                }
            }
            onTouchEvent = true;
            if (this.K) {
                return onTouchEvent;
            }
            if (z3) {
                W();
            }
            if (!onTouchEvent && this.c != null && this.b == j0) {
                q0 = false;
                this.c = null;
                invalidate();
            }
            if (i5 <= 0) {
                return onTouchEvent;
            }
            int i6 = this.b;
            if (i6 != l0 && i6 != o0) {
                return onTouchEvent;
            }
            this.i.remove(Integer.valueOf(i5));
            this.b = j0;
            invalidate();
            return onTouchEvent;
        }
        m1 touchPointLayer2 = lSOSegmentLiveTest.getTouchPointLayer(x, y);
        if (touchPointLayer2 != null) {
            this.t = touchPointLayer2.hashCode();
        }
        return true;
    }

    public final void p0() {
        if (this.e0 != null) {
            post(new b());
        }
    }

    public final void q0(m1 m1Var) {
        if (this.e0 != null) {
            post(new m(m1Var));
        }
    }

    public final void r0(m1 m1Var) {
        if (this.e0 != null) {
            post(new i(m1Var));
        }
    }

    public final void s0(m1 m1Var) {
        if (this.K || this.e0 == null) {
            return;
        }
        post(new k(m1Var));
    }

    public void setAddPendantMap(Map<String, PendantCustomEntity> map) {
        this.z = map;
    }

    public void setCameraLayerHashCode(int i2) {
        this.o = i2;
    }

    public void setCompareLayer(m1 m1Var) {
        this.D = m1Var;
    }

    public void setDeleteScaleIcon(Bitmap bitmap, Bitmap bitmap2) {
        s0 = bitmap;
        v0 = bitmap2;
    }

    public void setDisableSelectLine(boolean z) {
        r0 = z;
    }

    public void setDjwIsConnect(boolean z) {
        this.S = z;
    }

    public void setDjwLayer(m1 m1Var) {
        this.B = m1Var;
    }

    public void setEditTier(String str) {
        this.g0 = str;
    }

    public void setEditTier(boolean z) {
        this.K = z;
    }

    public void setFenShenNull() {
        this.F = null;
        this.G = null;
        this.H = null;
        this.q = 0;
        this.r = 0;
        this.s = 0;
    }

    public void setFenShenZSLayer(m1 m1Var) {
        if (this.E != null || m1Var == null) {
            return;
        }
        this.E = m1Var;
        this.p = m1Var.hashCode();
    }

    public void setFenShenZSLayer2(m1 m1Var) {
        if (this.F != null || m1Var == null) {
            return;
        }
        this.F = m1Var;
        this.q = m1Var.hashCode();
    }

    public void setFenShenZSLayer234(m1 m1Var, m1 m1Var2, m1 m1Var3) {
        if (this.F == null && m1Var != null) {
            this.F = m1Var;
            this.q = m1Var.hashCode();
        }
        if (this.G == null && m1Var2 != null) {
            this.G = m1Var2;
            this.r = m1Var2.hashCode();
        }
        if (this.H != null || m1Var3 == null) {
            return;
        }
        this.H = m1Var3;
        this.s = m1Var3.hashCode();
    }

    public void setIShowCloseFrameCallback(p pVar) {
        this.w = pVar;
    }

    public void setIZoomCheckCallback(q qVar) {
        this.v = qVar;
    }

    public void setIsShowDjwFrame(boolean z) {
        this.Q = z;
        if (this.R && this.Q) {
            this.Q = false;
        }
        glide.w_.a.m.a.b("aaat", "setIsShowDjwFrame_isShowDjwFrame:" + z);
        if (z && this.C == null) {
            glide.w_.a.m.a.b("aaat", "addForeGroundLayer:");
            this.A.addForeGroundLayer(new a());
        }
    }

    public void setLayerHeight(float f2) {
        this.n = f2;
    }

    public void setLayerWidth(float f2) {
        this.m = f2;
    }

    public void setLocusAnimPop(LocusAnimPop locusAnimPop) {
        this.L = locusAnimPop;
    }

    public void setLoop(boolean z) {
        this.c0 = z;
    }

    public void setOnLayerTouchListener(s sVar) {
        this.e0 = sVar;
    }

    public void setPendantLayerMoveCallback(glide.q_.a.a aVar) {
        this.x = aVar;
    }

    public void setPortraitRecord(boolean z) {
        if (this.u != z) {
            invalidate();
        }
        this.u = z;
    }

    public void setPortraitRecordCallback(o oVar) {
        this.y = oVar;
    }

    public void setProtect(boolean z) {
        this.M = z;
    }

    public void setSelLocusChange(int i2) {
        for (int i3 = 0; i3 < this.a0.size(); i3++) {
            LocusView locusView = this.a0.get(i3);
            locusView.setIsSel(false);
            if (i2 == i3) {
                locusView.setIsSel(true);
            }
        }
    }

    public void setShootVideoCamera(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.A = lSOSegmentLiveTest;
    }

    public void setShowCut(boolean z) {
        m1 m1Var;
        this.R = z;
        if (!z || (m1Var = this.C) == null) {
            return;
        }
        m1Var.G0(false);
    }

    public void setShowFrame(boolean z) {
        this.i0.post(new f(z));
    }

    public void setShowFrame(boolean z, String str) {
        if (z) {
            v0(str);
        } else {
            W();
        }
    }

    public void setShowLocus(boolean z) {
        this.b0 = z;
        if (z) {
            return;
        }
        w0(new ArrayList());
    }

    public void setShowMirrorIcon(boolean z) {
        this.k = z;
        invalidate();
    }

    public void setTouchEnable(boolean z) {
        this.f0 = z;
    }

    public void setTouchPlayer(LSOSegmentLiveTest lSOSegmentLiveTest) {
        this.N = lSOSegmentLiveTest;
        j0();
    }

    public void setTouchPlayer(LSOSegmentLiveTest lSOSegmentLiveTest, boolean z) {
        this.N = lSOSegmentLiveTest;
        if (z) {
            j0();
        }
    }

    public void setTsLayer(m1 m1Var) {
        this.I = m1Var;
    }

    public final void t0() {
        if (this.e0 != null) {
            post(new c());
        }
    }

    public r u0(LSOSegmentLiveTest lSOSegmentLiveTest, m1 m1Var, boolean z) {
        this.N = lSOSegmentLiveTest;
        this.O = m1Var;
        X();
        this.l = z;
        r rVar = new r(getContext(), getWidth(), getHeight());
        rVar.c(m1Var, this);
        LinkedHashMap<Integer, r> linkedHashMap = this.i;
        int i2 = this.a + 1;
        this.a = i2;
        linkedHashMap.put(Integer.valueOf(i2), rVar);
        invalidate();
        return rVar;
    }

    public void v0(String str) {
        m1 m1Var;
        if (this.A == null || TextUtils.isEmpty(str)) {
            return;
        }
        m1 m1Var2 = null;
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case 65:
                if (str.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (str.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (str.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 68:
                if (str.equals("D")) {
                    c2 = 3;
                    break;
                }
                break;
            case 80:
                if (str.equals("P")) {
                    c2 = 4;
                    break;
                }
                break;
            case 85:
                if (str.equals("U")) {
                    c2 = 5;
                    break;
                }
                break;
            case 86:
                if (str.equals("V")) {
                    c2 = 6;
                    break;
                }
                break;
            case 87:
                if (str.equals("W")) {
                    c2 = 7;
                    break;
                }
                break;
            case 2653:
                if (str.equals("T1")) {
                    c2 = '\b';
                    break;
                }
                break;
            case 679362:
                if (str.equals("前景")) {
                    c2 = '\t';
                    break;
                }
                break;
            case 1048355:
                if (str.equals("背景")) {
                    c2 = '\n';
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
            case 2:
            case 5:
            case 6:
            case 7:
            case '\b':
                m1Var2 = c0(str);
                break;
            case 3:
                if (this.S && (m1Var = this.B) != null && m1Var.f0()) {
                    m1Var2 = this.B;
                    break;
                }
                break;
            case 4:
                m1Var2 = this.A.getCameraLayer();
                break;
            case '\t':
            case '\n':
                X();
                break;
        }
        if (this.N == null || m1Var2 == null) {
            X();
            return;
        }
        this.t = m1Var2.hashCode();
        this.c = u0(this.N, m1Var2, true);
        this.O = m1Var2;
    }

    public void w0(List<BgBean.locusAnimBean> list) {
        if (this.A == null) {
            return;
        }
        try {
            this.P = true;
            this.U.reset();
            this.V.setAntiAlias(true);
            this.V.setColor(getResources().getColor(2131099969));
            this.V.setStrokeWidth(glide.w_.a.m.c.i(3.0f));
            this.V.setStyle(Paint.Style.STROKE);
            this.W.clear();
            if (this.b0) {
                this.W.addAll(list);
            }
            for (LocusView locusView : this.a0) {
                this.A.removeView(locusView);
                if (this.d0.size() < 60) {
                    this.d0.add(locusView);
                }
            }
            new h(list).start();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void x0(m1 m1Var) {
        File externalFilesDir = glide.w_.a.b.c.i().j().getExternalFilesDir("frame_fillet");
        File file = new File(externalFilesDir.getAbsolutePath() + "/img_djw_frame.png");
        if (!file.exists()) {
            glide.w_.a.m.c.a("img_djw_frame.png", "/img_djw_frame.png", externalFilesDir);
        }
        m1Var.L0(file.getAbsolutePath(), new g(m1Var));
    }

    public void y0(float f2) {
        r rVar = this.c;
        if (rVar != null) {
            rVar.k(f2);
            invalidate();
        }
    }

    public void z0(float f2, float f3) {
        r rVar = this.c;
        if (rVar != null) {
            rVar.l(f2, f3, false);
            invalidate();
        }
    }
}
