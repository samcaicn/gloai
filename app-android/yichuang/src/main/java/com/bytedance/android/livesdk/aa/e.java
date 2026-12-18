package com.bytedance.android.livesdk.aa;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import com.bytedance.android.livesdk.aa.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OverScrollBounceEffectDecoratorBase.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class e implements View.OnTouchListener, com.bytedance.android.livesdk.aa.a {
    protected final f a;
    protected final com.bytedance.android.livesdk.aa.a_.a b;
    protected final d c;
    protected final g d;
    protected final b e;
    protected c f;
    protected boolean g;
    protected com.bytedance.android.livesdk.aa.b h;
    protected com.bytedance.android.livesdk.aa.c i;
    protected float j;
    protected boolean k;
    protected View l;
    protected View m;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a {
        public Property<View, Float> a;
        public float b;
        public float c;

        public abstract void a(View view);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface c {
        int a();

        void a(c cVar);

        boolean a(MotionEvent motionEvent);

        boolean b(MotionEvent motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* renamed from: com.bytedance.android.livesdk.aa.e$e, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class AbstractC0033e {
        public float a;
        public float b;
        public boolean c;

        public abstract boolean a(View view, MotionEvent motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class f {
        protected int a;
        protected float b;
        protected boolean c;
    }

    public abstract void a(View view, float f2);

    public abstract void a(View view, float f2, MotionEvent motionEvent);

    public abstract AbstractC0033e e();

    public abstract a f();

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class d implements c {
        final AbstractC0033e a;

        @Override // com.bytedance.android.livesdk.aa.e.c
        public int a() {
            return 0;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean b(MotionEvent motionEvent) {
            return false;
        }

        public d() {
            this.a = e.this.e();
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean a(MotionEvent motionEvent) {
            if (!this.a.a(e.this.b.a(), motionEvent)) {
                return false;
            }
            if (!(e.this.b.b() && this.a.c) && (!e.this.b.c() || this.a.c)) {
                return false;
            }
            if (e.this.k && e.this.l == null) {
                if (this.a.c) {
                    if (e.this.c().getOverScrollMode() != 0) {
                        e.this.c().setOverScrollMode(0);
                    }
                    return false;
                }
                if (e.this.c().getOverScrollMode() != 2) {
                    e.this.c().setOverScrollMode(2);
                }
            }
            e.this.a.a = motionEvent.getPointerId(0);
            e.this.a.b = this.a.a;
            e.this.a.c = this.a.c;
            e eVar = e.this;
            eVar.a(eVar.d);
            return e.this.d.a(motionEvent);
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public void a(c cVar) {
            e.this.h.a(e.this, ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite")).a(), a());
        }
    }

    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    protected class g implements c {
        protected final float a;
        protected final float b;
        final AbstractC0033e c;
        int d;

        public g(float f, float f2) {
            this.c = e.this.e();
            this.a = f;
            this.b = f2;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public int a() {
            return this.d;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean a(MotionEvent motionEvent) {
            if (e.this.a.a != motionEvent.getPointerId(0)) {
                e eVar = e.this;
                eVar.a(eVar.e);
                return true;
            }
            View a = e.this.b.a();
            if (!this.c.a(a, motionEvent)) {
                return true;
            }
            float f = this.c.b / (this.c.c == e.this.a.c ? this.a : this.b);
            float f2 = this.c.a + f;
            if ((e.this.a.c && !this.c.c && f2 <= e.this.a.b) || (!e.this.a.c && this.c.c && f2 >= e.this.a.b)) {
                e eVar2 = e.this;
                eVar2.a(a, eVar2.a.b, motionEvent);
                e.this.i.a(e.this, this.d, 0.0f);
                e eVar3 = e.this;
                eVar3.a(eVar3.c);
                return true;
            }
            if (a.getParent() != null) {
                a.getParent().requestDisallowInterceptTouchEvent(true);
            }
            long eventTime = motionEvent.getEventTime() - motionEvent.getHistoricalEventTime(0);
            if (eventTime > 0) {
                e.this.j = f / ((float) eventTime);
            }
            e.this.a(a, f2);
            e.this.i.a(e.this, this.d, f2);
            return true;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean b(MotionEvent motionEvent) {
            e eVar = e.this;
            eVar.a(eVar.e);
            return false;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public void a(c cVar) {
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            this.d = e.this.a.c ? 1 : 2;
            e.this.h.a(e.this, cVar2.a(), a());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: OverScrollBounceEffectDecoratorBase.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class b implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener, c {
        protected final Interpolator a = new DecelerateInterpolator();
        protected final float b;
        protected final float c;
        protected final a d;

        @Override // com.bytedance.android.livesdk.aa.e.c
        public int a() {
            return 3;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean a(MotionEvent motionEvent) {
            return true;
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public boolean b(MotionEvent motionEvent) {
            return true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public b(float f) {
            this.b = f;
            this.c = f * 2.0f;
            this.d = e.this.f();
        }

        @Override // com.bytedance.android.livesdk.aa.e.c
        public void a(c cVar) {
            Animator b;
            e.this.h.a(e.this, ((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite")).a(), a());
            if (e.this.g) {
                b = c();
            } else {
                b = b();
            }
            b.addListener(this);
            b.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            e eVar = e.this;
            eVar.a(eVar.c);
            e.this.i.a();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            e.this.i.a(e.this, 3, ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, "com.byted.broadcast.lite")).floatValue());
        }

        public Animator b() {
            View a = e.this.b.a();
            this.d.a(a);
            if (e.this.j == 0.0f || ((e.this.j < 0.0f && e.this.a.c) || (e.this.j > 0.0f && !e.this.a.c))) {
                return a(a, this.d.b);
            }
            float f = (-e.this.j) / this.b;
            float f2 = f >= 0.0f ? f : 0.0f;
            float f3 = this.d.b + (((-e.this.j) * e.this.j) / this.c);
            ObjectAnimator a2 = a(a, (int) f2, f3);
            ObjectAnimator a3 = a(a, f3);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(a2, a3);
            return animatorSet;
        }

        public ObjectAnimator a(View view, int i, float f) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.d.a, f);
            ofFloat.setDuration(i);
            ofFloat.setInterpolator(this.a);
            ofFloat.addUpdateListener(this);
            return ofFloat;
        }

        public ObjectAnimator a(View view, float f) {
            float abs = (Math.abs(f) / this.d.c) * 800.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.d.a, e.this.a.b);
            ofFloat.setDuration(Math.max((int) abs, 200));
            ofFloat.setInterpolator(this.a);
            ofFloat.addUpdateListener(this);
            return ofFloat;
        }

        public Animator c() {
            View a = e.this.b.a();
            this.d.a(a);
            ObjectAnimator b = b(a, 400, e.this.a.b);
            ObjectAnimator b2 = (e.this.l == null || !e.this.a.c) ? null : b(e.this.l, 400, -e.this.l.getHeight());
            if (e.this.m != null && !e.this.a.c) {
                b2 = b(e.this.m, 400, a.getBottom());
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(b);
            if (b2 != null) {
                animatorSet.play(b2).with(b);
            }
            return animatorSet;
        }

        public ObjectAnimator b(View view, int i, float f) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, this.d.a, f);
            ofFloat.setDuration(Math.max(i, 200));
            ofFloat.setInterpolator(this.a);
            ofFloat.addUpdateListener(this);
            return ofFloat;
        }
    }

    public e(com.bytedance.android.livesdk.aa.a_.a aVar, View view, View view2, float f2, float f3, float f4) {
        com.bytedance.android.livesdk.aa.a_.a aVar2 = (com.bytedance.android.livesdk.aa.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.aa.a_.a.class, "com.byted.broadcast.lite");
        this.a = new f();
        this.g = false;
        this.h = new d.a();
        this.i = new d.b();
        this.b = aVar2;
        this.l = view;
        this.m = view2;
        this.e = new b(f2);
        this.d = new g(f3, f4);
        d dVar = new d();
        this.c = dVar;
        this.f = dVar;
        this.g = true;
        d();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                return this.f.a(motionEvent);
            }
            if (action != 3) {
                return false;
            }
        }
        return this.f.b(motionEvent);
    }

    @Override // com.bytedance.android.livesdk.aa.a
    public void a(com.bytedance.android.livesdk.aa.c cVar) {
        com.bytedance.android.livesdk.aa.c cVar2 = (com.bytedance.android.livesdk.aa.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.livesdk.aa.c.class, "com.byted.broadcast.lite");
        if (cVar2 == null) {
            cVar2 = new d.b();
        }
        this.i = cVar2;
    }

    public View c() {
        return this.b.a();
    }

    @Override // com.bytedance.android.livesdk.aa.a
    public com.bytedance.android.livesdk.aa.a_.a a() {
        return this.b;
    }

    public void a(c cVar) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        c cVar3 = this.f;
        this.f = cVar2;
        cVar2.a(cVar3);
    }

    public void d() {
        c().setOnTouchListener(this);
        c().setOverScrollMode(2);
    }

    @Override // com.bytedance.android.livesdk.aa.a
    public void a(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.android.livesdk.aa.a
    public View b() {
        return this.m;
    }
}
