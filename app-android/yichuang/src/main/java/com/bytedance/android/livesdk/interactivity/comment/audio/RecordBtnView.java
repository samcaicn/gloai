package com.bytedance.android.livesdk.interactivity.comment.audio;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.NormalGiftView;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.u;

/* compiled from: RecordBtnView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\u0012\u0010\u0018\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0006\u0010\u001b\u001a\u00020\u0016J\f\u0010\u001c\u001a\u00020\n*\u00020\nH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/RecordBtnView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "activeIcon", "Landroid/graphics/drawable/Drawable;", "bgAnimator", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "bgRadius", "iconAlpha", "iconAnimator", "inactiveIcon", "paint", "Landroid/graphics/Paint;", "state", "active", "", "inactive", "onDraw", "canvas", "Landroid/graphics/Canvas;", "reset", "setIconBounds", "Companion", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RecordBtnView extends View {
    public static final c a = new c(null);
    private int b;
    private final Paint c;
    private int d;
    private final ValueAnimator e;
    private Drawable f;
    private Drawable g;
    private int h;
    private final ValueAnimator i;

    public RecordBtnView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    public /* synthetic */ RecordBtnView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* compiled from: RecordBtnView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/livesdk/interactivity/comment/audio/RecordBtnView$Companion;", "", "()V", "ACTIVE_STATE", "", "INACTIVE_STATE", "INIT_STATE", "interactivity-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(g gVar) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RecordBtnView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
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
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            android.graphics.Paint$Style r6 = android.graphics.Paint.Style.FILL
            r5.setStyle(r6)
            int r6 = com.byted.broadcast.lite.R.color.ttlive_record_btn_bg_color
            java.lang.String r7 = "color"
            java.lang.String r0 = "ttlive_record_btn_bg_color"
            int r6 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r6, r7, r0)
            int r6 = com.bytedance.android.live.core.utils.an.b(r6)
            r5.setColor(r6)
            r4.c = r5
            r5 = 1112801280(0x42540000, float:53.0)
            int r6 = com.bytedance.android.live.core.utils.an.a(r5)
            r4.d = r6
            r6 = 2
            int[] r7 = new int[r6]
            int r5 = com.bytedance.android.live.core.utils.an.a(r5)
            r0 = 0
            r7[r0] = r5
            r5 = 1115684864(0x42800000, float:64.0)
            int r5 = com.bytedance.android.live.core.utils.an.a(r5)
            r0 = 1
            r7[r0] = r5
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r7)
            r2 = 500(0x1f4, double:2.47E-321)
            r5.setDuration(r2)
            r7 = -1
            r5.setRepeatCount(r7)
            r5.setRepeatMode(r6)
            android.view.animation.LinearInterpolator r7 = new android.view.animation.LinearInterpolator
            r7.<init>()
            java.lang.Class<android.animation.TimeInterpolator> r0 = android.animation.TimeInterpolator.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.animation.TimeInterpolator r7 = (android.animation.TimeInterpolator) r7
            r5.setInterpolator(r7)
            com.bytedance.android.livesdk.interactivity.comment.audio.RecordBtnView$a r7 = new com.bytedance.android.livesdk.interactivity.comment.audio.RecordBtnView$a
            r7.<init>(r5, r4)
            java.lang.Class<android.animation.ValueAnimator$AnimatorUpdateListener> r0 = android.animation.ValueAnimator.AnimatorUpdateListener.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r7, r0, r1)
            android.animation.ValueAnimator$AnimatorUpdateListener r7 = (android.animation.ValueAnimator.AnimatorUpdateListener) r7
            r5.addUpdateListener(r7)
            r4.e = r5
            int r5 = com.byted.broadcast.lite.R.drawable.ttlive_ic_record_active
            java.lang.String r7 = "drawable"
            java.lang.String r0 = "ttlive_ic_record_active"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r7, r0)
            android.graphics.drawable.Drawable r5 = com.bytedance.android.live.core.utils.an.c(r5)
            r0 = 0
            if (r5 == 0) goto L9b
            android.graphics.drawable.Drawable r5 = r4.a(r5)
            goto L9c
        L9b:
            r5 = r0
        L9c:
            r4.f = r5
            int r5 = com.byted.broadcast.lite.R.drawable.ttlive_ic_record_inactive
            java.lang.String r2 = "ttlive_ic_record_inactive"
            int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r7, r2)
            android.graphics.drawable.Drawable r5 = com.bytedance.android.live.core.utils.an.c(r5)
            if (r5 == 0) goto Lb0
            android.graphics.drawable.Drawable r0 = r4.a(r5)
        Lb0:
            r4.g = r0
            r5 = 255(0xff, float:3.57E-43)
            r4.h = r5
            int[] r5 = new int[r6]
            r5 = {x00d8: FILL_ARRAY_DATA , data: [0, 255} // fill-array
            android.animation.ValueAnimator r5 = android.animation.ValueAnimator.ofInt(r5)
            r6 = 200(0xc8, double:9.9E-322)
            r5.setDuration(r6)
            com.bytedance.android.livesdk.interactivity.comment.audio.RecordBtnView$b r6 = new com.bytedance.android.livesdk.interactivity.comment.audio.RecordBtnView$b
            r6.<init>(r5, r4)
            java.lang.Class<android.animation.ValueAnimator$AnimatorUpdateListener> r7 = android.animation.ValueAnimator.AnimatorUpdateListener.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r1)
            android.animation.ValueAnimator$AnimatorUpdateListener r6 = (android.animation.ValueAnimator.AnimatorUpdateListener) r6
            r5.addUpdateListener(r6)
            r4.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.audio.RecordBtnView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    /* compiled from: RecordBtnView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/interactivity/comment/audio/RecordBtnView$bgAnimator$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ValueAnimator a;
        final /* synthetic */ RecordBtnView b;

        a(ValueAnimator valueAnimator, RecordBtnView recordBtnView) {
            this.a = valueAnimator;
            this.b = recordBtnView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            RecordBtnView recordBtnView = this.b;
            Object animatedValue = this.a.getAnimatedValue();
            if (animatedValue != null) {
                recordBtnView.d = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                this.b.invalidate();
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    /* compiled from: RecordBtnView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/interactivity/comment/audio/RecordBtnView$iconAnimator$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ ValueAnimator a;
        final /* synthetic */ RecordBtnView b;

        b(ValueAnimator valueAnimator, RecordBtnView recordBtnView) {
            this.a = valueAnimator;
            this.b = recordBtnView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            RecordBtnView recordBtnView = this.b;
            Object animatedValue = this.a.getAnimatedValue();
            if (animatedValue != null) {
                recordBtnView.h = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
                this.b.invalidate();
                return;
            }
            throw new u("null cannot be cast to non-null type kotlin.Int");
        }
    }

    public final void a() {
        int i = this.b;
        this.b = 1;
        this.e.start();
        if (i == 2) {
            this.i.start();
        }
    }

    public final void b() {
        this.b = 2;
        this.e.cancel();
        this.i.reverse();
    }

    public final void c() {
        this.b = 0;
        this.i.cancel();
        this.h = NormalGiftView.ALPHA_255;
        this.e.cancel();
        this.d = an.a(53.0f);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        super.onDraw(canvas);
        if (canvas != null) {
            float width = canvas.getWidth() / 2;
            if (this.b != 2) {
                canvas.drawCircle(width, width, this.d, this.c);
            }
            int i = this.h;
            if (i > 0 && (drawable2 = this.f) != null) {
                drawable2.setAlpha(i);
                drawable2.draw(canvas);
            }
            int i2 = this.h;
            if (i2 >= 255 || (drawable = this.g) == null) {
                return;
            }
            drawable.setAlpha(NormalGiftView.ALPHA_255 - i2);
            drawable.draw(canvas);
        }
    }

    private final Drawable a(Drawable drawable) {
        int a2 = an.a(14.0f);
        int a3 = an.a(100.0f) + a2;
        drawable.setBounds(a2, a2, a3, a3);
        return drawable;
    }
}
