package com.bytedance.android.livesdk.widget.recyclerview;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FastScroller.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends LiveOuterRecyclerView.f implements LiveOuterRecyclerView.k {
    private static final int[] k = {R.attr.state_pressed};
    private static final int[] l = new int[0];
    private final Runnable D;
    private final LiveOuterRecyclerView.l E;
    final StateListDrawable a;
    final Drawable b;
    int c;
    int d;
    float e;
    int f;
    int g;
    float h;
    final ValueAnimator i;
    int j;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final StateListDrawable q;
    private final Drawable r;
    private final int s;
    private final int t;
    private LiveOuterRecyclerView w;
    private int u = 0;
    private int v = 0;
    private boolean x = false;
    private boolean y = false;
    private int z = 0;
    private int A = 0;
    private final int[] B = new int[2];
    private final int[] C = new int[2];

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.k
    public void a(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(LiveOuterRecyclerView liveOuterRecyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i, int i2, int i3) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.i = ofFloat;
        this.j = 0;
        this.D = new Runnable() { // from class: com.bytedance.android.livesdk.widget.recyclerview.g.1
            @Override // java.lang.Runnable
            public void run() {
                g.this.b(500);
            }
        };
        this.E = new LiveOuterRecyclerView.l() { // from class: com.bytedance.android.livesdk.widget.recyclerview.g.2
            @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.l
            public void a(LiveOuterRecyclerView liveOuterRecyclerView2, int i4, int i5) {
                g.this.a(liveOuterRecyclerView2.computeHorizontalScrollOffset(), liveOuterRecyclerView2.computeVerticalScrollOffset());
            }
        };
        this.a = stateListDrawable;
        this.b = drawable;
        this.q = stateListDrawable2;
        this.r = drawable2;
        this.o = Math.max(i, stateListDrawable.getIntrinsicWidth());
        this.p = Math.max(i, drawable.getIntrinsicWidth());
        this.s = Math.max(i, stateListDrawable2.getIntrinsicWidth());
        this.t = Math.max(i, drawable2.getIntrinsicWidth());
        this.m = i2;
        this.n = i3;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new a());
        ofFloat.addUpdateListener(new b());
        a(liveOuterRecyclerView);
    }

    public void a(LiveOuterRecyclerView liveOuterRecyclerView) {
        LiveOuterRecyclerView liveOuterRecyclerView2 = this.w;
        if (liveOuterRecyclerView2 == liveOuterRecyclerView) {
            return;
        }
        if (liveOuterRecyclerView2 != null) {
            d();
        }
        this.w = liveOuterRecyclerView;
        if (liveOuterRecyclerView != null) {
            c();
        }
    }

    private void c() {
        this.w.a((LiveOuterRecyclerView.f) this);
        this.w.a((LiveOuterRecyclerView.k) this);
        this.w.a(this.E);
    }

    private void d() {
        this.w.b((LiveOuterRecyclerView.f) this);
        this.w.b((LiveOuterRecyclerView.k) this);
        this.w.b(this.E);
        f();
    }

    void a() {
        this.w.invalidate();
    }

    void a(int i) {
        if (i == 2 && this.z != 2) {
            this.a.setState(k);
            f();
        }
        if (i == 0) {
            a();
        } else {
            b();
        }
        if (this.z == 2 && i != 2) {
            this.a.setState(l);
            c(Constants.CombineRequestInterval.LV2);
        } else if (i == 1) {
            c(ICustomToast.LENGTH_WITH_ICON);
        }
        this.z = i;
    }

    private boolean e() {
        return ViewCompat.getLayoutDirection(this.w) == 1;
    }

    public void b() {
        int i = this.j;
        if (i != 0) {
            if (i != 3) {
                return;
            } else {
                this.i.cancel();
            }
        }
        this.j = 1;
        ValueAnimator valueAnimator = this.i;
        valueAnimator.setFloatValues(((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), 1.0f);
        this.i.setDuration(500L);
        this.i.setStartDelay(0L);
        this.i.start();
    }

    void b(int i) {
        int i2 = this.j;
        if (i2 == 1) {
            this.i.cancel();
        } else if (i2 != 2) {
            return;
        }
        this.j = 3;
        ValueAnimator valueAnimator = this.i;
        valueAnimator.setFloatValues(((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue(), 0.0f);
        this.i.setDuration(i);
        this.i.start();
    }

    private void f() {
        this.w.removeCallbacks(this.D);
    }

    private void c(int i) {
        f();
        this.w.postDelayed(this.D, i);
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.f
    public void b(Canvas canvas, LiveOuterRecyclerView liveOuterRecyclerView, LiveOuterRecyclerView.s sVar) {
        if (this.u != this.w.getWidth() || this.v != this.w.getHeight()) {
            this.u = this.w.getWidth();
            this.v = this.w.getHeight();
            a(0);
        } else if (this.j != 0) {
            if (this.x) {
                a(canvas);
            }
            if (this.y) {
                b(canvas);
            }
        }
    }

    private void a(Canvas canvas) {
        int i = this.u;
        int i2 = this.o;
        int i3 = i - i2;
        int i4 = this.d;
        int i5 = this.c;
        int i6 = i4 - (i5 / 2);
        this.a.setBounds(0, 0, i2, i5);
        this.b.setBounds(0, 0, this.p, this.v);
        if (e()) {
            this.b.draw(canvas);
            canvas.translate(this.o, i6);
            canvas.scale(-1.0f, 1.0f);
            this.a.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.o, -i6);
            return;
        }
        canvas.translate(i3, 0.0f);
        this.b.draw(canvas);
        canvas.translate(0.0f, i6);
        this.a.draw(canvas);
        canvas.translate(-i3, -i6);
    }

    private void b(Canvas canvas) {
        int i = this.v;
        int i2 = this.s;
        int i3 = this.g;
        int i4 = this.f;
        this.q.setBounds(0, 0, i4, i2);
        this.r.setBounds(0, 0, this.u, this.t);
        canvas.translate(0.0f, i - i2);
        this.r.draw(canvas);
        canvas.translate(i3 - (i4 / 2), 0.0f);
        this.q.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    void a(int i, int i2) {
        int computeVerticalScrollRange = this.w.computeVerticalScrollRange();
        int i3 = this.v;
        this.x = computeVerticalScrollRange - i3 > 0 && i3 >= this.m;
        int computeHorizontalScrollRange = this.w.computeHorizontalScrollRange();
        int i4 = this.u;
        boolean z = computeHorizontalScrollRange - i4 > 0 && i4 >= this.m;
        this.y = z;
        boolean z2 = this.x;
        if (!z2 && !z) {
            if (this.z != 0) {
                a(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i3;
            this.d = (int) ((f * (i2 + (f / 2.0f))) / computeVerticalScrollRange);
            this.c = Math.min(i3, (i3 * i3) / computeVerticalScrollRange);
        }
        if (this.y) {
            float f2 = i4;
            this.g = (int) ((f2 * (i + (f2 / 2.0f))) / computeHorizontalScrollRange);
            this.f = Math.min(i4, (i4 * i4) / computeHorizontalScrollRange);
        }
        int i5 = this.z;
        if (i5 == 0 || i5 == 1) {
            a(1);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.k
    public boolean a(LiveOuterRecyclerView liveOuterRecyclerView, MotionEvent motionEvent) {
        int i = this.z;
        if (i == 1) {
            boolean a2 = a(motionEvent.getX(), motionEvent.getY());
            boolean b2 = b(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!a2 && !b2) {
                return false;
            }
            if (b2) {
                this.A = 1;
                this.h = (int) motionEvent.getX();
            } else if (a2) {
                this.A = 2;
                this.e = (int) motionEvent.getY();
            }
            a(2);
        } else if (i != 2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.widget.recyclerview.LiveOuterRecyclerView.k
    public void b(LiveOuterRecyclerView liveOuterRecyclerView, MotionEvent motionEvent) {
        if (this.z == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean a2 = a(motionEvent.getX(), motionEvent.getY());
            boolean b2 = b(motionEvent.getX(), motionEvent.getY());
            if (a2 || b2) {
                if (b2) {
                    this.A = 1;
                    this.h = (int) motionEvent.getX();
                } else if (a2) {
                    this.A = 2;
                    this.e = (int) motionEvent.getY();
                }
                a(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.z == 2) {
            this.e = 0.0f;
            this.h = 0.0f;
            a(1);
            this.A = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.z == 2) {
            b();
            if (this.A == 1) {
                b(motionEvent.getX());
            }
            if (this.A == 2) {
                a(motionEvent.getY());
            }
        }
    }

    private void a(float f) {
        int[] g = g();
        float max = Math.max(g[0], Math.min(g[1], f));
        if (Math.abs(this.d - max) < 2.0f) {
            return;
        }
        int a2 = a(this.e, max, g, this.w.computeVerticalScrollRange(), this.w.computeVerticalScrollOffset(), this.v);
        if (a2 != 0) {
            this.w.scrollBy(0, a2);
        }
        this.e = max;
    }

    private void b(float f) {
        int[] h = h();
        float max = Math.max(h[0], Math.min(h[1], f));
        if (Math.abs(this.g - max) < 2.0f) {
            return;
        }
        int a2 = a(this.h, max, h, this.w.computeHorizontalScrollRange(), this.w.computeHorizontalScrollOffset(), this.u);
        if (a2 != 0) {
            this.w.scrollBy(a2, 0);
        }
        this.h = max;
    }

    private int a(float f, float f2, int[] iArr, int i, int i2, int i3) {
        int i4 = iArr[1] - iArr[0];
        if (i4 == 0) {
            return 0;
        }
        int i5 = i - i3;
        int i6 = (int) (((f2 - f) / i4) * i5);
        int i7 = i2 + i6;
        if (i7 >= i5 || i7 < 0) {
            return 0;
        }
        return i6;
    }

    boolean a(float f, float f2) {
        if (!e() ? f >= this.u - this.o : f <= this.o / 2) {
            int i = this.d;
            int i2 = this.c;
            if (f2 >= i - (i2 / 2) && f2 <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean b(float f, float f2) {
        if (f2 >= this.v - this.s) {
            int i = this.g;
            int i2 = this.f;
            if (f >= i - (i2 / 2) && f <= i + (i2 / 2)) {
                return true;
            }
        }
        return false;
    }

    private int[] g() {
        int[] iArr = this.B;
        int i = this.n;
        iArr[0] = i;
        iArr[1] = this.v - i;
        return iArr;
    }

    private int[] h() {
        int[] iArr = this.C;
        int i = this.n;
        iArr[0] = i;
        iArr[1] = this.u - i;
        return iArr;
    }

    /* compiled from: FastScroller.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends AnimatorListenerAdapter {
        private boolean b = false;

        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.b) {
                this.b = false;
            } else if (((Float) ZeusTransformUtils.preCheckCast(g.this.i.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue() == 0.0f) {
                g.this.j = 0;
                g.this.a(0);
            } else {
                g.this.j = 2;
                g.this.a();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.b = true;
        }
    }

    /* compiled from: FastScroller.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue() * 255.0f);
            g.this.a.setAlpha(floatValue);
            g.this.b.setAlpha(floatValue);
            g.this.a();
        }
    }
}
