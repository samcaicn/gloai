package com.bytedance.android.uicomponent.loading;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class CircularProgressView extends View {
    private Paint a;
    private int b;
    private RectF c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private float h;
    private float i;
    private float j;
    private float k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private float r;
    private ValueAnimator s;
    private AnimatorSet t;
    private float u;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CircularProgressView(android.content.Context r3, android.util.AttributeSet r4) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4)
            r3 = 0
            r2.b = r3
            r2.a(r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.uicomponent.loading.CircularProgressView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public void a(AttributeSet attributeSet, int i) {
        b((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        this.a = new Paint(1);
        e();
        this.c = new RectF();
    }

    private void b(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).obtainStyledAttributes((AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), R.styleable.CircularProgressView, i, 0);
        Resources resources = ZeusTransformUtils.getResources(this, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = obtainStyledAttributes.getFloat(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_progress, "styleable", "CircularProgressView_cpv_progress"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_progress, "integer", "cpv_default_progress")));
        this.i = obtainStyledAttributes.getFloat(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_maxProgress, "styleable", "CircularProgressView_cpv_maxProgress"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_max_progress, "integer", "cpv_default_max_progress")));
        this.l = obtainStyledAttributes.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_thickness, "styleable", "CircularProgressView_cpv_thickness"), resources.getDimensionPixelSize(ZeusTransformUtils.mapRes(R.dimen.cpv_default_thickness, "dimen", "cpv_default_thickness")));
        this.d = obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_indeterminate, "styleable", "CircularProgressView_cpv_indeterminate"), resources.getBoolean(ZeusTransformUtils.mapRes(R.bool.cpv_default_is_indeterminate, "bool", "cpv_default_is_indeterminate")));
        this.e = obtainStyledAttributes.getBoolean(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_animAutostart, "styleable", "CircularProgressView_cpv_animAutostart"), resources.getBoolean(ZeusTransformUtils.mapRes(R.bool.cpv_default_anim_autostart, "bool", "cpv_default_anim_autostart")));
        float f = obtainStyledAttributes.getFloat(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_startAngle, "styleable", "CircularProgressView_cpv_startAngle"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_start_angle, "integer", "cpv_default_start_angle")));
        this.u = f;
        this.r = f;
        int identifier = ZeusTransformUtils.getIdentifier(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "colorAccent", "attr", ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPackageName(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (obtainStyledAttributes.hasValue(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_color, "styleable", "CircularProgressView_cpv_color"))) {
            this.m = obtainStyledAttributes.getColor(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_color, "styleable", "CircularProgressView_cpv_color"), resources.getColor(ZeusTransformUtils.mapRes(R.color.uicomponent_cus_cpv_default_color, "color", "uicomponent_cus_cpv_default_color")));
        } else if (identifier != 0) {
            TypedValue typedValue = new TypedValue();
            ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getTheme().resolveAttribute(identifier, typedValue, true);
            this.m = typedValue.data;
        } else if (Build.VERSION.SDK_INT >= 21) {
            TypedArray obtainStyledAttributes2 = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).obtainStyledAttributes(new int[]{android.R.attr.colorAccent});
            this.m = obtainStyledAttributes2.getColor(0, resources.getColor(ZeusTransformUtils.mapRes(R.color.uicomponent_cus_cpv_default_color, "color", "uicomponent_cus_cpv_default_color")));
            obtainStyledAttributes2.recycle();
        } else {
            this.m = resources.getColor(ZeusTransformUtils.mapRes(R.color.uicomponent_cus_cpv_default_color, "color", "uicomponent_cus_cpv_default_color"));
        }
        this.n = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_animDuration, "styleable", "CircularProgressView_cpv_animDuration"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_anim_duration, "integer", "cpv_default_anim_duration")));
        this.o = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_animSwoopDuration, "styleable", "CircularProgressView_cpv_animSwoopDuration"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_anim_swoop_duration, "integer", "cpv_default_anim_swoop_duration")));
        this.p = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_animSyncDuration, "styleable", "CircularProgressView_cpv_animSyncDuration"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_anim_sync_duration, "integer", "cpv_default_anim_sync_duration")));
        this.q = obtainStyledAttributes.getInteger(ZeusTransformUtils.mapRes(R.styleable.CircularProgressView_cpv_animSteps, "styleable", "CircularProgressView_cpv_animSteps"), resources.getInteger(ZeusTransformUtils.mapRes(R.integer.cpv_default_anim_steps, "integer", "cpv_default_anim_steps")));
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int measuredWidth = getMeasuredWidth() - paddingLeft;
        int measuredHeight = getMeasuredHeight() - paddingTop;
        if (measuredWidth >= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        this.b = measuredWidth;
        setMeasuredDimension(paddingLeft + measuredWidth, measuredWidth + paddingTop);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i >= i2) {
            i = i2;
        }
        this.b = i;
        d();
    }

    private void d() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.c;
        int i = this.l;
        int i2 = this.b;
        rectF.set(paddingLeft + i, paddingTop + i, (i2 - paddingLeft) - i, (i2 - paddingTop) - i);
    }

    private void e() {
        this.a.setColor(this.m);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.l);
        this.a.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        isInEditMode();
        float f = (this.h / this.i) * 360.0f;
        if (!this.d) {
            canvas.drawArc(this.c, this.r, f, false, this.a);
        } else {
            canvas.drawArc(this.c, this.r + this.k, this.j, false, this.a);
        }
    }

    public void setIndeterminate(boolean z) {
        if (this.d != z) {
            this.d = z;
            b();
        }
    }

    public int getThickness() {
        return this.l;
    }

    public void setThickness(int i) {
        this.l = i;
        e();
        d();
        invalidate();
    }

    public int getColor() {
        return this.m;
    }

    public void setColor(int i) {
        this.m = i;
        e();
        invalidate();
    }

    public float getMaxProgress() {
        return this.i;
    }

    public void setMaxProgress(float f) {
        this.i = f;
        invalidate();
    }

    public float getProgress() {
        return this.h;
    }

    public void setProgress(float f) {
        this.h = f;
        if (!this.d) {
            Log.d("setProgress", "isIndeterminate:" + this.d);
        }
        invalidate();
    }

    public void a() {
        b();
    }

    public void b() {
        if (!this.g) {
            this.f = true;
            return;
        }
        int i = 0;
        this.f = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.s.cancel();
        }
        AnimatorSet animatorSet = this.t;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.t.cancel();
        }
        if (this.d) {
            this.j = 15.0f;
            this.t = new AnimatorSet();
            AnimatorSet animatorSet2 = null;
            while (i < this.q) {
                AnimatorSet a = a(i);
                AnimatorSet.Builder play = this.t.play(a);
                if (animatorSet2 != null) {
                    play.after(animatorSet2);
                }
                i++;
                animatorSet2 = a;
            }
            this.t.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.uicomponent.loading.CircularProgressView.1
                boolean a = false;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (this.a) {
                        return;
                    }
                    CircularProgressView.this.b();
                }
            });
            this.t.start();
        }
    }

    public void c() {
        this.f = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        AnimatorSet animatorSet = this.t;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.t = null;
        }
    }

    private AnimatorSet a(float f) {
        final float f2 = (((r0 - 1) * 360.0f) / this.q) + 15.0f;
        final float f3 = ((f2 - 15.0f) * f) - 90.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(15.0f, f2);
        ofFloat.setDuration((this.n / this.q) / 2);
        ofFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.uicomponent.loading.CircularProgressView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircularProgressView.this.j = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
                CircularProgressView.this.invalidate();
            }
        });
        int i = this.q;
        float f4 = (0.5f + f) * 720.0f;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat((f * 720.0f) / i, f4 / i);
        ofFloat2.setDuration((this.n / this.q) / 2);
        ofFloat2.setInterpolator(new LinearInterpolator());
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.uicomponent.loading.CircularProgressView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircularProgressView.this.k = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            }
        });
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(f3, (f3 + f2) - 15.0f);
        ofFloat3.setDuration((this.n / this.q) / 2);
        ofFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.uicomponent.loading.CircularProgressView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircularProgressView.this.r = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
                CircularProgressView circularProgressView = CircularProgressView.this;
                circularProgressView.j = (f2 - circularProgressView.r) + f3;
                CircularProgressView.this.invalidate();
            }
        });
        int i2 = this.q;
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f4 / i2, ((f + 1.0f) * 720.0f) / i2);
        ofFloat4.setDuration((this.n / this.q) / 2);
        ofFloat4.setInterpolator(new LinearInterpolator());
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.uicomponent.loading.CircularProgressView.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                CircularProgressView.this.k = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ofFloat).with(ofFloat2);
        animatorSet.play(ofFloat3).with(ofFloat4).after(ofFloat2);
        return animatorSet;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.g = true;
        if (this.e || this.f) {
            a();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.g = false;
        c();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        int visibility = getVisibility();
        super.setVisibility(i);
        if (i != visibility) {
            if (i == 0) {
                b();
            } else if (i == 8 || i == 4) {
                c();
            }
        }
    }
}
