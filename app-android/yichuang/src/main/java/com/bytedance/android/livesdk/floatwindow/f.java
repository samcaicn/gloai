package com.bytedance.android.livesdk.floatwindow;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.floatwindow.g;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveFloatWindow.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f extends b {
    private e a;
    private g.a b;
    private ValueAnimator c;
    private ValueAnimator d;
    private TimeInterpolator e;
    private float f;
    private float g;
    private float h;
    private float i;
    private boolean j;
    private int k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;

    private f() {
        this.j = false;
        this.l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(g.a aVar, Activity activity) {
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        this.j = false;
        this.l = true;
        this.b = aVar;
        this.a = new e(activity2);
        i();
        this.a.b(aVar.d, aVar.e);
        this.a.a(aVar.f, aVar.g, aVar.h);
        this.a.a(aVar.b);
        if (aVar.w) {
            this.a.h();
        }
    }

    private void i() {
        e().setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.android.livesdk.floatwindow.f.1
            float a;
            float b;
            float c;
            float d;
            int e;
            int f;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        glide.this.h = motionEvent.getRawX();
                        glide.this.i = motionEvent.getRawY();
                        f fVar = glide.this;
                        fVar.j = Math.abs(fVar.h - glide.this.f) > ((float) glide.this.k) || Math.abs(glide.this.i - glide.this.g) > ((float) glide.this.k);
                        glide.this.a(view);
                    } else if (action == 2) {
                        this.c = motionEvent.getRawX() - this.a;
                        this.d = motionEvent.getRawY() - this.b;
                        if (Math.abs(this.c) > 0.0f || Math.abs(this.d) > 0.0f) {
                            this.e = (int) (glide.this.a.f() + this.c);
                            this.f = (int) (glide.this.a.g() + this.d);
                            if (glide.this.b.t) {
                                if (this.e < glide.this.b.k) {
                                    this.e = glide.this.b.k;
                                }
                                if (this.e > (glide.this.n - view.getWidth()) - glide.this.b.l) {
                                    this.e = (glide.this.n - glide.this.b.l) - view.getWidth();
                                }
                                if (this.f < glide.this.b.m) {
                                    this.f = glide.this.b.m;
                                }
                                if (this.f > (glide.this.o - view.getHeight()) - glide.this.b.n) {
                                    this.f = (glide.this.o - glide.this.b.n) - view.getHeight();
                                }
                            }
                            if (glide.this.b.j != 5) {
                                glide.this.a.a(this.e, this.f);
                                if (glide.this.b.s != null) {
                                    glide.this.b.s.a(this.e, this.f);
                                }
                            }
                        }
                        this.a = motionEvent.getRawX();
                        this.b = motionEvent.getRawY();
                    }
                } else {
                    glide.this.f = motionEvent.getRawX();
                    glide.this.g = motionEvent.getRawY();
                    this.a = motionEvent.getRawX();
                    this.b = motionEvent.getRawY();
                    glide.this.l();
                    f fVar2 = glide.this;
                    fVar2.o = UIUtils.getScreenHeight(fVar2.b.a);
                    f fVar3 = glide.this;
                    fVar3.n = UIUtils.getScreenWidth(fVar3.b.a);
                }
                return glide.this.j;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        int i = this.b.j;
        if (i != 3) {
            if (i == 4) {
                ValueAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("x", this.a.f(), this.b.g), PropertyValuesHolder.ofInt("y", this.a.g(), this.b.h));
                this.c = ofPropertyValuesHolder;
                ofPropertyValuesHolder.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.floatwindow.f.2
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue("x"), Integer.class, "com.byted.broadcast.lite")).intValue();
                        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue("y"), Integer.class, "com.byted.broadcast.lite")).intValue();
                        glide.this.a.a(intValue, intValue2);
                        if (glide.this.b.s != null) {
                            glide.this.b.s.a(intValue, intValue2);
                        }
                    }
                });
                j();
                return;
            }
        } else if (this.j) {
            int f = this.a.f();
            int screenWidth = (f * 2) + view.getWidth() > UIUtils.getScreenWidth(this.b.a) ? (UIUtils.getScreenWidth(this.b.a) - view.getWidth()) - this.b.l : this.b.k;
            int g = this.a.g();
            int g2 = this.a.g();
            if (g2 < this.b.m) {
                g2 = this.b.m;
            } else if (g2 > an.a() - this.b.n) {
                g2 = an.a() - this.b.n;
            }
            if ((this.b.n != 0 || this.b.m != 0) && g != g2) {
                ValueAnimator ofPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofInt("x", f, screenWidth), PropertyValuesHolder.ofInt("y", g, g2));
                this.c = ofPropertyValuesHolder2;
                ofPropertyValuesHolder2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.floatwindow.f.3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue("x"), Integer.class, "com.byted.broadcast.lite")).intValue();
                        int intValue2 = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue("y"), Integer.class, "com.byted.broadcast.lite")).intValue();
                        glide.this.a.a(intValue, intValue2);
                        if (glide.this.b.s != null) {
                            glide.this.b.s.a(intValue, intValue2);
                        }
                    }
                });
            } else {
                ValueAnimator ofInt = ObjectAnimator.ofInt(f, screenWidth);
                this.c = ofInt;
                ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.floatwindow.f.4
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                        glide.this.a.c(intValue);
                        if (glide.this.b.s != null) {
                            glide.this.b.s.a(intValue, glide.this.a.g());
                        }
                    }
                });
            }
            j();
            return;
        }
        if (!this.j && this.b.s != null) {
            this.b.s.c();
        }
        if (!this.j || this.b.s == null) {
            return;
        }
        this.b.s.b();
    }

    private void j() {
        if (this.b.p == null) {
            if (this.e == null) {
                this.e = new DecelerateInterpolator();
            }
            this.b.p = this.e;
        }
        this.c.setInterpolator(this.b.p);
        this.c.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.floatwindow.f.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                glide.this.c.removeAllUpdateListeners();
                glide.this.c.removeAllListeners();
                glide.this.c = null;
                if (glide.this.b.s != null) {
                    glide.this.b.s.b();
                }
            }
        });
        this.c.setDuration(this.b.o).start();
        if (this.b.s != null) {
            this.b.s.a();
        }
    }

    private void k() {
        if (this.b.v == null) {
            if (this.e == null) {
                this.e = new DecelerateInterpolator();
            }
            this.b.v = this.e;
        }
        this.d.setInterpolator(this.b.v);
        this.d.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.floatwindow.f.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                glide.this.d.removeAllUpdateListeners();
                glide.this.d.removeAllListeners();
                glide.this.d = null;
                if (glide.this.b.s != null) {
                    glide.this.b.s.h();
                }
            }
        });
        this.d.setDuration(this.b.u).start();
        if (this.b.s != null) {
            this.b.s.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return;
        }
        this.c.cancel();
    }

    public void a() {
        int i;
        if (this.l) {
            this.a.j();
            this.l = false;
            this.m = true;
        } else {
            if (this.m) {
                return;
            }
            e().setVisibility(0);
            this.m = true;
        }
        if (this.b.s != null) {
            this.b.s.d();
        }
        if (this.b.u > 0) {
            if ((this.a.f() * 2) + this.b.d > an.b()) {
                i = an.b();
            } else {
                i = -this.b.d;
            }
            ValueAnimator ofInt = ObjectAnimator.ofInt(i, this.a.f());
            this.d = ofInt;
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.floatwindow.-$$Lambda$f$VCIJfrJop9o_nJRda3JmlSpc4Lw
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    glide.this.a(valueAnimator);
                }
            });
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.a.c(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    public void b() {
        if (this.l || !this.m) {
            return;
        }
        e().setVisibility(4);
        this.m = false;
        if (this.b.s != null) {
            this.b.s.e();
        }
    }

    public void c() {
        g.a(this.b.q);
        this.a.k();
        this.m = false;
        if (this.b.s != null) {
            this.b.s.f();
        }
    }

    public boolean d() {
        return this.m;
    }

    public View e() {
        this.k = ViewConfiguration.get(this.b.a).getScaledTouchSlop();
        return this.b.b;
    }

    public int f() {
        return this.a.f();
    }

    public int g() {
        return this.a.g();
    }

    public e h() {
        return this.a;
    }

    public void a(Configuration configuration) {
        e eVar;
        boolean z;
        if (configuration == null || e() == null || (eVar = this.a) == null) {
            return;
        }
        int f = eVar.f();
        int g = this.a.g();
        int width = e().getWidth();
        int height = e().getHeight();
        int screenWidth = UIUtils.getScreenWidth(this.b.a);
        int screenHeight = UIUtils.getScreenHeight(this.b.a);
        boolean z2 = true;
        if (f < this.b.k) {
            f = this.b.k;
            z = true;
        } else {
            z = false;
        }
        if (f > (screenWidth - width) - this.b.l) {
            f = (screenWidth - this.b.l) - width;
            z = true;
        }
        if (g < 0) {
            g = 0;
            z = true;
        }
        int i = screenHeight - height;
        if (g > i) {
            g = i;
        } else {
            z2 = z;
        }
        if (z2) {
            this.a.a(f, g);
        }
    }
}
