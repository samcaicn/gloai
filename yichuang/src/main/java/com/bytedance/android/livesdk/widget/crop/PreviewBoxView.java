package com.bytedance.android.livesdk.widget.crop;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PreviewBoxView extends View {
    private static final int a = Color.parseColor("#d9161823");
    private Paint b;
    private boolean c;
    private ValueAnimator d;
    private int e;
    private int f;
    private float g;
    private RectF h;
    private float i;
    private a j;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a();

        void a(float f);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PreviewBoxView(android.content.Context r3, android.util.AttributeSet r4) {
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
            r4 = 0
            r2.c = r4
            r2.f = r4
            r4 = 1058013184(0x3f100000, float:0.5625)
            r2.g = r4
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.crop.PreviewBoxView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        this.e = (int) UIUtils.dip2Px(context2, 16.0f);
        this.i = 0.5f;
        setAlpha(0.5f);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a(i, i2);
    }

    private void a(float f, float f2) {
        int i;
        int i2;
        int i3;
        int i4;
        float f3 = f2 / f;
        float f4 = this.g;
        if (f3 > f4) {
            i = this.e;
            i2 = ((int) f) - (i * 2);
            i3 = (int) (i2 * f4);
            i4 = (int) ((f2 - i3) / 2.0f);
        } else {
            int i5 = this.e;
            int i6 = ((int) f2) - (i5 * 2);
            int i7 = (int) (i6 / f4);
            i = (int) ((f - i7) / 2.0f);
            i2 = i7;
            i3 = i6;
            i4 = i5;
        }
        this.h = new RectF(i, i4, i + i2, i4 + i3);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.h == null) {
            return;
        }
        canvas.save();
        this.b.setXfermode(null);
        canvas.drawColor(a);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.f == 1) {
            canvas.drawOval(this.h, this.b);
        } else {
            canvas.drawRect(this.h, this.b);
        }
        canvas.restore();
    }

    public void a() {
        if (Math.abs(this.i - 0.85f) < Float.MIN_NORMAL || this.c) {
            return;
        }
        this.c = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.5f, 0.85f);
        this.d = ofFloat;
        ofFloat.setEvaluator(new FloatEvaluator());
        this.d.setDuration(300L);
        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.widget.crop.PreviewBoxView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                PreviewBoxView.this.i = ((Float) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
                PreviewBoxView previewBoxView = PreviewBoxView.this;
                previewBoxView.setAlpha(previewBoxView.i);
                if (PreviewBoxView.this.j != null) {
                    PreviewBoxView.this.j.a(valueAnimator.getAnimatedFraction());
                }
            }
        });
        this.d.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.widget.crop.PreviewBoxView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PreviewBoxView.this.i = 0.85f;
                PreviewBoxView.this.c = false;
            }
        });
        this.d.setStartDelay(300L);
        this.d.start();
    }

    public void b() {
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.d.cancel();
        }
        if (Math.abs(this.i - 0.5f) < Float.MIN_NORMAL) {
            return;
        }
        this.i = 0.5f;
        setAlpha(0.5f);
        a aVar = this.j;
        if (aVar != null) {
            aVar.a();
        }
    }

    public Rect getVisibleRect() {
        Rect rect = new Rect();
        rect.set((int) this.h.left, (int) this.h.top, (int) this.h.right, (int) this.h.bottom);
        return rect;
    }

    public PreviewBoxView a(int i) {
        this.f = i;
        return this;
    }

    public PreviewBoxView a(float f) {
        this.g = f;
        return this;
    }

    public PreviewBoxView b(int i) {
        this.e = i;
        return this;
    }
}
