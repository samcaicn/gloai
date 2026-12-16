package com.bytedance.android.live.uikit.refresh;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: I18nSwipeRefreshLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends ViewGroup {
    private static final String c = "b";
    private static final int[] s = {R.attr.enabled};
    private Animation A;
    private Animation B;
    private float C;
    private boolean D;
    private int E;
    private int F;
    private boolean G;
    private Animation.AnimationListener H;
    private final Animation I;
    private final Animation J;
    protected int a;
    protected int b;
    private View d;
    private InterfaceC0030b e;
    private a f;
    private boolean g;
    private int h;
    private float i;
    private int j;
    private int k;
    private boolean l;
    private float m;
    private boolean n;
    private int o;
    private boolean p;
    private boolean q;
    private final DecelerateInterpolator r;
    private com.bytedance.android.live.uikit.refresh.a t;
    private int u;
    private float v;
    private MaterialProgressDrawable w;
    private Animation x;
    private Animation y;
    private Animation z;

    /* compiled from: I18nSwipeRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void b();
    }

    /* compiled from: I18nSwipeRefreshLayout.java */
    /* renamed from: com.bytedance.android.live.uikit.refresh.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0030b {
        void onRefresh();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    static /* synthetic */ void a(b bVar, Animation.AnimationListener animationListener) {
        bVar.b((Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorViewAlpha(int i) {
        this.t.getBackground().setAlpha(i);
        this.w.setAlpha(i);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getDisplayMetrics();
            if (i == 0) {
                int i2 = (int) (displayMetrics.density * 56.0f);
                this.E = i2;
                this.F = i2;
            } else {
                int i3 = (int) (displayMetrics.density * 40.0f);
                this.E = i3;
                this.F = i3;
            }
            this.t.setImageDrawable(null);
            this.w.a(i);
            this.t.setImageDrawable(this.w);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.content.Context r5, android.util.AttributeSet r6) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            r4.<init>(r5, r6)
            r0 = 0
            r4.g = r0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4.i = r2
            r4.l = r0
            r2 = -1
            r4.o = r2
            r4.u = r2
            com.bytedance.android.live.uikit.refresh.b$1 r2 = new com.bytedance.android.live.uikit.refresh.b$1
            r2.<init>()
            r4.H = r2
            com.bytedance.android.live.uikit.refresh.b$6 r2 = new com.bytedance.android.live.uikit.refresh.b$6
            r2.<init>()
            r4.I = r2
            com.bytedance.android.live.uikit.refresh.b$7 r2 = new com.bytedance.android.live.uikit.refresh.b$7
            r2.<init>()
            r4.J = r2
            android.view.ViewConfiguration r2 = android.view.ViewConfiguration.get(r5)
            int r2 = r2.getScaledTouchSlop()
            r4.h = r2
            android.content.res.Resources r2 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r4, r1)
            r3 = 17694721(0x10e0001, float:2.6081284E-38)
            int r2 = r2.getInteger(r3)
            r4.j = r2
            r4.setWillNotDraw(r0)
            android.view.animation.DecelerateInterpolator r2 = new android.view.animation.DecelerateInterpolator
            r3 = 1073741824(0x40000000, float:2.0)
            r2.<init>(r3)
            r4.r = r2
            int[] r2 = com.bytedance.android.live.uikit.refresh.b.s
            android.content.res.TypedArray r5 = r5.obtainStyledAttributes(r6, r2)
            r6 = 1
            boolean r0 = r5.getBoolean(r0, r6)
            r4.setEnabled(r0)
            r5.recycle()
            android.content.res.Resources r5 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r4, r1)
            android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
            float r0 = r5.density
            r1 = 1109393408(0x42200000, float:40.0)
            float r0 = r0 * r1
            int r0 = (int) r0
            r4.E = r0
            float r0 = r5.density
            float r0 = r0 * r1
            int r0 = (int) r0
            r4.F = r0
            r4.c()
            androidx.core.view.ViewCompat.setChildrenDrawingOrderEnabled(r4, r6)
            float r5 = r5.density
            r6 = 1115684864(0x42800000, float:64.0)
            float r5 = r5 * r6
            r4.C = r5
            r4.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.uikit.refresh.b.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.u;
        return i3 < 0 ? i2 : i2 == i + (-1) ? i3 : i2 >= i3 ? i2 + 1 : i2;
    }

    private void c() {
        this.t = new com.bytedance.android.live.uikit.refresh.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), -328966, 20.0f);
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this);
        this.w = materialProgressDrawable;
        materialProgressDrawable.b(-328966);
        this.t.setImageDrawable(this.w);
        this.t.setVisibility(8);
        addView(this.t);
    }

    public void setOnRefreshListener(InterfaceC0030b interfaceC0030b) {
        this.e = (InterfaceC0030b) ZeusTransformUtils.wrapperContextForParams(interfaceC0030b, InterfaceC0030b.class, "com.byted.broadcast.lite");
    }

    public void setStartEndRefreshListener(a aVar) {
        this.f = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    private boolean d() {
        return Build.VERSION.SDK_INT < 11;
    }

    public void setRefreshing(boolean z) {
        float f;
        if (z && this.g != z) {
            this.g = z;
            if (!this.G) {
                f = this.C + this.b;
            } else {
                f = this.C;
            }
            a(((int) f) - this.k, true);
            this.D = false;
            a(this.H);
            return;
        }
        a(z, false);
    }

    private void a(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.t.setVisibility(0);
        if (Build.VERSION.SDK_INT >= 11) {
            this.w.setAlpha(NormalGiftView.ALPHA_255);
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.live.uikit.refresh.b.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                b.this.setAnimationProgress(f);
            }
        };
        this.x = animation;
        animation.setDuration(this.j);
        if (animationListener2 != null) {
            this.t.a(animationListener2);
        }
        this.t.clearAnimation();
        this.t.startAnimation(this.x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAnimationProgress(float f) {
        if (d()) {
            setColorViewAlpha((int) (f * 255.0f));
        } else {
            ViewCompat.setScaleX(this.t, f);
            ViewCompat.setScaleY(this.t, f);
        }
    }

    private void a(boolean z, boolean z2) {
        if (this.g != z) {
            this.D = z2;
            g();
            this.g = z;
            if (z) {
                a(this.k, this.H);
            } else {
                b(this.H);
            }
        }
    }

    private void b(Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        Animation animation = new Animation() { // from class: com.bytedance.android.live.uikit.refresh.b.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                b.this.setAnimationProgress(1.0f - f);
            }
        };
        this.y = animation;
        animation.setDuration(150L);
        this.t.a(animationListener2);
        this.t.clearAnimation();
        this.t.startAnimation(this.y);
    }

    private void e() {
        this.z = a(this.w.getAlpha(), 76);
    }

    private void f() {
        this.A = a(this.w.getAlpha(), NormalGiftView.ALPHA_255);
    }

    private Animation a(final int i, final int i2) {
        if (this.p && d()) {
            return null;
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.live.uikit.refresh.b.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                b.this.w.setAlpha((int) (i + ((i2 - r0) * f)));
            }
        };
        animation.setDuration(300L);
        this.t.a(null);
        this.t.clearAnimation();
        this.t.startAnimation(animation);
        return animation;
    }

    public void setProgressBackgroundColor(int i) {
        this.t.setBackgroundColor(i);
        this.w.b(ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite").getColor(i));
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Resources resources = ZeusTransformUtils.getResources(this, "com.byted.broadcast.lite");
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = resources.getColor(iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setColorSchemeColors(int... iArr) {
        g();
        this.w.a(iArr);
    }

    public boolean a() {
        return this.g;
    }

    private void g() {
        if (this.d == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.t)) {
                    this.d = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.i = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.d == null) {
            g();
        }
        View view = this.d;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.t.getMeasuredWidth();
        int measuredHeight2 = this.t.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.k;
        this.t.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.d == null) {
            g();
        }
        View view = this.d;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.t.measure(View.MeasureSpec.makeMeasureSpec(this.E, 1073741824), View.MeasureSpec.makeMeasureSpec(this.F, 1073741824));
        if (!this.G && !this.l) {
            this.l = true;
            int i3 = -this.t.getMeasuredHeight();
            this.b = i3;
            this.k = i3;
        }
        this.u = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.t) {
                this.u = i4;
                return;
            }
        }
    }

    public boolean b() {
        if (Build.VERSION.SDK_INT < 14) {
            if (!ZeusTransformUtils.instanceOf(this.d, AbsListView.class)) {
                return this.d.getScrollY() > 0;
            }
            AbsListView absListView = (AbsListView) ZeusTransformUtils.preCheckCast(this.d, AbsListView.class, "com.byted.broadcast.lite");
            return absListView.getChildCount() > 0 && (absListView.getFirstVisiblePosition() > 0 || absListView.getChildAt(0).getTop() < absListView.getPaddingTop());
        }
        return ViewCompat.canScrollVertically(this.d, -1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        g();
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.q && actionMasked == 0) {
            this.q = false;
        }
        if (!isEnabled() || this.q || b() || this.g) {
            return false;
        }
        if (actionMasked == 0) {
            a(this.b - this.t.getTop(), true);
            int pointerId = MotionEventCompat.getPointerId(motionEvent, 0);
            this.o = pointerId;
            this.n = false;
            float a2 = a(motionEvent, pointerId);
            if (a2 == -1.0f) {
                return false;
            }
            this.m = a2;
        } else {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            a(motionEvent);
                        }
                        return this.n;
                    }
                }
            }
            this.n = false;
            Logger.d(c, "intercept cancel refresh");
            a aVar = this.f;
            if (aVar != null) {
                aVar.b();
            }
            this.o = -1;
            return this.n;
        }
        int i = this.o;
        if (i == -1) {
            Log.e(c, "Got ACTION_MOVE event but don't have an active pointer id.");
            return false;
        }
        float a3 = a(motionEvent, i);
        if (a3 == -1.0f) {
            return false;
        }
        if (a3 - this.m > this.h && !this.n) {
            this.n = true;
            Logger.d(c, "intercept going refresh");
            a aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.a();
            }
            this.w.setAlpha(76);
        }
        return this.n;
    }

    private float a(MotionEvent motionEvent, int i) {
        int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (findPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getY(motionEvent, findPointerIndex);
    }

    private boolean a(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.q && actionMasked == 0) {
            this.q = false;
        }
        if (!isEnabled() || this.q || b()) {
            return false;
        }
        if (actionMasked == 0) {
            this.o = MotionEventCompat.getPointerId(motionEvent, 0);
            this.n = false;
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int findPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.o);
                    if (findPointerIndex < 0) {
                        Log.e(c, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    try {
                        float y = (MotionEventCompat.getY(motionEvent, findPointerIndex) - this.m) * 0.5f;
                        if (this.n) {
                            this.w.a(true);
                            float f = y / this.i;
                            if (f < 0.0f) {
                                return false;
                            }
                            float min = Math.min(1.0f, Math.abs(f));
                            float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                            float abs = Math.abs(y) - this.i;
                            float f2 = this.G ? this.C - this.b : this.C;
                            double max2 = Math.max(0.0f, Math.min(abs, f2 * 2.0f) / f2) / 4.0f;
                            float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
                            int i = this.b + ((int) ((f2 * min) + (f2 * pow * 2.0f)));
                            if (this.t.getVisibility() != 0) {
                                this.t.setVisibility(0);
                            }
                            if (!this.p) {
                                ViewCompat.setScaleX(this.t, 1.0f);
                                ViewCompat.setScaleY(this.t, 1.0f);
                            }
                            float f3 = this.i;
                            if (y < f3) {
                                if (this.p) {
                                    setAnimationProgress(y / f3);
                                }
                                if (this.w.getAlpha() > 76 && !a(this.z)) {
                                    e();
                                }
                                this.w.a(0.0f, Math.min(0.8f, max * 0.8f));
                                this.w.a(Math.min(1.0f, max));
                            } else if (this.w.getAlpha() < 255 && !a(this.A)) {
                                f();
                            }
                            this.w.b((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
                            a(i - this.k, true);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        return true;
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        this.o = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
                    } else if (actionMasked == 6) {
                        a(motionEvent);
                    }
                }
            }
            int i2 = this.o;
            if (i2 == -1) {
                if (actionMasked == 1) {
                    Log.e(c, "Got ACTION_UP event but don't have an active pointer id.");
                }
                return false;
            }
            try {
                float y2 = (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, i2)) - this.m) * 0.5f;
                this.n = false;
                if (y2 > this.i) {
                    a(true, true);
                } else {
                    this.g = false;
                    this.w.a(0.0f, 0.0f);
                    b(this.k, this.p ? null : new Animation.AnimationListener() { // from class: com.bytedance.android.live.uikit.refresh.b.5
                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationStart(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public void onAnimationEnd(Animation animation) {
                            if (b.this.p) {
                                return;
                            }
                            b.a(b.this, (Animation.AnimationListener) null);
                        }
                    });
                    this.w.a(false);
                    Logger.d(c, "on touch cancel refresh");
                    a aVar = this.f;
                    if (aVar != null) {
                        aVar.b();
                    }
                }
                this.o = -1;
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
                return true;
            }
        }
        return true;
    }

    private void a(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.a = i;
        this.I.reset();
        this.I.setDuration(200L);
        this.I.setInterpolator(this.r);
        if (animationListener2 != null) {
            this.t.a(animationListener2);
        }
        this.t.clearAnimation();
        this.t.startAnimation(this.I);
    }

    private void b(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        if (this.p) {
            c(i, animationListener2);
            return;
        }
        this.a = i;
        this.J.reset();
        this.J.setDuration(200L);
        this.J.setInterpolator(this.r);
        if (animationListener2 != null) {
            this.t.a(animationListener2);
        }
        this.t.clearAnimation();
        this.t.startAnimation(this.J);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f) {
        a((this.a + ((int) ((this.b - r0) * f))) - this.t.getTop(), false);
    }

    private void c(int i, Animation.AnimationListener animationListener) {
        Animation.AnimationListener animationListener2 = (Animation.AnimationListener) ZeusTransformUtils.wrapperContextForParams(animationListener, Animation.AnimationListener.class, "com.byted.broadcast.lite");
        this.a = i;
        if (d()) {
            this.v = this.w.getAlpha();
        } else {
            this.v = ViewCompat.getScaleX(this.t);
        }
        Animation animation = new Animation() { // from class: com.bytedance.android.live.uikit.refresh.b.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                b.this.setAnimationProgress(b.this.v + ((-b.this.v) * f));
                b.this.a(f);
            }
        };
        this.B = animation;
        animation.setDuration(150L);
        if (animationListener2 != null) {
            this.t.a(animationListener2);
        }
        this.t.clearAnimation();
        this.t.startAnimation(this.B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, boolean z) {
        this.t.bringToFront();
        this.t.offsetTopAndBottom(i);
        this.k = this.t.getTop();
        if (!z || Build.VERSION.SDK_INT >= 11) {
            return;
        }
        invalidate();
    }

    private void a(MotionEvent motionEvent) {
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.o) {
            this.o = MotionEventCompat.getPointerId(motionEvent, actionIndex == 0 ? 1 : 0);
        }
    }
}
