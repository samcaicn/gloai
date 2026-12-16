package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: RoundScaleView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\t\u001a\u00020 J\b\u0010!\u001a\u00020\u0007H\u0002J\u0006\u0010\"\u001a\u00020 J\u0012\u0010#\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\u000e\u0010&\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u0007J#\u0010'\u001a\u00020 2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010(R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/RoundScaleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "active", "", "activeIcon", "Landroid/graphics/Bitmap;", "getActiveIcon", "()Landroid/graphics/Bitmap;", "setActiveIcon", "(Landroid/graphics/Bitmap;)V", "bgColorEnd", "bgColorStart", "center", "", "fraction", "inactiveIcon", "getInactiveIcon", "setInactiveIcon", "paint", "Landroid/graphics/Paint;", "radius", "scaleAnim", "Landroid/animation/ValueAnimator;", "widthEnd", "widthStart", "", "evaluateColor", "inactive", "onDraw", "canvas", "Landroid/graphics/Canvas;", "setBackgroundEndColor", "setIcon", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RoundScaleView extends View {
    private boolean a;
    private Bitmap b;
    private Bitmap c;
    private int d;
    private int e;
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private Paint k;
    private ValueAnimator l;

    public RoundScaleView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ RoundScaleView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RoundScaleView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            android.util.AttributeSet r6 = (android.util.AttributeSet) r6
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5, r6, r7)
            int r5 = com.byted.broadcast.lite.R.color.ttlive_color_0D_161823
            java.lang.String r6 = "color"
            java.lang.String r7 = "ttlive_color_0D_161823"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r7)
            int r5 = com.bytedance.android.live.core.utils.an.b(r5)
            r4.d = r5
            int r5 = com.byted.broadcast.lite.R.color.ttlive_color_FF_FE3824
            java.lang.String r7 = "ttlive_color_FF_FE3824"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r6, r7)
            int r5 = com.bytedance.android.live.core.utils.an.b(r5)
            r4.e = r5
            r5 = 1114636288(0x42700000, float:60.0)
            r4.f = r5
            r5 = 1117782016(0x42a00000, float:80.0)
            r4.g = r5
            int r5 = com.bytedance.android.live.core.utils.an.a(r5)
            float r5 = (float) r5
            r6 = 2
            float r7 = (float) r6
            float r5 = r5 / r7
            r4.h = r5
            float r5 = r4.f
            int r5 = com.bytedance.android.live.core.utils.an.a(r5)
            float r5 = (float) r5
            float r5 = r5 / r7
            r4.i = r5
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r0 = 1
            r5.setAntiAlias(r0)
            r5.setFilterBitmap(r0)
            r4.k = r5
            android.animation.ValueAnimator r5 = new android.animation.ValueAnimator
            r5.<init>()
            r2 = 200(0xc8, double:9.9E-322)
            r5.setDuration(r2)
            float r2 = r4.f
            int r2 = com.bytedance.android.live.core.utils.an.a(r2)
            float r2 = (float) r2
            float r2 = r2 / r7
            float r3 = r4.g
            int r3 = com.bytedance.android.live.core.utils.an.a(r3)
            float r3 = (float) r3
            float r3 = r3 / r7
            float[] r6 = new float[r6]
            r7 = 0
            r6[r7] = r2
            r6[r0] = r3
            r5.setFloatValues(r6)
            com.bytedance.android.livesdk.interactivity.comment.audio.RoundScaleView$a r6 = new com.bytedance.android.livesdk.interactivity.comment.audio.RoundScaleView$a
            r6.<init>()
            java.lang.Class<android.animation.ValueAnimator$AnimatorUpdateListener> r7 = android.animation.ValueAnimator.AnimatorUpdateListener.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            android.animation.ValueAnimator$AnimatorUpdateListener r6 = (android.animation.ValueAnimator.AnimatorUpdateListener) r6
            r5.addUpdateListener(r6)
            r4.l = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.RoundScaleView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* renamed from: getActiveIcon, reason: from getter */
    public final Bitmap getB() {
        return this.b;
    }

    public final void setActiveIcon(Bitmap bitmap) {
        this.b = bitmap;
    }

    /* renamed from: getInactiveIcon, reason: from getter */
    public final Bitmap getC() {
        return this.c;
    }

    public final void setInactiveIcon(Bitmap bitmap) {
        this.c = bitmap;
    }

    /* compiled from: RoundScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/interactivity/comment/audio/RoundScaleView$scaleAnim$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            RoundScaleView roundScaleView = RoundScaleView.this;
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue != null) {
                roundScaleView.i = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                RoundScaleView.this.j = valueAnimator.getAnimatedFraction();
                RoundScaleView.this.invalidate();
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Float");
        }
    }

    public final void a(Integer num, Integer num2) {
        if (num != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num, Number.class, "com.byted.broadcast.lite")).intValue();
            this.b = an.f(num.intValue());
        }
        if (num2 != null) {
            ((Number) ZeusTransformUtils.preCheckCast(num2, Number.class, "com.byted.broadcast.lite")).intValue();
            this.c = an.f(num2.intValue());
        }
        invalidate();
    }

    public final void setBackgroundEndColor(int bgColorEnd) {
        this.e = bgColorEnd;
        invalidate();
    }

    public final void a() {
        this.a = true;
        this.l.start();
    }

    public final void b() {
        this.a = false;
        this.l.reverse();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas != null) {
            this.k.setColor(c());
            float f = this.h;
            canvas.drawCircle(f, f, this.i, this.k);
            Bitmap bitmap = this.a ? this.b : this.c;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, this.h - (bitmap.getWidth() / 2), this.h - (bitmap.getHeight() / 2), (Paint) null);
            }
        }
    }

    private final int c() {
        int i = this.d;
        float f = ((i >> 24) & NormalGiftView.ALPHA_255) / 255.0f;
        float f2 = ((i >> 16) & NormalGiftView.ALPHA_255) / 255.0f;
        float f3 = ((i >> 8) & NormalGiftView.ALPHA_255) / 255.0f;
        int i2 = this.e;
        float f4 = ((i2 >> 24) & NormalGiftView.ALPHA_255) / 255.0f;
        float f5 = ((i2 >> 16) & NormalGiftView.ALPHA_255) / 255.0f;
        float f6 = ((i2 >> 8) & NormalGiftView.ALPHA_255) / 255.0f;
        float pow = (float) Math.pow(f2, 2.2d);
        float pow2 = (float) Math.pow(f3, 2.2d);
        float pow3 = (float) Math.pow((i & NormalGiftView.ALPHA_255) / 255.0f, 2.2d);
        float pow4 = (float) Math.pow(f5, 2.2d);
        float pow5 = (float) Math.pow(f6, 2.2d);
        float pow6 = (float) Math.pow((i2 & NormalGiftView.ALPHA_255) / 255.0f, 2.2d);
        float f7 = this.j;
        float pow7 = ((float) Math.pow(pow + ((pow4 - pow) * f7), 0.45454545454545453d)) * 255.0f;
        float pow8 = ((float) Math.pow(pow2 + ((pow5 - pow2) * f7), 0.45454545454545453d)) * 255.0f;
        return kotlin.b.a.a(((float) Math.pow(pow3 + (f7 * (pow6 - pow3)), 0.45454545454545453d)) * 255.0f) | (kotlin.b.a.a((f + ((f4 - f) * f7)) * 255.0f) << 24) | (kotlin.b.a.a(pow7) << 16) | (kotlin.b.a.a(pow8) << 8);
    }
}
