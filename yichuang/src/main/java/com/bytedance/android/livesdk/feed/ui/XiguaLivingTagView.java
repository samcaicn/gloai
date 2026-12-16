package com.bytedance.android.livesdk.feed.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.CycleInterpolator;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class XiguaLivingTagView extends View {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e;
    private AnimatorSet f;
    private Paint g;
    private RectF h;
    private RectF i;
    private RectF j;

    public XiguaLivingTagView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public XiguaLivingTagView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            r2.<init>(r3, r4, r5)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.a = (int) UIUtils.dip2Px(context2, 10.0f);
        this.b = (int) UIUtils.dip2Px(context2, 3.0f);
        this.c = (int) UIUtils.dip2Px(context2, 2.0f);
        this.d = (int) UIUtils.dip2Px(context2, 2.0f);
        this.e = 2;
        this.h = new RectF();
        this.i = new RectF();
        this.j = new RectF();
        Paint paint = new Paint();
        this.g = paint;
        paint.setColor(-1);
        this.g.setAntiAlias(true);
        c();
    }

    private void c() {
        ValueAnimator ofInt = ValueAnimator.ofInt(this.b, this.a);
        ofInt.setInterpolator(new CycleInterpolator(0.5f));
        ofInt.setDuration(400L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                XiguaLivingTagView xiguaLivingTagView = XiguaLivingTagView.this;
                xiguaLivingTagView.a(xiguaLivingTagView.h, intValue);
            }
        });
        ValueAnimator ofInt2 = ValueAnimator.ofInt(this.b, this.a);
        ofInt2.setInterpolator(new CycleInterpolator(0.5f));
        ofInt2.setDuration(400L);
        ofInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                XiguaLivingTagView xiguaLivingTagView = XiguaLivingTagView.this;
                xiguaLivingTagView.a(xiguaLivingTagView.i, intValue);
            }
        });
        ValueAnimator ofInt3 = ValueAnimator.ofInt(this.b, this.a);
        ofInt3.setInterpolator(new CycleInterpolator(0.5f));
        ofInt3.setDuration(400L);
        ofInt3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int intValue = ((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
                XiguaLivingTagView xiguaLivingTagView = XiguaLivingTagView.this;
                xiguaLivingTagView.a(xiguaLivingTagView.j, intValue);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f = animatorSet;
        animatorSet.play(ofInt).after(220L);
        this.f.play(ofInt2).after(150L);
        this.f.play(ofInt3).after(0L);
        this.f.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.feed.ui.XiguaLivingTagView.4
            private boolean b;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                this.b = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.b = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (this.b) {
                    return;
                }
                animator.start();
            }
        });
    }

    public void a() {
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void b() {
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = (this.c * 3) + (this.d * 2);
        int size2 = View.MeasureSpec.getSize(i2);
        int i4 = this.a;
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            if (size <= i3) {
                size = i3;
            }
            i3 = size;
        }
        if (View.MeasureSpec.getMode(i2) != Integer.MIN_VALUE) {
            if (size2 <= i4) {
                size2 = i4;
            }
            i4 = size2;
        }
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int right = ((getRight() - getLeft()) - ((this.c * 3) + (this.d * 2))) >> 1;
        if (right < 0) {
            right = 0;
        }
        canvas.save();
        canvas.translate(right, 0.0f);
        a(canvas, this.h, this.g);
        canvas.restore();
        canvas.save();
        canvas.translate(this.c + this.d + right, 0.0f);
        a(canvas, this.i, this.g);
        canvas.restore();
        canvas.save();
        canvas.translate(right + ((this.c + this.d) * 2), 0.0f);
        a(canvas, this.j, this.g);
        canvas.restore();
    }

    private void a(Canvas canvas, RectF rectF, Paint paint) {
        int bottom = (getBottom() - getTop()) >> 1;
        int i = ((int) (rectF.bottom - rectF.top)) >> 1;
        rectF.set(rectF.left, bottom - i, rectF.right, bottom + i);
        int i2 = this.e;
        canvas.drawRoundRect(rectF, i2, i2, paint);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(RectF rectF, int i) {
        rectF.set(0.0f, 0.0f, this.c, i);
        invalidate();
    }
}
