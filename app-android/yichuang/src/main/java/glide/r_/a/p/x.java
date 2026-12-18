package glide.r_.a.p;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import com.luxin.yichuang.template.db.entity.PendantCustomEntity;
import com.luxin.yichuang.view.langsong.LSOSegmentLiveTest;
import glide.a_.c_.m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: MyAnimationUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class x {
    public static glide.r_.a.g.d a;
    public static LSOSegmentLiveTest b;
    public static float c;
    public static float d;
    public static float e;

    /* renamed from: f, reason: collision with root package name */
    public static float f385f;
    public static float g;
    public static float h;
    public static float i;

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class a extends TimerTask {
        public final /* synthetic */ long[] a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float c;
        public final /* synthetic */ m1 d;
        public final /* synthetic */ boolean e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List f386f;
        public final /* synthetic */ Timer g;
        public final /* synthetic */ float h;
        public final /* synthetic */ i i;

        public a(long[] jArr, float[] fArr, float f2, m1 m1Var, boolean z, List list, Timer timer, float f3, i iVar) {
            this.a = jArr;
            this.b = fArr;
            this.c = f2;
            this.d = m1Var;
            this.e = z;
            this.f386f = list;
            this.g = timer;
            this.h = f3;
            this.i = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.g.cancel();
            try {
                this.d.y0(this.h);
                if (this.e) {
                    x.i(this.h, this.f386f);
                }
            } catch (Exception unused) {
            }
            this.i.a(this);
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long[] jArr = this.a;
            jArr[0] = jArr[0] - 15;
            float[] fArr = this.b;
            fArr[0] = fArr[0] + this.c;
            if (fArr[0] > 1.0f) {
                fArr[0] = 1.0f;
            }
            this.d.y0(fArr[0]);
            if (this.e) {
                x.i(this.b[0], this.f386f);
            }
            if (this.a[0] <= 0) {
                cancel();
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b extends TimerTask {
        public final /* synthetic */ float[] a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ m1 d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f387f;
        public final /* synthetic */ List g;
        public final /* synthetic */ long[] h;
        public final /* synthetic */ Timer i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ i l;

        public b(float[] fArr, float f2, float f3, m1 m1Var, float f4, boolean z, List list, long[] jArr, Timer timer, float f5, float f6, i iVar) {
            this.a = fArr;
            this.b = f2;
            this.c = f3;
            this.d = m1Var;
            this.e = f4;
            this.f387f = z;
            this.g = list;
            this.h = jArr;
            this.i = timer;
            this.j = f5;
            this.k = f6;
            this.l = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.i.cancel();
            try {
                glide.r_.a.g.d dVar = x.a;
                if (dVar != null) {
                    dVar.m1();
                }
                this.d.k0(this.j, this.k);
                if (this.f387f) {
                    x.w(this.d.I(), this.d.H(), this.d.I(), this.d.H(), this.a[0], this.d.P(), this.c, this.d.P(), this.g);
                }
            } catch (Exception unused) {
            }
            i iVar = this.l;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            float[] fArr = this.a;
            float f2 = fArr[0];
            fArr[0] = fArr[0] + this.b;
            float f3 = fArr[0];
            float f4 = this.c;
            if (f3 >= f4) {
                fArr[0] = f4;
            }
            try {
                glide.r_.a.g.d dVar = x.a;
                if (dVar != null) {
                    dVar.m1();
                }
                this.d.k0(this.a[0], this.e);
                if (this.f387f) {
                    x.w(this.d.I(), this.d.H(), this.d.I(), this.d.H(), f2, this.d.P(), this.a[0], this.d.P(), this.g);
                }
            } catch (Exception unused) {
            }
            long[] jArr = this.h;
            jArr[0] = jArr[0] - 15;
            if (jArr[0] <= 0) {
                cancel();
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class c extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f388f;
        public final /* synthetic */ List g;
        public final /* synthetic */ long[] h;
        public final /* synthetic */ Timer i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ i l;

        public c(m1 m1Var, float[] fArr, float f2, float f3, float f4, boolean z, List list, long[] jArr, Timer timer, float f5, float f6, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f388f = z;
            this.g = list;
            this.h = jArr;
            this.i = timer;
            this.j = f5;
            this.k = f6;
            this.l = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.i.cancel();
            try {
                if (this.a != null) {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.j, this.k);
                    if (this.f388f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), this.b[0], this.a.P(), this.d, this.a.P(), this.g);
                    }
                }
            } catch (Exception unused) {
            }
            i iVar = this.l;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.a != null) {
                float[] fArr = this.b;
                float f2 = fArr[0];
                fArr[0] = fArr[0] + this.c;
                float f3 = fArr[0];
                float f4 = this.d;
                if (f3 <= f4) {
                    fArr[0] = f4;
                }
                try {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.b[0], this.e);
                    if (this.f388f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), f2, this.a.P(), this.b[0], this.a.P(), this.g);
                    }
                } catch (Exception unused) {
                }
                long[] jArr = this.h;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class d extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f389f;
        public final /* synthetic */ List g;
        public final /* synthetic */ long[] h;
        public final /* synthetic */ Timer i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ i l;

        public d(m1 m1Var, float[] fArr, float f2, float f3, float f4, boolean z, List list, long[] jArr, Timer timer, float f5, float f6, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f389f = z;
            this.g = list;
            this.h = jArr;
            this.i = timer;
            this.j = f5;
            this.k = f6;
            this.l = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.i.cancel();
            try {
                if (this.a != null) {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.j, this.k);
                    if (this.f389f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), this.a.O(), this.b[0], this.a.O(), this.d, this.g);
                    }
                }
            } catch (Exception unused) {
            }
            i iVar = this.l;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.a != null) {
                float[] fArr = this.b;
                float f2 = fArr[0];
                fArr[0] = fArr[0] + this.c;
                float f3 = fArr[0];
                float f4 = this.d;
                if (f3 >= f4) {
                    fArr[0] = f4;
                }
                try {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.e, this.b[0]);
                    if (this.f389f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), this.a.O(), f2, this.a.O(), this.b[0], this.g);
                    }
                } catch (Exception unused) {
                }
                long[] jArr = this.h;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class e extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f390f;
        public final /* synthetic */ List g;
        public final /* synthetic */ long[] h;
        public final /* synthetic */ Timer i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ i l;

        public e(m1 m1Var, float[] fArr, float f2, float f3, float f4, boolean z, List list, long[] jArr, Timer timer, float f5, float f6, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = f2;
            this.d = f3;
            this.e = f4;
            this.f390f = z;
            this.g = list;
            this.h = jArr;
            this.i = timer;
            this.j = f5;
            this.k = f6;
            this.l = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.i.cancel();
            try {
                if (this.a != null) {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.j, this.k);
                    if (this.f390f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), this.a.O(), this.b[0], this.a.O(), this.d, this.g);
                    }
                }
            } catch (Exception unused) {
            }
            i iVar = this.l;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.a != null) {
                float[] fArr = this.b;
                float f2 = fArr[0];
                fArr[0] = fArr[0] + this.c;
                float f3 = fArr[0];
                float f4 = this.d;
                if (f3 <= f4) {
                    fArr[0] = f4;
                }
                try {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.e, this.b[0]);
                    if (this.f390f) {
                        x.w(this.a.I(), this.a.H(), this.a.I(), this.a.H(), this.a.O(), f2, this.a.O(), this.b[0], this.g);
                    }
                } catch (Exception unused) {
                }
                long[] jArr = this.h;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class f extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float[] c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f391f;
        public final /* synthetic */ float g;
        public final /* synthetic */ boolean h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ List k;
        public final /* synthetic */ float l;
        public final /* synthetic */ float m;
        public final /* synthetic */ long[] n;
        public final /* synthetic */ Timer o;
        public final /* synthetic */ i p;

        public f(m1 m1Var, float[] fArr, float[] fArr2, float f2, float f3, float f4, float f5, boolean z, float f6, float f7, List list, float f8, float f9, long[] jArr, Timer timer, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = fArr2;
            this.d = f2;
            this.e = f3;
            this.f391f = f4;
            this.g = f5;
            this.h = z;
            this.i = f6;
            this.j = f7;
            this.k = list;
            this.l = f8;
            this.m = f9;
            this.n = jArr;
            this.o = timer;
            this.p = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.o.cancel();
            try {
                m1 m1Var = this.a;
                if (m1Var != null) {
                    m1Var.D0(this.f391f, this.g);
                    this.a.k0(this.l, this.m);
                    if (this.h) {
                        float f2 = this.b[0];
                        float f3 = this.c[0];
                        float f4 = this.f391f;
                        float f5 = this.g;
                        float f6 = this.i;
                        float f7 = this.j;
                        x.w(f2, f3, f4, f5, f6, f7, f6, f7, this.k);
                    }
                }
            } catch (Exception unused) {
            }
            i iVar = this.p;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float[] fArr = this.b;
                float f2 = fArr[0];
                float[] fArr2 = this.c;
                float f3 = fArr2[0];
                fArr[0] = fArr[0] + this.d;
                fArr2[0] = fArr2[0] + this.e;
                float f4 = fArr[0];
                float f5 = this.f391f;
                if (f4 >= f5 || fArr2[0] >= this.g) {
                    fArr[0] = f5;
                    fArr2[0] = this.g;
                }
                float f6 = fArr[0];
                float f7 = fArr2[0];
                m1Var.D0(fArr[0], fArr2[0]);
                if (this.h) {
                    float f8 = this.i;
                    float f9 = this.j;
                    x.w(f2, f3, f6, f7, f8, f9, f8, f9, this.k);
                }
                try {
                    this.a.k0(this.l, this.m);
                } catch (Exception unused) {
                }
                long[] jArr = this.n;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class g extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float[] c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float[] f392f;
        public final /* synthetic */ float[] g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float l;
        public final /* synthetic */ float m;
        public final /* synthetic */ boolean n;
        public final /* synthetic */ List o;
        public final /* synthetic */ long[] p;
        public final /* synthetic */ Timer q;
        public final /* synthetic */ float r;
        public final /* synthetic */ float s;
        public final /* synthetic */ i t;

        public g(m1 m1Var, float[] fArr, float[] fArr2, float f2, float f3, float[] fArr3, float[] fArr4, float f4, float f5, float f6, float f7, float f8, float f9, boolean z, List list, long[] jArr, Timer timer, float f10, float f11, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = fArr2;
            this.d = f2;
            this.e = f3;
            this.f392f = fArr3;
            this.g = fArr4;
            this.h = f4;
            this.i = f5;
            this.j = f6;
            this.k = f7;
            this.l = f8;
            this.m = f9;
            this.n = z;
            this.o = list;
            this.p = jArr;
            this.q = timer;
            this.r = f10;
            this.s = f11;
            this.t = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.q.cancel();
            try {
                m1 m1Var = this.a;
                if (m1Var != null) {
                    m1Var.D0(this.j, this.k);
                    this.a.k0(this.l, this.m);
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    if (this.n) {
                        x.w(this.b[0], this.c[0], this.j, this.k, this.f392f[0], this.g[0], this.r, this.s, this.o);
                    }
                }
            } catch (Exception unused) {
            }
            i iVar = this.t;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float[] fArr = this.b;
                float f2 = fArr[0];
                float[] fArr2 = this.c;
                float f3 = fArr2[0];
                fArr[0] = fArr[0] + this.d;
                fArr2[0] = fArr2[0] + this.e;
                float f4 = fArr[0];
                float f5 = fArr2[0];
                float[] fArr3 = this.f392f;
                float f6 = fArr3[0];
                float[] fArr4 = this.g;
                float f7 = fArr4[0];
                fArr3[0] = fArr3[0] + this.h;
                fArr4[0] = fArr4[0] + this.i;
                float f8 = fArr[0];
                float f9 = this.j;
                if (f8 <= f9 || fArr2[0] <= this.k) {
                    fArr[0] = f9;
                    float f10 = this.k;
                    fArr2[0] = f10;
                    fArr3[0] = this.l;
                    fArr4[0] = this.m;
                    f5 = f10;
                    f4 = f9;
                }
                m1Var.D0(fArr[0], fArr2[0]);
                try {
                    glide.r_.a.g.d dVar = x.a;
                    if (dVar != null) {
                        dVar.m1();
                    }
                    this.a.k0(this.f392f[0], this.g[0]);
                    if (this.n) {
                        x.w(f2, f3, f4, f5, f6, f7, this.f392f[0], this.g[0], this.o);
                    }
                } catch (Exception unused) {
                }
                long[] jArr = this.p;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class h extends TimerTask {
        public final /* synthetic */ m1 a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ float[] c;
        public final /* synthetic */ float d;
        public final /* synthetic */ float e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float[] f393f;
        public final /* synthetic */ float[] g;
        public final /* synthetic */ float h;
        public final /* synthetic */ float i;
        public final /* synthetic */ float j;
        public final /* synthetic */ float k;
        public final /* synthetic */ float l;
        public final /* synthetic */ float m;
        public final /* synthetic */ List n;
        public final /* synthetic */ long[] o;
        public final /* synthetic */ Timer p;
        public final /* synthetic */ i q;

        public h(m1 m1Var, float[] fArr, float[] fArr2, float f2, float f3, float[] fArr3, float[] fArr4, float f4, float f5, float f6, float f7, float f8, float f9, List list, long[] jArr, Timer timer, i iVar) {
            this.a = m1Var;
            this.b = fArr;
            this.c = fArr2;
            this.d = f2;
            this.e = f3;
            this.f393f = fArr3;
            this.g = fArr4;
            this.h = f4;
            this.i = f5;
            this.j = f6;
            this.k = f7;
            this.l = f8;
            this.m = f9;
            this.n = list;
            this.o = jArr;
            this.p = timer;
            this.q = iVar;
        }

        @Override // java.util.TimerTask
        public boolean cancel() {
            this.p.cancel();
            try {
                float f2 = this.b[0];
                float f3 = this.c[0];
                float f4 = this.j;
                float f5 = this.k;
                float f6 = this.f393f[0];
                float f7 = this.g[0];
                float f8 = this.l;
                float f9 = this.m;
                this.a.D0(f4, f5);
                this.a.k0(f8, f9);
                x.w(f2, f3, f4, f5, f6, f7, f8, f9, this.n);
            } catch (Exception unused) {
            }
            i iVar = this.q;
            if (iVar != null) {
                iVar.a(this);
            }
            return super.cancel();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            m1 m1Var = this.a;
            if (m1Var != null) {
                float[] fArr = this.b;
                char c = 0;
                float f2 = fArr[0];
                float[] fArr2 = this.c;
                float f3 = fArr2[0];
                float f4 = fArr[0];
                float f5 = this.d;
                fArr[0] = f4 + f5;
                fArr2[0] = fArr2[0] + this.e;
                float[] fArr3 = this.f393f;
                float f6 = fArr3[0];
                float[] fArr4 = this.g;
                float f7 = fArr4[0];
                float f8 = fArr3[0];
                float f9 = this.h;
                fArr3[0] = f8 + f9;
                float f10 = fArr4[0];
                float f11 = this.i;
                fArr4[0] = f10 + f11;
                float f12 = 0.0f;
                if (f5 > 0.0f) {
                    float f13 = fArr[0];
                    float f14 = this.j;
                    if (f13 <= f14) {
                        if (fArr2[0] > this.k) {
                            c = 0;
                        } else {
                            c = 0;
                            f12 = 0.0f;
                        }
                    }
                    fArr[c] = f14;
                    fArr2[c] = this.k;
                    f12 = 0.0f;
                }
                if (f5 < f12) {
                    float f15 = fArr[c];
                    float f16 = this.j;
                    if (f15 < f16 || fArr2[c] < this.k) {
                        fArr[c] = f16;
                        fArr2[c] = this.k;
                    }
                }
                if (f9 > 0.0f) {
                    float f17 = fArr3[c];
                    float f18 = this.l;
                    if (f17 > f18) {
                        fArr3[c] = f18;
                    }
                }
                if (f11 > 0.0f) {
                    float f19 = fArr4[c];
                    float f20 = this.m;
                    if (f19 > f20) {
                        fArr4[c] = f20;
                    }
                }
                if (f9 < 0.0f) {
                    float f21 = fArr3[c];
                    float f22 = this.l;
                    if (f21 < f22) {
                        fArr3[c] = f22;
                    }
                }
                if (f11 < 0.0f) {
                    float f23 = fArr4[c];
                    float f24 = this.m;
                    if (f23 < f24) {
                        fArr4[c] = f24;
                    }
                }
                float f25 = fArr[c];
                float f26 = fArr2[c];
                float f27 = fArr3[c];
                float f28 = fArr4[c];
                m1Var.D0(f25, f26);
                this.a.k0(f27, f28);
                x.w(f2, f3, f25, f26, f6, f7, f27, f28, this.n);
                long[] jArr = this.o;
                jArr[0] = jArr[0] - 15;
                if (jArr[0] <= 0) {
                    cancel();
                }
            }
        }
    }

    /* compiled from: MyAnimationUtils.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface i {
        void a(TimerTask timerTask);
    }

    public static TimerTask A(String str, long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1367982385:
                if (str.equals("big_to_smaller")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1118360059:
                if (str.equals("top_to_bottom")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1085344219:
                if (str.equals("bottom_to_top")) {
                    c2 = 2;
                    break;
                }
                break;
            case -87315416:
                if (str.equals("right_to_left")) {
                    c2 = 3;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 4;
                    break;
                }
                break;
            case 664462176:
                if (str.equals("small_to_bigger")) {
                    c2 = 5;
                    break;
                }
                break;
            case 1553519760:
                if (str.equals("left_to_right")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return r(j, m1Var, iVar, f2, f3, z);
            case 1:
                return s(j, m1Var, iVar, f2, f3, z);
            case 2:
                return o(j, m1Var, iVar, f2, f3, z);
            case 3:
                return q(j, m1Var, iVar, f2, f3, z);
            case 4:
                return h(j, m1Var, iVar, f2, f3, z);
            case 5:
                return n(j, m1Var, iVar, f2, f3, z);
            case 6:
                return p(j, m1Var, iVar, f2, f3, z);
            default:
                iVar.a(null);
                return null;
        }
    }

    public static void a(View view, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setRepeatCount(-1);
        view.startAnimation(alphaAnimation);
    }

    public static void b(View view, long j) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(2.0f, 1.0f, 2.0f, 1.0f, view.getWidth() / 2, view.getHeight() / 2);
        scaleAnimation.setDuration(j);
        scaleAnimation.setRepeatCount(-1);
        view.startAnimation(scaleAnimation);
    }

    public static void c(View view, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, view.getHeight(), 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setRepeatCount(-1);
        view.startAnimation(translateAnimation);
    }

    public static void d(View view, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(-view.getWidth(), 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setRepeatCount(-1);
        view.startAnimation(translateAnimation);
    }

    public static void e(View view, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(view.getWidth(), 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setRepeatCount(-1);
        view.startAnimation(translateAnimation);
    }

    public static void f(View view, long j) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, view.getWidth() / 2, view.getHeight() / 2);
        scaleAnimation.setDuration(j);
        scaleAnimation.setRepeatCount(-1);
        view.startAnimation(scaleAnimation);
    }

    public static void g(View view, long j) {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, -view.getHeight(), 0.0f);
        translateAnimation.setDuration(j);
        translateAnimation.setRepeatCount(-1);
        view.startAnimation(translateAnimation);
    }

    public static TimerTask h(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        float f4;
        float f5;
        String J = m1Var.J();
        J.hashCode();
        char c2 = 65535;
        switch (J.hashCode()) {
            case 65:
                if (J.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (J.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (J.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 85:
                if (J.equals("U")) {
                    c2 = 3;
                    break;
                }
                break;
            case 86:
                if (J.equals("V")) {
                    c2 = 4;
                    break;
                }
                break;
            case 87:
                if (J.equals("W")) {
                    c2 = 5;
                    break;
                }
                break;
            case 2011082565:
                if (J.equals("Camera")) {
                    c2 = 6;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                f4 = d;
                f5 = f4;
                break;
            case 1:
                f4 = e;
                f5 = f4;
                break;
            case 2:
                f4 = f385f;
                f5 = f4;
                break;
            case 3:
                f4 = g;
                f5 = f4;
                break;
            case 4:
                f4 = h;
                f5 = f4;
                break;
            case 5:
                f4 = i;
                f5 = f4;
                break;
            case 6:
                f4 = c;
                f5 = f4;
                break;
            default:
                f5 = 1.0f;
                break;
        }
        glide.w_.a.m.a.b("aaae", "lsoCamLayer.getName():" + m1Var.J() + ",startAlpha:" + f5);
        StringBuilder sb = new StringBuilder();
        sb.append(j);
        sb.append("");
        float parseFloat = f5 / (Float.parseFloat(sb.toString()) / 15.0f);
        long[] jArr = {j};
        float[] fArr = {0.0f};
        List arrayList = new ArrayList();
        if (z) {
            arrayList = j();
        }
        List list = arrayList;
        Timer timer = new Timer();
        a aVar = new a(jArr, fArr, parseFloat, m1Var, z, list, timer, f5, iVar);
        timer.schedule(aVar, 0L, 15L);
        return aVar;
    }

    public static void i(float f2, List<m1> list) {
        if (list.size() == 0) {
            return;
        }
        Iterator<m1> it = list.iterator();
        while (it.hasNext()) {
            it.next().y0(f2);
        }
    }

    public static List<m1> j() {
        ArrayList arrayList = new ArrayList();
        for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.f()) {
            Iterator<m1> it = b.getOverLayerList().iterator();
            while (true) {
                if (it.hasNext()) {
                    m1 next = it.next();
                    if (!TextUtils.isEmpty(next.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(next.T()) && next.H() > 0.0f && next.I() > 0.0f && next.K() > 0.0f) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        arrayList.addAll(a.f0());
        if (a.l0() != null) {
            arrayList.add(a.l0());
        }
        return arrayList;
    }

    public static m1 k() {
        return b.getCameraLayer();
    }

    public static m1 l(String str) {
        for (PendantCustomEntity pendantCustomEntity : glide.r_.a.n.d.g()) {
            if (TextUtils.equals(str, pendantCustomEntity.getTier())) {
                for (m1 m1Var : b.getOverLayerList()) {
                    if (!TextUtils.isEmpty(m1Var.T()) && pendantCustomEntity.getId().longValue() == Long.parseLong(m1Var.T())) {
                        return m1Var;
                    }
                }
            }
        }
        return null;
    }

    public static TimerTask m(long j, m1 m1Var, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, i iVar) {
        long[] jArr = {j};
        float parseFloat = Float.parseFloat(jArr[0] + "") / 15.0f;
        List<m1> j2 = j();
        Timer timer = new Timer();
        h hVar = new h(m1Var, new float[]{f2}, new float[]{f3}, (f6 - f2) / parseFloat, (f7 - f3) / parseFloat, new float[]{f4}, new float[]{f5}, (f8 - f4) / parseFloat, (f9 - f5) / parseFloat, f6, f7, f8, f9, j2, jArr, timer, iVar);
        timer.schedule(hVar, 0L, 15L);
        return hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TimerTask n(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        List list;
        float I = m1Var.I();
        float H = m1Var.H();
        long[] jArr = {j};
        float parseFloat = Float.parseFloat(jArr[0] + "") / 15.0f;
        float[] fArr = {m1Var.I() / 100.0f};
        float[] fArr2 = {m1Var.H() / 100.0f};
        float f4 = (I - fArr[0]) / parseFloat;
        float f5 = (H - fArr2[0]) / parseFloat;
        List arrayList = new ArrayList();
        if (z) {
            List j2 = j();
            w(I, H, fArr[0], fArr2[0], f2, f3, f2, f3, j2);
            list = j2;
        } else {
            list = arrayList;
        }
        Timer timer = new Timer();
        f fVar = new f(m1Var, fArr, fArr2, f4, f5, I, H, z, f2, f3, list, f2, f3, jArr, timer, iVar);
        timer.schedule(fVar, 0L, 15L);
        return fVar;
    }

    public static TimerTask o(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        float H = m1Var.H();
        long[] jArr = {j};
        float parseFloat = Float.parseFloat(jArr[0] + "") / 15.0f;
        float[] fArr = {((float) glide.w_.a.m.c.x()) + (H / 2.0f)};
        float f4 = (f3 - fArr[0]) / parseFloat;
        m1Var.k0(f2, fArr[0]);
        List arrayList = new ArrayList();
        if (z) {
            arrayList = j();
            w(m1Var.I(), m1Var.H(), m1Var.I(), m1Var.H(), f2, f3, f2, fArr[0], arrayList);
        }
        Timer timer = new Timer();
        e eVar = new e(m1Var, fArr, f4, f3, f2, z, arrayList, jArr, timer, f2, f3, iVar);
        timer.schedule(eVar, 0L, 15L);
        return eVar;
    }

    public static TimerTask p(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        long[] jArr = {j};
        float[] fArr = {-(m1Var.I() / 2.0f)};
        float parseFloat = (f2 - fArr[0]) / (Float.parseFloat(jArr[0] + "") / 15.0f);
        m1Var.k0(fArr[0], f3);
        List arrayList = new ArrayList();
        if (z) {
            arrayList = j();
            w(m1Var.I(), m1Var.H(), m1Var.I(), m1Var.H(), f2, f3, fArr[0], f3, arrayList);
        }
        Timer timer = new Timer();
        b bVar = new b(fArr, parseFloat, f2, m1Var, f3, z, arrayList, jArr, timer, f2, f3, iVar);
        timer.schedule(bVar, 0L, 15L);
        return bVar;
    }

    public static TimerTask q(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        float I = m1Var.I();
        long[] jArr = {j};
        float parseFloat = Float.parseFloat(jArr[0] + "") / 15.0f;
        float[] fArr = {((float) glide.w_.a.m.c.y()) + (I / 2.0f)};
        float f4 = (f2 - fArr[0]) / parseFloat;
        m1Var.k0(fArr[0], f3);
        List arrayList = new ArrayList();
        if (z) {
            arrayList = j();
            w(m1Var.I(), m1Var.H(), m1Var.I(), m1Var.H(), f2, f3, fArr[0], f3, arrayList);
        }
        Timer timer = new Timer();
        c cVar = new c(m1Var, fArr, f4, f2, f3, z, arrayList, jArr, timer, f2, f3, iVar);
        timer.schedule(cVar, 0L, 15L);
        return cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TimerTask r(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        float[] fArr;
        float[] fArr2;
        List list;
        float I = m1Var.I();
        float H = m1Var.H();
        long[] jArr = {j};
        float parseFloat = Float.parseFloat(jArr[0] + "") / 15.0f;
        if (z) {
            b.getCameraLayer().j0();
        }
        float[] fArr3 = {I * 1.5f};
        float[] fArr4 = {1.5f * H};
        if (z) {
            fArr3[0] = b.getCameraLayer().I();
            fArr4[0] = b.getCameraLayer().H();
        }
        float f4 = (I - fArr3[0]) / parseFloat;
        float f5 = (H - fArr4[0]) / parseFloat;
        float[] fArr5 = {f2};
        float[] fArr6 = {f3};
        if (z) {
            fArr5[0] = b.getCameraLayer().O();
            fArr6[0] = b.getCameraLayer().P();
        }
        float f6 = (f2 - fArr5[0]) / parseFloat;
        float f7 = (f3 - fArr6[0]) / parseFloat;
        List arrayList = new ArrayList();
        if (z) {
            List j2 = j();
            fArr = fArr5;
            fArr2 = fArr4;
            w(I, H, fArr3[0], fArr4[0], f2, f3, fArr5[0], fArr6[0], j2);
            list = j2;
        } else {
            fArr = fArr5;
            fArr2 = fArr4;
            list = arrayList;
        }
        if (!z) {
            m1Var.D0(fArr3[0], fArr2[0]);
            m1Var.k0(m1Var.S() / 2.0f, m1Var.R() / 2.0f);
        }
        Timer timer = new Timer();
        g gVar = new g(m1Var, fArr3, fArr2, f4, f5, fArr, fArr6, f6, f7, I, H, f2, f3, z, list, jArr, timer, f2, f3, iVar);
        timer.schedule(gVar, 0L, 15L);
        return gVar;
    }

    public static TimerTask s(long j, m1 m1Var, i iVar, float f2, float f3, boolean z) {
        long[] jArr = {j};
        float[] fArr = {-(m1Var.H() / 2.0f)};
        float parseFloat = (f3 - fArr[0]) / (Float.parseFloat(jArr[0] + "") / 15.0f);
        m1Var.k0(f2, fArr[0]);
        List arrayList = new ArrayList();
        if (z) {
            arrayList = j();
            w(m1Var.I(), m1Var.H(), m1Var.I(), m1Var.H(), f2, f3, f2, fArr[0], arrayList);
        }
        Timer timer = new Timer();
        d dVar = new d(m1Var, fArr, parseFloat, f3, f2, z, arrayList, jArr, timer, f2, f3, iVar);
        timer.schedule(dVar, 0L, 15L);
        return dVar;
    }

    public static void t(glide.r_.a.g.d dVar) {
        a = dVar;
    }

    public static void u(PendantCustomEntity pendantCustomEntity) {
        String tier = pendantCustomEntity.getTier();
        tier.hashCode();
        char c2 = 65535;
        switch (tier.hashCode()) {
            case 65:
                if (tier.equals("A")) {
                    c2 = 0;
                    break;
                }
                break;
            case 66:
                if (tier.equals("B")) {
                    c2 = 1;
                    break;
                }
                break;
            case 67:
                if (tier.equals("C")) {
                    c2 = 2;
                    break;
                }
                break;
            case 85:
                if (tier.equals("U")) {
                    c2 = 3;
                    break;
                }
                break;
            case 86:
                if (tier.equals("V")) {
                    c2 = 4;
                    break;
                }
                break;
            case 87:
                if (tier.equals("W")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                d = pendantCustomEntity.getAlphaFloat();
                return;
            case 1:
                e = pendantCustomEntity.getAlphaFloat();
                return;
            case 2:
                f385f = pendantCustomEntity.getAlphaFloat();
                return;
            case 3:
                g = pendantCustomEntity.getAlphaFloat();
                return;
            case 4:
                h = pendantCustomEntity.getAlphaFloat();
                return;
            case 5:
                i = pendantCustomEntity.getAlphaFloat();
                return;
            default:
                return;
        }
    }

    public static void v(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, List<m1> list) {
        if (list.size() == 0) {
            return;
        }
        float f12 = f4 / f2;
        float f13 = f5 / f3;
        float f14 = f11 - f10;
        for (m1 m1Var : list) {
            if (m1Var != null) {
                try {
                    float O = m1Var.O();
                    float P = m1Var.P();
                    float Q = m1Var.Q();
                    m1Var.D0(m1Var.I() * f12, m1Var.H() * f13);
                    m1Var.k0(((O - f6) * f12) + f8, ((P - f7) * f13) + f9);
                    m1Var.B0(Q + f14);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void w(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, List<m1> list) {
        v(f2, f3, f4, f5, f6, f7, f8, f9, 0.0f, 0.0f, list);
    }

    public static void x(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        if (a.f0().size() == 0) {
            return;
        }
        float f11 = f4 / f2;
        float f12 = f5 / f3;
        for (m1 m1Var : a.f0()) {
            if (m1Var != null) {
                try {
                    float O = m1Var.O();
                    float P = m1Var.P() - f7;
                    m1Var.D0(m1Var.I() * f11, m1Var.H() * f12);
                    m1Var.k0(((O - f6) * f11) + f8, (P * f12) + f9);
                    m1Var.B0(f10);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void y() {
        if (a.l0() != null) {
            a.l0().y0(c);
        }
    }

    public static void z(LSOSegmentLiveTest lSOSegmentLiveTest) {
        b = lSOSegmentLiveTest;
    }
}
