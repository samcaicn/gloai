package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.kernel.R;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.ss.android.socialbase.downloader.setting.DownloadSettingValues;

@SuppressLint({"RestrictedApi"})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class SmartRefreshLayout extends ViewGroup implements glide.u_.a.a.b.a.f, NestedScrollingParent {
    public static glide.u_.a.a.b.c.b N0;
    public static glide.u_.a.a.b.c.c O0;
    public static glide.u_.a.a.b.c.d P0;
    public static ViewGroup.MarginLayoutParams Q0 = new ViewGroup.MarginLayoutParams(-1, -1);
    public int[] A;
    public glide.u_.a.a.b.a.e A0;
    public boolean B;
    public RefreshState B0;
    public boolean C;
    public RefreshState C0;
    public boolean D;
    public long D0;
    public boolean E;
    public int E0;
    public boolean F;
    public int F0;
    public boolean G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public boolean J0;
    public boolean K;
    public MotionEvent K0;
    public boolean L;
    public Runnable L0;
    public boolean M;
    public ValueAnimator M0;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a;
    public boolean a0;
    public int b;
    public glide.u_.a.a.b.c.g b0;
    public int c;
    public glide.u_.a.a.b.c.e c0;
    public int d;
    public glide.u_.a.a.b.c.f d0;
    public int e;
    public glide.u_.a.a.b.c.i e0;
    public int f;
    public int f0;
    public int g;
    public boolean g0;
    public float h;
    public int[] h0;
    public float i;
    public NestedScrollingChildHelper i0;
    public float j;
    public NestedScrollingParentHelper j0;
    public float k;
    public int k0;
    public float l;
    public glide.u_.a.a.b.b.a l0;
    public char m;
    public int m0;
    public boolean n;
    public glide.u_.a.a.b.b.a n0;
    public boolean o;
    public int o0;
    public boolean p;
    public int p0;
    public int q;
    public float q0;
    public int r;
    public float r0;
    public int s;
    public float s0;
    public int t;
    public float t0;
    public int u;
    public float u0;
    public int v;
    public glide.u_.a.a.b.a.a v0;
    public int w;
    public glide.u_.a.a.b.a.a w0;
    public Scroller x;
    public glide.u_.a.a.b.a.b x0;
    public VelocityTracker y;
    public Paint y0;
    public Interpolator z;
    public Handler z0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RefreshState.values().length];
            a = iArr;
            try {
                iArr[RefreshState.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RefreshState.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[RefreshState.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[RefreshState.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[RefreshState.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[RefreshState.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[RefreshState.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RefreshState.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RefreshState.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[RefreshState.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[RefreshState.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public b(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.setStateDirectLoading(this.a);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout.this.D0 = System.currentTimeMillis();
                SmartRefreshLayout.this.x(RefreshState.Refreshing);
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                glide.u_.a.a.b.c.g gVar = smartRefreshLayout.b0;
                if (gVar != null) {
                    if (this.a) {
                        gVar.a(smartRefreshLayout);
                    }
                } else if (smartRefreshLayout.d0 == null) {
                    smartRefreshLayout.p(DownloadErrorCode.ERROR_CRONET_HTTP_ERROR_BASE);
                }
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                glide.u_.a.a.b.a.a aVar = smartRefreshLayout2.v0;
                if (aVar != null) {
                    int i = smartRefreshLayout2.k0;
                    aVar.q(smartRefreshLayout2, i, (int) (smartRefreshLayout2.q0 * i));
                }
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                glide.u_.a.a.b.c.f fVar = smartRefreshLayout3.d0;
                if (fVar == null || !(smartRefreshLayout3.v0 instanceof glide.u_.a.a.b.a.d)) {
                    return;
                }
                if (this.a) {
                    fVar.a(smartRefreshLayout3);
                }
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                glide.u_.a.a.b.c.f fVar2 = smartRefreshLayout4.d0;
                glide.u_.a.a.b.a.d dVar = smartRefreshLayout4.v0;
                int i2 = smartRefreshLayout4.k0;
                fVar2.b(dVar, i2, (int) (smartRefreshLayout4.q0 * i2));
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            RefreshState refreshState;
            RefreshState refreshState2;
            if (animator == null || animator.getDuration() != 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                smartRefreshLayout.M0 = null;
                if (smartRefreshLayout.b == 0 && (refreshState = smartRefreshLayout.B0) != (refreshState2 = RefreshState.None) && !refreshState.isOpening && !refreshState.isDragging) {
                    smartRefreshLayout.x(refreshState2);
                    return;
                }
                RefreshState refreshState3 = smartRefreshLayout.B0;
                if (refreshState3 != smartRefreshLayout.C0) {
                    smartRefreshLayout.setViceState(refreshState3);
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class e implements ValueAnimator.AnimatorUpdateListener {
        public e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SmartRefreshLayout.this.A0.e(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            glide.u_.a.a.b.c.e eVar = smartRefreshLayout.c0;
            if (eVar != null) {
                eVar.c(smartRefreshLayout);
            } else if (smartRefreshLayout.d0 == null) {
                smartRefreshLayout.k(DownloadErrorCode.ERROR_CRONET_ERROR_BASE);
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            glide.u_.a.a.b.c.f fVar = smartRefreshLayout2.d0;
            if (fVar != null) {
                fVar.c(smartRefreshLayout2);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class g implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ Boolean c;
        public final /* synthetic */ boolean d;

        public g(int i, Boolean bool, boolean z) {
            this.b = i;
            this.c = bool;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.a;
            if (i == 0) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                RefreshState refreshState = smartRefreshLayout.B0;
                RefreshState refreshState2 = RefreshState.None;
                if (refreshState == refreshState2 && smartRefreshLayout.C0 == RefreshState.Refreshing) {
                    smartRefreshLayout.C0 = refreshState2;
                } else {
                    ValueAnimator valueAnimator = smartRefreshLayout.M0;
                    if (valueAnimator != null && refreshState.isHeader && (refreshState.isDragging || refreshState == RefreshState.RefreshReleased)) {
                        valueAnimator.setDuration(0L);
                        SmartRefreshLayout.this.M0.cancel();
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        smartRefreshLayout2.M0 = null;
                        if (smartRefreshLayout2.A0.b(0) == null) {
                            SmartRefreshLayout.this.x(refreshState2);
                        } else {
                            SmartRefreshLayout.this.x(RefreshState.PullDownCanceled);
                        }
                    } else if (refreshState == RefreshState.Refreshing && smartRefreshLayout.v0 != null && smartRefreshLayout.x0 != null) {
                        this.a = i + 1;
                        smartRefreshLayout.z0.postDelayed(this, this.b);
                        SmartRefreshLayout.this.x(RefreshState.RefreshFinish);
                        if (this.c == Boolean.FALSE) {
                            SmartRefreshLayout.this.B(false);
                        }
                    }
                }
                if (this.c == Boolean.TRUE) {
                    SmartRefreshLayout.this.B(true);
                    return;
                }
                return;
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            int m = smartRefreshLayout3.v0.m(smartRefreshLayout3, this.d);
            SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
            glide.u_.a.a.b.c.f fVar = smartRefreshLayout4.d0;
            if (fVar != null) {
                glide.u_.a.a.b.a.d dVar = smartRefreshLayout4.v0;
                if (dVar instanceof glide.u_.a.a.b.a.d) {
                    fVar.g(dVar, this.d);
                }
            }
            if (m < Integer.MAX_VALUE) {
                SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                if (smartRefreshLayout5.n || smartRefreshLayout5.g0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.n) {
                        float f = smartRefreshLayout6.k;
                        smartRefreshLayout6.i = f;
                        smartRefreshLayout6.d = 0;
                        smartRefreshLayout6.n = false;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, smartRefreshLayout6.j, (f + smartRefreshLayout6.b) - (smartRefreshLayout6.a * 2), 0));
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, smartRefreshLayout7.j, smartRefreshLayout7.k + smartRefreshLayout7.b, 0));
                    }
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (smartRefreshLayout8.g0) {
                        smartRefreshLayout8.f0 = 0;
                        SmartRefreshLayout.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, smartRefreshLayout8.j, smartRefreshLayout8.k, 0));
                        SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                        smartRefreshLayout9.g0 = false;
                        smartRefreshLayout9.d = 0;
                    }
                }
                SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                int i2 = smartRefreshLayout10.b;
                if (i2 <= 0) {
                    if (i2 < 0) {
                        smartRefreshLayout10.h(0, m, smartRefreshLayout10.z, smartRefreshLayout10.f);
                        return;
                    } else {
                        smartRefreshLayout10.A0.e(0, false);
                        SmartRefreshLayout.this.A0.g(RefreshState.None);
                        return;
                    }
                }
                ValueAnimator h = smartRefreshLayout10.h(0, m, smartRefreshLayout10.z, smartRefreshLayout10.f);
                SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                ValueAnimator.AnimatorUpdateListener g = smartRefreshLayout11.O ? smartRefreshLayout11.x0.g(smartRefreshLayout11.b) : null;
                if (h == null || g == null) {
                    return;
                }
                h.addUpdateListener(g);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class h implements Runnable {
        public int a = 0;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ boolean d;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;

            /* renamed from: com.scwang.smart.refresh.layout.SmartRefreshLayout$h$a$a, reason: collision with other inner class name */
            /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
            public class C0002a extends AnimatorListenerAdapter {
                public C0002a() {
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (animator == null || animator.getDuration() != 0) {
                        h hVar = h.this;
                        SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                        smartRefreshLayout.I0 = false;
                        if (hVar.c) {
                            smartRefreshLayout.B(true);
                        }
                        SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                        if (smartRefreshLayout2.B0 == RefreshState.LoadFinish) {
                            smartRefreshLayout2.x(RefreshState.None);
                        }
                    }
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator.AnimatorUpdateListener animatorUpdateListener;
                ValueAnimator valueAnimator;
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.N || this.a >= 0) {
                    animatorUpdateListener = null;
                } else {
                    animatorUpdateListener = smartRefreshLayout.x0.g(smartRefreshLayout.b);
                    if (animatorUpdateListener != null) {
                        animatorUpdateListener.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                    }
                }
                C0002a c0002a = new C0002a();
                h hVar = h.this;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                int i = smartRefreshLayout2.b;
                if (i > 0) {
                    valueAnimator = smartRefreshLayout2.A0.b(0);
                } else {
                    if (animatorUpdateListener == null && i != 0) {
                        if (hVar.c && smartRefreshLayout2.H) {
                            int i2 = smartRefreshLayout2.m0;
                            if (i >= (-i2)) {
                                smartRefreshLayout2.x(RefreshState.None);
                            } else {
                                valueAnimator = smartRefreshLayout2.A0.b(-i2);
                            }
                        } else {
                            valueAnimator = smartRefreshLayout2.A0.b(0);
                        }
                    } else {
                        ValueAnimator valueAnimator2 = smartRefreshLayout2.M0;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setDuration(0L);
                            SmartRefreshLayout.this.M0.cancel();
                            SmartRefreshLayout.this.M0 = null;
                        }
                        SmartRefreshLayout.this.A0.e(0, false);
                        SmartRefreshLayout.this.A0.g(RefreshState.None);
                    }
                    valueAnimator = null;
                }
                if (valueAnimator != null) {
                    valueAnimator.addListener(c0002a);
                } else {
                    c0002a.onAnimationEnd(null);
                }
            }
        }

        public h(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x00b0, code lost:
        
            if (r6.x0.h() != false) goto L49;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 327
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.h.run():void");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class i implements Runnable {
        public int c;
        public float f;
        public int a = 0;
        public int b = 10;
        public float e = 0.0f;
        public long d = AnimationUtils.currentAnimationTimeMillis();

        public i(float f, int i) {
            this.f = f;
            this.c = i;
            SmartRefreshLayout.this.z0.postDelayed(this, this.b);
            if (f > 0.0f) {
                SmartRefreshLayout.this.A0.g(RefreshState.PullDownToRefresh);
            } else {
                SmartRefreshLayout.this.A0.g(RefreshState.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.L0 != this || smartRefreshLayout.B0.isFinishing) {
                return;
            }
            if (Math.abs(smartRefreshLayout.b) >= Math.abs(this.c)) {
                if (this.c != 0) {
                    double d = this.f;
                    this.a = this.a + 1;
                    this.f = (float) (d * Math.pow(0.44999998807907104d, r4 * 2));
                } else {
                    double d2 = this.f;
                    this.a = this.a + 1;
                    this.f = (float) (d2 * Math.pow(0.8500000238418579d, r4 * 2));
                }
            } else {
                double d3 = this.f;
                this.a = this.a + 1;
                this.f = (float) (d3 * Math.pow(0.949999988079071d, r4 * 2));
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * ((((float) (currentAnimationTimeMillis - this.d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = currentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                SmartRefreshLayout.this.w(f2);
                SmartRefreshLayout.this.z0.postDelayed(this, this.b);
                return;
            }
            SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
            RefreshState refreshState = smartRefreshLayout2.C0;
            boolean z = refreshState.isDragging;
            if (z && refreshState.isHeader) {
                smartRefreshLayout2.A0.g(RefreshState.PullDownCanceled);
            } else if (z && refreshState.isFooter) {
                smartRefreshLayout2.A0.g(RefreshState.PullUpCanceled);
            }
            SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
            smartRefreshLayout3.L0 = null;
            if (Math.abs(smartRefreshLayout3.b) >= Math.abs(this.c)) {
                int min = Math.min(Math.max((int) glide.u_.a.a.b.e.b.i(Math.abs(SmartRefreshLayout.this.b - this.c)), 30), 100) * 10;
                SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                smartRefreshLayout4.h(this.c, 0, smartRefreshLayout4.z, min);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class j implements Runnable {
        public int a;
        public float c;
        public int b = 10;
        public float d = 0.98f;
        public long e = 0;
        public long f = AnimationUtils.currentAnimationTimeMillis();

        public j(float f) {
            this.c = f;
            this.a = SmartRefreshLayout.this.b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:48:0x0057, code lost:
        
            if (r0.b > r0.k0) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0049, code lost:
        
            if (r0.b >= (-r0.m0)) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Runnable a() {
            /*
                r11 = this;
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.B0
                boolean r2 = r1.isFinishing
                r3 = 0
                if (r2 == 0) goto La
                return r3
            La:
                int r2 = r0.b
                if (r2 == 0) goto Lab
                boolean r1 = r1.isOpening
                if (r1 != 0) goto L26
                boolean r1 = r0.T
                if (r1 == 0) goto L59
                boolean r1 = r0.H
                if (r1 == 0) goto L59
                boolean r1 = r0.U
                if (r1 == 0) goto L59
                boolean r1 = r0.C
                boolean r0 = r0.u(r1)
                if (r0 == 0) goto L59
            L26:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.B0
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Loading
                if (r1 == r2) goto L42
                boolean r1 = r0.T
                if (r1 == 0) goto L4b
                boolean r1 = r0.H
                if (r1 == 0) goto L4b
                boolean r1 = r0.U
                if (r1 == 0) goto L4b
                boolean r1 = r0.C
                boolean r0 = r0.u(r1)
                if (r0 == 0) goto L4b
            L42:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r0.b
                int r0 = r0.m0
                int r0 = -r0
                if (r1 < r0) goto L59
            L4b:
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.B0
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto Lab
                int r1 = r0.b
                int r0 = r0.k0
                if (r1 <= r0) goto Lab
            L59:
                r0 = 0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r1 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                int r1 = r1.b
                float r2 = r11.c
                r4 = r1
            L61:
                int r5 = r1 * r4
                if (r5 <= 0) goto Lab
                double r5 = (double) r2
                float r2 = r11.d
                double r7 = (double) r2
                int r0 = r0 + 1
                int r2 = r11.b
                int r2 = r2 * r0
                float r2 = (float) r2
                r9 = 1092616192(0x41200000, float:10.0)
                float r2 = r2 / r9
                double r9 = (double) r2
                double r7 = java.lang.Math.pow(r7, r9)
                double r5 = r5 * r7
                float r2 = (float) r5
                int r5 = r11.b
                float r5 = (float) r5
                r6 = 1065353216(0x3f800000, float:1.0)
                float r5 = r5 * r6
                r7 = 1148846080(0x447a0000, float:1000.0)
                float r5 = r5 / r7
                float r5 = r5 * r2
                float r7 = java.lang.Math.abs(r5)
                int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
                if (r6 >= 0) goto La7
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                com.scwang.smart.refresh.layout.constant.RefreshState r1 = r0.B0
                boolean r2 = r1.isOpening
                if (r2 == 0) goto La6
                com.scwang.smart.refresh.layout.constant.RefreshState r2 = com.scwang.smart.refresh.layout.constant.RefreshState.Refreshing
                if (r1 != r2) goto L9f
                int r5 = r0.k0
                if (r4 > r5) goto La6
            L9f:
                if (r1 == r2) goto Lab
                int r0 = r0.m0
                int r0 = -r0
                if (r4 >= r0) goto Lab
            La6:
                return r3
            La7:
                float r4 = (float) r4
                float r4 = r4 + r5
                int r4 = (int) r4
                goto L61
            Lab:
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r11.e = r0
                com.scwang.smart.refresh.layout.SmartRefreshLayout r0 = com.scwang.smart.refresh.layout.SmartRefreshLayout.this
                android.os.Handler r0 = r0.z0
                int r1 = r11.b
                long r1 = (long) r1
                r0.postDelayed(r11, r1)
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.j.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.L0 != this || smartRefreshLayout.B0.isFinishing) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = currentAnimationTimeMillis - this.f;
            float pow = (float) (this.c * Math.pow(this.d, ((float) (currentAnimationTimeMillis - this.e)) / (1000.0f / this.b)));
            this.c = pow;
            float f = pow * ((((float) j) * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.f = currentAnimationTimeMillis;
                int i = (int) (this.a + f);
                this.a = i;
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (smartRefreshLayout2.b * i > 0) {
                    smartRefreshLayout2.A0.e(i, true);
                    SmartRefreshLayout.this.z0.postDelayed(this, this.b);
                    return;
                }
                smartRefreshLayout2.L0 = null;
                smartRefreshLayout2.A0.e(0, true);
                glide.u_.a.a.b.e.b.d(SmartRefreshLayout.this.x0.j(), (int) (-this.c));
                SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                if (!smartRefreshLayout3.I0 || f <= 0.0f) {
                    return;
                }
                smartRefreshLayout3.I0 = false;
                return;
            }
            SmartRefreshLayout.this.L0 = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class k implements glide.u_.a.a.b.a.e {
        public k() {
        }

        public glide.u_.a.a.b.a.e a() {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.B0 == RefreshState.TwoLevel) {
                smartRefreshLayout.A0.g(RefreshState.TwoLevelFinish);
                if (SmartRefreshLayout.this.b == 0) {
                    e(0, false);
                    SmartRefreshLayout.this.x(RefreshState.None);
                } else {
                    b(0).setDuration(SmartRefreshLayout.this.e);
                }
            }
            return this;
        }

        public ValueAnimator b(int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            return smartRefreshLayout.h(i, 0, smartRefreshLayout.z, smartRefreshLayout.f);
        }

        public glide.u_.a.a.b.a.e c(@NonNull glide.u_.a.a.b.a.a aVar, boolean z) {
            if (aVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                if (!smartRefreshLayout.W) {
                    smartRefreshLayout.W = true;
                    smartRefreshLayout.F = z;
                }
            } else if (aVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                if (!smartRefreshLayout2.a0) {
                    smartRefreshLayout2.a0 = true;
                    smartRefreshLayout2.G = z;
                }
            }
            return this;
        }

        @NonNull
        public glide.u_.a.a.b.a.f d() {
            return SmartRefreshLayout.this;
        }

        /* JADX WARN: Removed duplicated region for block: B:43:0x009c  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public glide.u_.a.a.b.a.e e(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 893
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.k.e(int, boolean):glide.u_.a.a.b.a.e");
        }

        public glide.u_.a.a.b.a.e f(@NonNull glide.u_.a.a.b.a.a aVar, int i) {
            SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
            if (smartRefreshLayout.y0 == null && i != 0) {
                smartRefreshLayout.y0 = new Paint();
            }
            if (aVar.equals(SmartRefreshLayout.this.v0)) {
                SmartRefreshLayout.this.E0 = i;
            } else if (aVar.equals(SmartRefreshLayout.this.w0)) {
                SmartRefreshLayout.this.F0 = i;
            }
            return this;
        }

        public glide.u_.a.a.b.a.e g(@NonNull RefreshState refreshState) {
            switch (a.a[refreshState.ordinal()]) {
                case 1:
                    SmartRefreshLayout smartRefreshLayout = SmartRefreshLayout.this;
                    RefreshState refreshState2 = smartRefreshLayout.B0;
                    RefreshState refreshState3 = RefreshState.None;
                    if (refreshState2 != refreshState3 && smartRefreshLayout.b == 0) {
                        smartRefreshLayout.x(refreshState3);
                        return null;
                    }
                    if (smartRefreshLayout.b == 0) {
                        return null;
                    }
                    b(0);
                    return null;
                case 2:
                    SmartRefreshLayout smartRefreshLayout2 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout2.B0.isOpening && smartRefreshLayout2.u(smartRefreshLayout2.B)) {
                        SmartRefreshLayout.this.x(RefreshState.PullDownToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownToRefresh);
                    return null;
                case 3:
                    SmartRefreshLayout smartRefreshLayout3 = SmartRefreshLayout.this;
                    if (smartRefreshLayout3.u(smartRefreshLayout3.C)) {
                        SmartRefreshLayout smartRefreshLayout4 = SmartRefreshLayout.this;
                        RefreshState refreshState4 = smartRefreshLayout4.B0;
                        if (!refreshState4.isOpening && !refreshState4.isFinishing && (!smartRefreshLayout4.T || !smartRefreshLayout4.H || !smartRefreshLayout4.U)) {
                            smartRefreshLayout4.x(RefreshState.PullUpToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpToLoad);
                    return null;
                case 4:
                    SmartRefreshLayout smartRefreshLayout5 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout5.B0.isOpening && smartRefreshLayout5.u(smartRefreshLayout5.B)) {
                        SmartRefreshLayout.this.x(RefreshState.PullDownCanceled);
                        g(RefreshState.None);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullDownCanceled);
                    return null;
                case 5:
                    SmartRefreshLayout smartRefreshLayout6 = SmartRefreshLayout.this;
                    if (smartRefreshLayout6.u(smartRefreshLayout6.C)) {
                        SmartRefreshLayout smartRefreshLayout7 = SmartRefreshLayout.this;
                        if (!smartRefreshLayout7.B0.isOpening && (!smartRefreshLayout7.T || !smartRefreshLayout7.H || !smartRefreshLayout7.U)) {
                            smartRefreshLayout7.x(RefreshState.PullUpCanceled);
                            g(RefreshState.None);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.PullUpCanceled);
                    return null;
                case 6:
                    SmartRefreshLayout smartRefreshLayout8 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout8.B0.isOpening && smartRefreshLayout8.u(smartRefreshLayout8.B)) {
                        SmartRefreshLayout.this.x(RefreshState.ReleaseToRefresh);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToRefresh);
                    return null;
                case 7:
                    SmartRefreshLayout smartRefreshLayout9 = SmartRefreshLayout.this;
                    if (smartRefreshLayout9.u(smartRefreshLayout9.C)) {
                        SmartRefreshLayout smartRefreshLayout10 = SmartRefreshLayout.this;
                        RefreshState refreshState5 = smartRefreshLayout10.B0;
                        if (!refreshState5.isOpening && !refreshState5.isFinishing && (!smartRefreshLayout10.T || !smartRefreshLayout10.H || !smartRefreshLayout10.U)) {
                            smartRefreshLayout10.x(RefreshState.ReleaseToLoad);
                            return null;
                        }
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToLoad);
                    return null;
                case 8:
                    SmartRefreshLayout smartRefreshLayout11 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout11.B0.isOpening && smartRefreshLayout11.u(smartRefreshLayout11.B)) {
                        SmartRefreshLayout.this.x(RefreshState.ReleaseToTwoLevel);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.ReleaseToTwoLevel);
                    return null;
                case 9:
                    SmartRefreshLayout smartRefreshLayout12 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout12.B0.isOpening && smartRefreshLayout12.u(smartRefreshLayout12.B)) {
                        SmartRefreshLayout.this.x(RefreshState.RefreshReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.RefreshReleased);
                    return null;
                case 10:
                    SmartRefreshLayout smartRefreshLayout13 = SmartRefreshLayout.this;
                    if (!smartRefreshLayout13.B0.isOpening && smartRefreshLayout13.u(smartRefreshLayout13.C)) {
                        SmartRefreshLayout.this.x(RefreshState.LoadReleased);
                        return null;
                    }
                    SmartRefreshLayout.this.setViceState(RefreshState.LoadReleased);
                    return null;
                case 11:
                    SmartRefreshLayout.this.setStateRefreshing(true);
                    return null;
                case 12:
                    SmartRefreshLayout.this.setStateLoading(true);
                    return null;
                default:
                    SmartRefreshLayout.this.x(refreshState);
                    return null;
            }
        }
    }

    public SmartRefreshLayout(Context context) {
        this(context, null);
    }

    public static void setDefaultRefreshFooterCreator(@NonNull glide.u_.a.a.b.c.b bVar) {
        N0 = bVar;
    }

    public static void setDefaultRefreshHeaderCreator(@NonNull glide.u_.a.a.b.c.c cVar) {
        O0 = cVar;
    }

    public static void setDefaultRefreshInitializer(@NonNull glide.u_.a.a.b.c.d dVar) {
        P0 = dVar;
    }

    public glide.u_.a.a.b.a.f A(boolean z) {
        this.B = z;
        return this;
    }

    public glide.u_.a.a.b.a.f B(boolean z) {
        RefreshState refreshState = this.B0;
        if (refreshState == RefreshState.Refreshing && z) {
            s();
        } else if (refreshState == RefreshState.Loading && z) {
            n();
        } else if (this.T != z) {
            this.T = z;
            glide.u_.a.a.b.a.c cVar = this.w0;
            if (cVar instanceof glide.u_.a.a.b.a.c) {
                if (cVar.c(z)) {
                    this.U = true;
                    if (this.T && this.H && this.b > 0 && this.w0.getSpinnerStyle() == glide.u_.a.a.b.b.b.d && u(this.C) && v(this.B, this.v0)) {
                        this.w0.getView().setTranslationY(this.b);
                    }
                } else {
                    this.U = false;
                    new RuntimeException("Footer:" + this.w0 + " NoMoreData is not supported不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true]").printStackTrace();
                }
            }
        }
        return this;
    }

    public glide.u_.a.a.b.a.f C(glide.u_.a.a.b.c.e eVar) {
        this.c0 = eVar;
        this.C = this.C || !(this.V || eVar == null);
        return this;
    }

    public glide.u_.a.a.b.a.f D(glide.u_.a.a.b.c.g gVar) {
        this.b0 = gVar;
        return this;
    }

    public glide.u_.a.a.b.a.f E(@NonNull glide.u_.a.a.b.a.c cVar) {
        F(cVar, 0, 0);
        return this;
    }

    public glide.u_.a.a.b.a.f F(@NonNull glide.u_.a.a.b.a.c cVar, int i2, int i3) {
        glide.u_.a.a.b.a.a aVar;
        glide.u_.a.a.b.a.a aVar2 = this.w0;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.w0 = cVar;
        this.I0 = false;
        this.F0 = 0;
        this.U = false;
        this.H0 = false;
        this.n0 = glide.u_.a.a.b.b.a_.c;
        this.C = !this.V || this.C;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i2, i3);
        ViewGroup.LayoutParams layoutParams2 = cVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.w0.getSpinnerStyle().b) {
            super.addView(this.w0.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.w0.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr != null && (aVar = this.w0) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public glide.u_.a.a.b.a.f G(@NonNull glide.u_.a.a.b.a.d dVar) {
        H(dVar, 0, 0);
        return this;
    }

    public glide.u_.a.a.b.a.f H(@NonNull glide.u_.a.a.b.a.d dVar, int i2, int i3) {
        glide.u_.a.a.b.a.a aVar;
        glide.u_.a.a.b.a.a aVar2 = this.v0;
        if (aVar2 != null) {
            super.removeView(aVar2.getView());
        }
        this.v0 = dVar;
        this.E0 = 0;
        this.G0 = false;
        this.l0 = glide.u_.a.a.b.b.a_.c;
        if (i2 == 0) {
            i2 = -1;
        }
        if (i3 == 0) {
            i3 = -2;
        }
        LayoutParams layoutParams = new LayoutParams(i2, i3);
        ViewGroup.LayoutParams layoutParams2 = dVar.getView().getLayoutParams();
        if (layoutParams2 instanceof LayoutParams) {
            layoutParams = (LayoutParams) layoutParams2;
        }
        if (this.v0.getSpinnerStyle().b) {
            super.addView(this.v0.getView(), getChildCount(), layoutParams);
        } else {
            super.addView(this.v0.getView(), 0, layoutParams);
        }
        int[] iArr = this.A;
        if (iArr != null && (aVar = this.v0) != null) {
            aVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public boolean I(float f2) {
        if (f2 == 0.0f) {
            f2 = this.w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.x0 != null) {
            getScaleY();
            View view = this.x0.getView();
            if (getScaleY() == -1.0f && view.getScaleY() == -1.0f) {
                f2 = -f2;
            }
        }
        if (Math.abs(f2) > this.u) {
            int i2 = this.b;
            if (i2 * f2 < 0.0f) {
                RefreshState refreshState = this.B0;
                if (refreshState != RefreshState.Refreshing && refreshState != RefreshState.Loading && (i2 >= 0 || !this.T)) {
                    if (refreshState.isReleaseToOpening) {
                        return true;
                    }
                } else {
                    this.L0 = new j(f2).a();
                    return true;
                }
            }
            if ((f2 < 0.0f && ((this.J && (this.C || this.K)) || ((this.B0 == RefreshState.Loading && i2 >= 0) || (this.L && u(this.C))))) || (f2 > 0.0f && ((this.J && this.B) || this.K || (this.B0 == RefreshState.Refreshing && this.b <= 0)))) {
                this.J0 = false;
                this.x.fling(0, 0, 0, (int) (-f2), 0, 0, -2147483647, Integer.MAX_VALUE);
                this.x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public glide.u_.a.a.b.a.f a(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.x.getCurrY();
        if (this.x.computeScrollOffset()) {
            int finalY = this.x.getFinalY();
            if ((finalY < 0 && ((this.B || this.K) && this.x0.b())) || (finalY > 0 && ((this.C || this.K) && this.x0.h()))) {
                if (this.J0) {
                    i(finalY > 0 ? -this.x.getCurrVelocity() : this.x.getCurrVelocity());
                }
                this.x.forceFinished(true);
            } else {
                this.J0 = true;
                invalidate();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c6, code lost:
    
        if (r2.isFinishing == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ca, code lost:
    
        if (r2.isHeader == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d8, code lost:
    
        if (r2.isFinishing == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00dc, code lost:
    
        if (r2.isFooter == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0108, code lost:
    
        if (r6 != 3) goto L233;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        Paint paint;
        Paint paint2;
        glide.u_.a.a.b.a.b bVar = this.x0;
        View view2 = bVar != null ? bVar.getView() : null;
        glide.u_.a.a.b.a.a aVar = this.v0;
        if (aVar != null && aVar.getView() == view) {
            if (!u(this.B) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int max = Math.max(view2.getTop() + view2.getPaddingTop() + this.b, view.getTop());
                int i2 = this.E0;
                if (i2 != 0 && (paint2 = this.y0) != null) {
                    paint2.setColor(i2);
                    if (this.v0.getSpinnerStyle().c) {
                        max = view.getBottom();
                    } else if (this.v0.getSpinnerStyle() == glide.u_.a.a.b.b.b.d) {
                        max = view.getBottom() + this.b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.y0);
                }
                if ((this.D && this.v0.getSpinnerStyle() == glide.u_.a.a.b.b.b.f) || this.v0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        glide.u_.a.a.b.a.a aVar2 = this.w0;
        if (aVar2 != null && aVar2.getView() == view) {
            if (!u(this.C) || (!this.I && isInEditMode())) {
                return true;
            }
            if (view2 != null) {
                int min = Math.min((view2.getBottom() - view2.getPaddingBottom()) + this.b, view.getBottom());
                int i3 = this.F0;
                if (i3 != 0 && (paint = this.y0) != null) {
                    paint.setColor(i3);
                    if (this.w0.getSpinnerStyle().c) {
                        min = view.getTop();
                    } else if (this.w0.getSpinnerStyle() == glide.u_.a.a.b.b.b.d) {
                        min = view.getTop() + this.b;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.y0);
                }
                if ((this.E && this.w0.getSpinnerStyle() == glide.u_.a.a.b.b.b.f) || this.w0.getSpinnerStyle().c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j2);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @NonNull
    public ViewGroup getLayout() {
        return this;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.j0.getNestedScrollAxes();
    }

    @Nullable
    public glide.u_.a.a.b.a.c getRefreshFooter() {
        glide.u_.a.a.b.a.c cVar = this.w0;
        if (cVar instanceof glide.u_.a.a.b.a.c) {
            return cVar;
        }
        return null;
    }

    @Nullable
    public glide.u_.a.a.b.a.d getRefreshHeader() {
        glide.u_.a.a.b.a.d dVar = this.v0;
        if (dVar instanceof glide.u_.a.a.b.a.d) {
            return dVar;
        }
        return null;
    }

    @NonNull
    public RefreshState getState() {
        return this.B0;
    }

    public ValueAnimator h(int i2, int i3, Interpolator interpolator, int i4) {
        if (this.b == i2) {
            return null;
        }
        ValueAnimator valueAnimator = this.M0;
        if (valueAnimator != null) {
            valueAnimator.setDuration(0L);
            this.M0.cancel();
            this.M0 = null;
        }
        this.L0 = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.b, i2);
        this.M0 = ofInt;
        ofInt.setDuration(i4);
        this.M0.setInterpolator(interpolator);
        this.M0.addListener(new d());
        this.M0.addUpdateListener(new e());
        this.M0.setStartDelay(i3);
        this.M0.start();
        return this.M0;
    }

    public void i(float f2) {
        RefreshState refreshState;
        if (this.M0 == null) {
            if (f2 > 0.0f && ((refreshState = this.B0) == RefreshState.Refreshing || refreshState == RefreshState.TwoLevel)) {
                this.L0 = new i(f2, this.k0);
                return;
            }
            if (f2 < 0.0f && (this.B0 == RefreshState.Loading || ((this.H && this.T && this.U && u(this.C)) || (this.L && !this.T && u(this.C) && this.B0 != RefreshState.Refreshing)))) {
                this.L0 = new i(f2, -this.m0);
            } else if (this.b == 0 && this.J) {
                this.L0 = new i(f2, 0);
            }
        }
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.Q && (this.K || this.B || this.C);
    }

    public glide.u_.a.a.b.a.f j() {
        m(true);
        return this;
    }

    public glide.u_.a.a.b.a.f k(int i2) {
        l(i2, true, false);
        return this;
    }

    public glide.u_.a.a.b.a.f l(int i2, boolean z, boolean z2) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        h hVar = new h(i3, z2, z);
        if (i4 > 0) {
            this.z0.postDelayed(hVar, i4);
        } else {
            hVar.run();
        }
        return this;
    }

    public glide.u_.a.a.b.a.f m(boolean z) {
        l(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), DownloadSettingValues.DEFAULT_304_MAX_AGE) << 16 : 0, z, false);
        return this;
    }

    public glide.u_.a.a.b.a.f n() {
        l(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), DownloadSettingValues.DEFAULT_304_MAX_AGE) << 16, true, true);
        return this;
    }

    public glide.u_.a.a.b.a.f o() {
        r(true);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        glide.u_.a.a.b.a.a aVar;
        glide.u_.a.a.b.c.c cVar;
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            if (this.v0 == null && (cVar = O0) != null) {
                glide.u_.a.a.b.a.d a2 = cVar.a(getContext(), this);
                if (a2 != null) {
                    G(a2);
                } else {
                    throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
                }
            }
            if (this.w0 == null) {
                glide.u_.a.a.b.c.b bVar = N0;
                if (bVar != null) {
                    glide.u_.a.a.b.a.c a3 = bVar.a(getContext(), this);
                    if (a3 != null) {
                        E(a3);
                    } else {
                        throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
                    }
                }
            } else {
                this.C = this.C || !this.V;
            }
            if (this.x0 == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    glide.u_.a.a.b.a.a aVar2 = this.v0;
                    if ((aVar2 == null || childAt != aVar2.getView()) && ((aVar = this.w0) == null || childAt != aVar.getView())) {
                        this.x0 = new glide.u_.a.a.b.f.a(childAt);
                    }
                }
            }
            if (this.x0 == null) {
                int c2 = glide.u_.a.a.b.e.b.c(20.0f);
                TextView textView = new TextView(getContext());
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(R.string.srl_content_empty);
                super.addView(textView, 0, new LayoutParams(-1, -1));
                glide.u_.a.a.b.f.a aVar3 = new glide.u_.a.a.b.f.a(textView);
                this.x0 = aVar3;
                aVar3.getView().setPadding(c2, c2, c2, c2);
            }
            View findViewById = findViewById(this.q);
            View findViewById2 = findViewById(this.r);
            this.x0.a(this.e0);
            this.x0.f(this.P);
            this.x0.d(this.A0, findViewById, findViewById2);
            if (this.b != 0) {
                x(RefreshState.None);
                glide.u_.a.a.b.a.b bVar2 = this.x0;
                this.b = 0;
                bVar2.e(0, this.s, this.t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            glide.u_.a.a.b.a.a aVar4 = this.v0;
            if (aVar4 != null) {
                aVar4.setPrimaryColors(iArr);
            }
            glide.u_.a.a.b.a.a aVar5 = this.w0;
            if (aVar5 != null) {
                aVar5.setPrimaryColors(this.A);
            }
        }
        glide.u_.a.a.b.a.b bVar3 = this.x0;
        if (bVar3 != null) {
            super.bringChildToFront(bVar3.getView());
        }
        glide.u_.a.a.b.a.a aVar6 = this.v0;
        if (aVar6 != null && aVar6.getSpinnerStyle().b) {
            super.bringChildToFront(this.v0.getView());
        }
        glide.u_.a.a.b.a.a aVar7 = this.w0;
        if (aVar7 == null || !aVar7.getSpinnerStyle().b) {
            return;
        }
        super.bringChildToFront(this.w0.getView());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.V = true;
        this.L0 = null;
        ValueAnimator valueAnimator = this.M0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.M0.removeAllUpdateListeners();
            this.M0.setDuration(0L);
            this.M0.cancel();
            this.M0 = null;
        }
        glide.u_.a.a.b.a.a aVar = this.v0;
        if (aVar != null && this.B0 == RefreshState.Refreshing) {
            aVar.m(this, false);
        }
        glide.u_.a.a.b.a.a aVar2 = this.w0;
        if (aVar2 != null && this.B0 == RefreshState.Loading) {
            aVar2.m(this, false);
        }
        if (this.b != 0) {
            this.A0.e(0, true);
        }
        RefreshState refreshState = this.B0;
        RefreshState refreshState2 = RefreshState.None;
        if (refreshState != refreshState2) {
            x(refreshState2);
        }
        Handler handler = this.z0;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.I0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinishInflate() {
        /*
            r11 = this;
            super.onFinishInflate()
            int r0 = super.getChildCount()
            r1 = 3
            if (r0 > r1) goto L9e
            r2 = -1
            r3 = 0
            r4 = 0
            r5 = -1
            r6 = 0
        Lf:
            r7 = 2
            r8 = 1
            if (r4 >= r0) goto L33
            android.view.View r9 = super.getChildAt(r4)
            boolean r10 = glide.u_.a.a.b.e.b.e(r9)
            if (r10 == 0) goto L24
            if (r6 < r7) goto L21
            if (r4 != r8) goto L24
        L21:
            r5 = r4
            r6 = 2
            goto L30
        L24:
            boolean r7 = r9 instanceof glide.u_.a.a.b.a.a
            if (r7 != 0) goto L30
            if (r6 >= r8) goto L30
            if (r4 <= 0) goto L2e
            r6 = 1
            goto L2f
        L2e:
            r6 = 0
        L2f:
            r5 = r4
        L30:
            int r4 = r4 + 1
            goto Lf
        L33:
            if (r5 < 0) goto L4d
            glide.u_.a.a.b.f.a r4 = new glide.u_.a.a.b.f.a
            android.view.View r6 = super.getChildAt(r5)
            r4.<init>(r6)
            r11.x0 = r4
            if (r5 != r8) goto L48
            if (r0 != r1) goto L46
            r1 = 0
            goto L4f
        L46:
            r1 = 0
            goto L4e
        L48:
            if (r0 != r7) goto L4d
            r1 = -1
            r7 = 1
            goto L4f
        L4d:
            r1 = -1
        L4e:
            r7 = -1
        L4f:
            r4 = 0
        L50:
            if (r4 >= r0) goto L9d
            android.view.View r5 = super.getChildAt(r4)
            if (r4 == r1) goto L8b
            if (r4 == r7) goto L65
            if (r1 != r2) goto L65
            glide.u_.a.a.b.a.a r6 = r11.v0
            if (r6 != 0) goto L65
            boolean r6 = r5 instanceof glide.u_.a.a.b.a.d
            if (r6 == 0) goto L65
            goto L8b
        L65:
            if (r4 == r7) goto L6d
            if (r7 != r2) goto L9a
            boolean r6 = r5 instanceof glide.u_.a.a.b.a.c
            if (r6 == 0) goto L9a
        L6d:
            boolean r6 = r11.C
            if (r6 != 0) goto L78
            boolean r6 = r11.V
            if (r6 != 0) goto L76
            goto L78
        L76:
            r6 = 0
            goto L79
        L78:
            r6 = 1
        L79:
            r11.C = r6
            boolean r6 = r5 instanceof glide.u_.a.a.b.a.c
            if (r6 == 0) goto L82
            glide.u_.a.a.b.a.c r5 = (glide.u_.a.a.b.a.c) r5
            goto L88
        L82:
            com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper
            r6.<init>(r5)
            r5 = r6
        L88:
            r11.w0 = r5
            goto L9a
        L8b:
            boolean r6 = r5 instanceof glide.u_.a.a.b.a.d
            if (r6 == 0) goto L92
            glide.u_.a.a.b.a.d r5 = (glide.u_.a.a.b.a.d) r5
            goto L98
        L92:
            com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper r6 = new com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper
            r6.<init>(r5)
            r5 = r6
        L98:
            r11.v0 = r5
        L9a:
            int r4 = r4 + 1
            goto L50
        L9d:
            return
        L9e:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "最多只支持3个子View，Most only support three sub view"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int i6;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = super.getChildAt(i7);
            if (childAt.getVisibility() != 8 && !"GONE".equals(childAt.getTag(R.id.srl_tag))) {
                glide.u_.a.a.b.a.b bVar = this.x0;
                if (bVar != null && bVar.getView() == childAt) {
                    boolean z2 = isInEditMode() && this.I && u(this.B) && this.v0 != null;
                    View view = this.x0.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : Q0;
                    int i8 = marginLayoutParams.leftMargin + paddingLeft;
                    int i9 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = view.getMeasuredWidth() + i8;
                    int measuredHeight = view.getMeasuredHeight() + i9;
                    if (z2 && v(this.F, this.v0)) {
                        int i10 = this.k0;
                        i9 += i10;
                        measuredHeight += i10;
                    }
                    view.layout(i8, i9, measuredWidth, measuredHeight);
                }
                glide.u_.a.a.b.a.a aVar = this.v0;
                if (aVar != null && aVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.I && u(this.B);
                    View view2 = this.v0.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : Q0;
                    int i11 = marginLayoutParams2.leftMargin;
                    int i12 = marginLayoutParams2.topMargin + this.o0;
                    int measuredWidth2 = view2.getMeasuredWidth() + i11;
                    int measuredHeight2 = view2.getMeasuredHeight() + i12;
                    if (!z3 && this.v0.getSpinnerStyle() == glide.u_.a.a.b.b.b.d) {
                        int i13 = this.k0;
                        i12 -= i13;
                        measuredHeight2 -= i13;
                    }
                    view2.layout(i11, i12, measuredWidth2, measuredHeight2);
                }
                glide.u_.a.a.b.a.a aVar2 = this.w0;
                if (aVar2 != null && aVar2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.I && u(this.C);
                    View view3 = this.w0.getView();
                    ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : Q0;
                    glide.u_.a.a.b.b.b spinnerStyle = this.w0.getSpinnerStyle();
                    int i14 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.p0;
                    if (this.T && this.U && this.H && this.x0 != null && this.w0.getSpinnerStyle() == glide.u_.a.a.b.b.b.d && u(this.C)) {
                        View view4 = this.x0.getView();
                        ViewGroup.LayoutParams layoutParams4 = view4.getLayoutParams();
                        measuredHeight3 = view4.getMeasuredHeight() + paddingTop + paddingTop + (layoutParams4 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin : 0);
                    }
                    if (spinnerStyle == glide.u_.a.a.b.b.b.h) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.p0;
                    } else {
                        if (!z4 && spinnerStyle != glide.u_.a.a.b.b.b.g && spinnerStyle != glide.u_.a.a.b.b.b.f) {
                            if (spinnerStyle.c && this.b < 0) {
                                i6 = Math.max(u(this.C) ? -this.b : 0, 0);
                            }
                        } else {
                            i6 = this.m0;
                        }
                        measuredHeight3 -= i6;
                    }
                    view3.layout(i14, measuredHeight3, view3.getMeasuredWidth() + i14, view3.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x022c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r17, int r18) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.scwang.smart.refresh.layout.SmartRefreshLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NonNull View view, float f2, float f3, boolean z) {
        return this.i0.dispatchNestedFling(f2, f3, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NonNull View view, float f2, float f3) {
        return (this.I0 && f3 > 0.0f) || I(-f3) || this.i0.dispatchNestedPreFling(f2, f3);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NonNull View view, int i2, int i3, @NonNull int[] iArr) {
        int i4 = this.f0;
        int i5 = 0;
        if (i3 * i4 > 0) {
            if (Math.abs(i3) > Math.abs(this.f0)) {
                int i6 = this.f0;
                this.f0 = 0;
                i5 = i6;
            } else {
                this.f0 -= i3;
                i5 = i3;
            }
            w(this.f0);
        } else if (i3 > 0 && this.I0) {
            int i7 = i4 - i3;
            this.f0 = i7;
            w(i7);
            i5 = i3;
        }
        this.i0.dispatchNestedPreScroll(i2, i3 - i5, iArr, (int[]) null);
        iArr[1] = iArr[1] + i5;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NonNull View view, int i2, int i3, int i4, int i5) {
        glide.u_.a.a.b.c.i iVar;
        ViewParent parent;
        glide.u_.a.a.b.c.i iVar2;
        boolean dispatchNestedScroll = this.i0.dispatchNestedScroll(i2, i3, i4, i5, this.h0);
        int i6 = i5 + this.h0[1];
        if ((i6 < 0 && ((this.B || this.K) && (this.f0 != 0 || (iVar2 = this.e0) == null || iVar2.a(this.x0.getView())))) || (i6 > 0 && ((this.C || this.K) && (this.f0 != 0 || (iVar = this.e0) == null || iVar.b(this.x0.getView()))))) {
            RefreshState refreshState = this.C0;
            if (refreshState == RefreshState.None || refreshState.isOpening) {
                this.A0.g(i6 > 0 ? RefreshState.PullUpToLoad : RefreshState.PullDownToRefresh);
                if (!dispatchNestedScroll && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
            int i7 = this.f0 - i6;
            this.f0 = i7;
            w(i7);
        }
        if (!this.I0 || i3 >= 0) {
            return;
        }
        this.I0 = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i2) {
        this.j0.onNestedScrollAccepted(view, view2, i2);
        this.i0.startNestedScroll(i2 & 2);
        this.f0 = this.b;
        this.g0 = true;
        t(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i2) {
        return (isEnabled() && isNestedScrollingEnabled() && (i2 & 2) != 0) && (this.K || this.B || this.C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NonNull View view) {
        this.j0.onStopNestedScroll(view);
        this.g0 = false;
        this.f0 = 0;
        y();
        this.i0.stopNestedScroll();
    }

    public glide.u_.a.a.b.a.f p(int i2) {
        q(i2, true, Boolean.FALSE);
        return this;
    }

    public glide.u_.a.a.b.a.f q(int i2, boolean z, Boolean bool) {
        int i3 = i2 >> 16;
        int i4 = (i2 << 16) >> 16;
        g gVar = new g(i3, bool, z);
        if (i4 > 0) {
            this.z0.postDelayed(gVar, i4);
        } else {
            gVar.run();
        }
        return this;
    }

    public glide.u_.a.a.b.a.f r(boolean z) {
        if (z) {
            q(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), DownloadSettingValues.DEFAULT_304_MAX_AGE) << 16, true, Boolean.FALSE);
            return this;
        }
        q(0, false, null);
        return this;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View j2 = this.x0.j();
        if ((Build.VERSION.SDK_INT >= 21 || !(j2 instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(j2)) {
            this.p = z;
            super.requestDisallowInterceptTouchEvent(z);
        }
    }

    public glide.u_.a.a.b.a.f s() {
        q(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.D0))), DownloadSettingValues.DEFAULT_304_MAX_AGE) << 16, true, Boolean.TRUE);
        return this;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.Q = z;
        this.i0.setNestedScrollingEnabled(z);
    }

    public void setStateDirectLoading(boolean z) {
        RefreshState refreshState = this.B0;
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2) {
            this.D0 = System.currentTimeMillis();
            this.I0 = true;
            x(refreshState2);
            glide.u_.a.a.b.c.e eVar = this.c0;
            if (eVar != null) {
                if (z) {
                    eVar.c(this);
                }
            } else if (this.d0 == null) {
                k(DownloadErrorCode.ERROR_CRONET_ERROR_BASE);
            }
            glide.u_.a.a.b.a.a aVar = this.w0;
            if (aVar != null) {
                int i2 = this.m0;
                aVar.q(this, i2, (int) (this.r0 * i2));
            }
            glide.u_.a.a.b.c.f fVar = this.d0;
            if (fVar == null || !(this.w0 instanceof glide.u_.a.a.b.a.c)) {
                return;
            }
            if (z) {
                fVar.c(this);
            }
            glide.u_.a.a.b.c.f fVar2 = this.d0;
            glide.u_.a.a.b.a.c cVar = this.w0;
            int i3 = this.m0;
            fVar2.k(cVar, i3, (int) (this.r0 * i3));
        }
    }

    public void setStateLoading(boolean z) {
        b bVar = new b(z);
        x(RefreshState.LoadReleased);
        ValueAnimator b2 = this.A0.b(-this.m0);
        if (b2 != null) {
            b2.addListener(bVar);
        }
        glide.u_.a.a.b.a.a aVar = this.w0;
        if (aVar != null) {
            int i2 = this.m0;
            aVar.a(this, i2, (int) (this.r0 * i2));
        }
        glide.u_.a.a.b.c.f fVar = this.d0;
        if (fVar != null) {
            glide.u_.a.a.b.a.c cVar = this.w0;
            if (cVar instanceof glide.u_.a.a.b.a.c) {
                int i3 = this.m0;
                fVar.l(cVar, i3, (int) (this.r0 * i3));
            }
        }
        if (b2 == null) {
            bVar.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(boolean z) {
        c cVar = new c(z);
        x(RefreshState.RefreshReleased);
        ValueAnimator b2 = this.A0.b(this.k0);
        if (b2 != null) {
            b2.addListener(cVar);
        }
        glide.u_.a.a.b.a.a aVar = this.v0;
        if (aVar != null) {
            int i2 = this.k0;
            aVar.a(this, i2, (int) (this.q0 * i2));
        }
        glide.u_.a.a.b.c.f fVar = this.d0;
        if (fVar != null) {
            glide.u_.a.a.b.a.d dVar = this.v0;
            if (dVar instanceof glide.u_.a.a.b.a.d) {
                int i3 = this.k0;
                fVar.i(dVar, i3, (int) (this.q0 * i3));
            }
        }
        if (b2 == null) {
            cVar.onAnimationEnd(null);
        }
    }

    public void setViceState(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2.isDragging && refreshState2.isHeader != refreshState.isHeader) {
            x(RefreshState.None);
        }
        if (this.C0 != refreshState) {
            this.C0 = refreshState;
        }
    }

    public boolean t(int i2) {
        if (i2 == 0) {
            if (this.M0 != null) {
                RefreshState refreshState = this.B0;
                if (refreshState.isFinishing || refreshState == RefreshState.TwoLevelReleased || refreshState == RefreshState.RefreshReleased || refreshState == RefreshState.LoadReleased) {
                    return true;
                }
                if (refreshState == RefreshState.PullDownCanceled) {
                    this.A0.g(RefreshState.PullDownToRefresh);
                } else if (refreshState == RefreshState.PullUpCanceled) {
                    this.A0.g(RefreshState.PullUpToLoad);
                }
                this.M0.setDuration(0L);
                this.M0.cancel();
                this.M0 = null;
            }
            this.L0 = null;
        }
        return this.M0 != null;
    }

    public boolean u(boolean z) {
        return z && !this.M;
    }

    public boolean v(boolean z, @Nullable glide.u_.a.a.b.a.a aVar) {
        return z || this.M || aVar == null || aVar.getSpinnerStyle() == glide.u_.a.a.b.b.b.f;
    }

    public void w(float f2) {
        RefreshState refreshState;
        float f3 = (!this.g0 || this.P || f2 >= 0.0f || this.x0.h()) ? f2 : 0.0f;
        if (f3 > this.g * 5 && getTag() == null) {
            int i2 = R.id.srl_tag;
            if (getTag(i2) == null) {
                float f4 = this.k;
                int i3 = this.g;
                if (f4 < i3 / 6.0f && this.j < i3 / 16.0f) {
                    Toast.makeText(getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
                    setTag(i2, "你这么死拉，臣妾做不到啊！");
                }
            }
        }
        RefreshState refreshState2 = this.B0;
        if (refreshState2 == RefreshState.TwoLevel && f3 > 0.0f) {
            this.A0.e(Math.min((int) f3, getMeasuredHeight()), true);
        } else if (refreshState2 == RefreshState.Refreshing && f3 >= 0.0f) {
            int i4 = this.k0;
            if (f3 < i4) {
                this.A0.e((int) f3, true);
            } else {
                double d2 = (this.q0 - 1.0f) * i4;
                int max = Math.max((this.g * 4) / 3, getHeight());
                int i5 = this.k0;
                double d3 = max - i5;
                double max2 = Math.max(0.0f, (f3 - i5) * this.l);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.A0.e(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.k0, true);
            }
        } else if (f3 < 0.0f && (refreshState2 == RefreshState.Loading || ((this.H && this.T && this.U && u(this.C)) || (this.L && !this.T && u(this.C))))) {
            int i6 = this.m0;
            if (f3 > (-i6)) {
                this.A0.e((int) f3, true);
            } else {
                double d5 = (this.r0 - 1.0f) * i6;
                int max3 = Math.max((this.g * 4) / 3, getHeight());
                int i7 = this.m0;
                double d6 = max3 - i7;
                double d7 = -Math.min(0.0f, (i7 + f3) * this.l);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.A0.e(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.m0, true);
            }
        } else if (f3 >= 0.0f) {
            double d9 = this.q0 * this.k0;
            double max4 = Math.max(this.g / 2, getHeight());
            double max5 = Math.max(0.0f, this.l * f3);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.A0.e((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.r0 * this.m0;
            double max6 = Math.max(this.g / 2, getHeight());
            double d12 = -Math.min(0.0f, this.l * f3);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.A0.e((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (!this.L || this.T || !u(this.C) || f3 >= 0.0f || (refreshState = this.B0) == RefreshState.Refreshing || refreshState == RefreshState.Loading || refreshState == RefreshState.LoadFinish) {
            return;
        }
        if (this.S) {
            this.L0 = null;
            this.A0.b(-this.m0);
        }
        setStateDirectLoading(false);
        this.z0.postDelayed(new f(), this.f);
    }

    public void x(RefreshState refreshState) {
        RefreshState refreshState2 = this.B0;
        if (refreshState2 != refreshState) {
            this.B0 = refreshState;
            this.C0 = refreshState;
            glide.u_.a.a.b.a.a aVar = this.v0;
            glide.u_.a.a.b.a.a aVar2 = this.w0;
            glide.u_.a.a.b.c.f fVar = this.d0;
            if (aVar != null) {
                aVar.p(this, refreshState2, refreshState);
            }
            if (aVar2 != null) {
                aVar2.p(this, refreshState2, refreshState);
            }
            if (fVar != null) {
                fVar.p(this, refreshState2, refreshState);
            }
            if (refreshState == RefreshState.LoadFinish) {
                this.I0 = false;
                return;
            }
            return;
        }
        if (this.C0 != refreshState2) {
            this.C0 = refreshState2;
        }
    }

    public void y() {
        RefreshState refreshState = this.B0;
        if (refreshState == RefreshState.TwoLevel) {
            if (this.w > -1000 && this.b > getHeight() / 2) {
                ValueAnimator b2 = this.A0.b(getHeight());
                if (b2 != null) {
                    b2.setDuration(this.e);
                    return;
                }
                return;
            }
            if (this.n) {
                this.A0.a();
                return;
            }
            return;
        }
        RefreshState refreshState2 = RefreshState.Loading;
        if (refreshState != refreshState2 && (!this.H || !this.T || !this.U || this.b >= 0 || !u(this.C))) {
            RefreshState refreshState3 = this.B0;
            RefreshState refreshState4 = RefreshState.Refreshing;
            if (refreshState3 == refreshState4) {
                int i2 = this.b;
                int i3 = this.k0;
                if (i2 > i3) {
                    this.A0.b(i3);
                    return;
                } else {
                    if (i2 < 0) {
                        this.A0.b(0);
                        return;
                    }
                    return;
                }
            }
            if (refreshState3 == RefreshState.PullDownToRefresh) {
                this.A0.g(RefreshState.PullDownCanceled);
                return;
            }
            if (refreshState3 == RefreshState.PullUpToLoad) {
                this.A0.g(RefreshState.PullUpCanceled);
                return;
            }
            if (refreshState3 == RefreshState.ReleaseToRefresh) {
                this.A0.g(refreshState4);
                return;
            }
            if (refreshState3 == RefreshState.ReleaseToLoad) {
                this.A0.g(refreshState2);
                return;
            }
            if (refreshState3 == RefreshState.ReleaseToTwoLevel) {
                this.A0.g(RefreshState.TwoLevelReleased);
                return;
            }
            if (refreshState3 == RefreshState.RefreshReleased) {
                if (this.M0 == null) {
                    this.A0.b(this.k0);
                    return;
                }
                return;
            } else if (refreshState3 == RefreshState.LoadReleased) {
                if (this.M0 == null) {
                    this.A0.b(-this.m0);
                    return;
                }
                return;
            } else {
                if (refreshState3 == RefreshState.LoadFinish || this.b == 0) {
                    return;
                }
                this.A0.b(0);
                return;
            }
        }
        int i4 = this.b;
        int i5 = this.m0;
        if (i4 < (-i5)) {
            this.A0.b(-i5);
        } else if (i4 > 0) {
            this.A0.b(0);
        }
    }

    public glide.u_.a.a.b.a.f z(boolean z) {
        this.V = true;
        this.C = z;
        return this;
    }

    public SmartRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = DownloadSettingValues.DEFAULT_304_MAX_AGE;
        this.f = DownloadSettingValues.DEFAULT_304_MAX_AGE;
        this.l = 0.5f;
        this.m = 'n';
        this.q = -1;
        this.r = -1;
        this.s = -1;
        this.t = -1;
        this.B = true;
        this.C = false;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = true;
        this.H = false;
        this.I = true;
        this.J = true;
        this.K = false;
        this.L = true;
        this.M = false;
        this.N = true;
        this.O = true;
        this.P = true;
        this.Q = true;
        this.R = false;
        this.S = false;
        this.T = false;
        this.U = false;
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.h0 = new int[2];
        this.i0 = new NestedScrollingChildHelper(this);
        this.j0 = new NestedScrollingParentHelper(this);
        glide.u_.a.a.b.b.a aVar = glide.u_.a.a.b.b.a_.c;
        this.l0 = aVar;
        this.n0 = aVar;
        this.q0 = 2.5f;
        this.r0 = 2.5f;
        this.s0 = 1.0f;
        this.t0 = 1.0f;
        this.u0 = 0.16666667f;
        this.A0 = new k();
        RefreshState refreshState = RefreshState.None;
        this.B0 = refreshState;
        this.C0 = refreshState;
        this.D0 = 0L;
        this.E0 = 0;
        this.F0 = 0;
        this.I0 = false;
        this.J0 = false;
        this.K0 = null;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.z0 = new Handler(Looper.getMainLooper());
        this.x = new Scroller(context);
        this.y = VelocityTracker.obtain();
        this.g = context.getResources().getDisplayMetrics().heightPixels;
        this.z = new glide.u_.a.a.b.e.b(glide.u_.a.a.b.e.b.b);
        this.a = viewConfiguration.getScaledTouchSlop();
        this.u = viewConfiguration.getScaledMinimumFlingVelocity();
        this.v = viewConfiguration.getScaledMaximumFlingVelocity();
        this.m0 = glide.u_.a.a.b.e.b.c(60.0f);
        this.k0 = glide.u_.a.a.b.e.b.c(100.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout);
        if (!obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_android_clipToPadding)) {
            super.setClipToPadding(false);
        }
        if (!obtainStyledAttributes.hasValue(R.styleable.SmartRefreshLayout_android_clipChildren)) {
            super.setClipChildren(false);
        }
        glide.u_.a.a.b.c.d dVar = P0;
        if (dVar != null) {
            dVar.a(context, this);
        }
        this.l = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlDragRate, this.l);
        this.q0 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.q0);
        this.r0 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.r0);
        this.s0 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.s0);
        this.t0 = obtainStyledAttributes.getFloat(R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.t0);
        this.B = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableRefresh, this.B);
        this.f = obtainStyledAttributes.getInt(R.styleable.SmartRefreshLayout_srlReboundDuration, this.f);
        int i2 = R.styleable.SmartRefreshLayout_srlEnableLoadMore;
        this.C = obtainStyledAttributes.getBoolean(i2, this.C);
        int i3 = R.styleable.SmartRefreshLayout_srlHeaderHeight;
        this.k0 = obtainStyledAttributes.getDimensionPixelOffset(i3, this.k0);
        int i4 = R.styleable.SmartRefreshLayout_srlFooterHeight;
        this.m0 = obtainStyledAttributes.getDimensionPixelOffset(i4, this.m0);
        this.o0 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.o0);
        this.p0 = obtainStyledAttributes.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.p0);
        this.R = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.R);
        this.S = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.S);
        int i5 = R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent;
        this.F = obtainStyledAttributes.getBoolean(i5, this.F);
        int i6 = R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent;
        this.G = obtainStyledAttributes.getBoolean(i6, this.G);
        this.I = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.I);
        this.L = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.L);
        this.J = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.J);
        this.M = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.M);
        this.N = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.N);
        this.O = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.O);
        this.P = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.P);
        boolean z = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.H);
        this.H = z;
        this.H = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, z);
        this.D = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.D);
        this.E = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.E);
        this.K = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.K);
        this.q = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.q);
        this.r = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.r);
        this.s = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.s);
        this.t = obtainStyledAttributes.getResourceId(R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.t);
        boolean z2 = obtainStyledAttributes.getBoolean(R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.Q);
        this.Q = z2;
        this.i0.setNestedScrollingEnabled(z2);
        this.V = this.V || obtainStyledAttributes.hasValue(i2);
        this.W = this.W || obtainStyledAttributes.hasValue(i5);
        this.a0 = this.a0 || obtainStyledAttributes.hasValue(i6);
        this.l0 = obtainStyledAttributes.hasValue(i3) ? glide.u_.a.a.b.b.a_.i : this.l0;
        this.n0 = obtainStyledAttributes.hasValue(i4) ? glide.u_.a.a.b.b.a_.i : this.n0;
        int color = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
        int color2 = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
        if (color2 != 0) {
            if (color != 0) {
                this.A = new int[]{color2, color};
            } else {
                this.A = new int[]{color2};
            }
        } else if (color != 0) {
            this.A = new int[]{0, color};
        }
        if (this.M && !this.V && !this.C) {
            this.C = true;
        }
        obtainStyledAttributes.recycle();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int a;
        public glide.u_.a.a.b.b.b b;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0;
            this.b = null;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SmartRefreshLayout_Layout);
            this.a = obtainStyledAttributes.getColor(R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.a);
            int i = R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle;
            if (obtainStyledAttributes.hasValue(i)) {
                this.b = glide.u_.a.a.b.b.b.i[obtainStyledAttributes.getInt(i, glide.u_.a.a.b.b.b.d.a)];
            }
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }
}
