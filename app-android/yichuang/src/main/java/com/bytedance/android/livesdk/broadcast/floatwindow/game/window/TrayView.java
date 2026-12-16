package com.bytedance.android.livesdk.broadcast.floatwindow.game.window;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.u;

/* compiled from: LiveGameTrayView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ(\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002J\u000e\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\nJ\u000e\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\nR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u000e\u0010\u0019\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/livesdk/broadcast/floatwindow/game/window/TrayView;", "Lcom/bytedance/android/livesdk/floatwindow/LiveFloatView;", "activity", "Landroid/app/Activity;", "contentView", "Landroid/view/View;", "(Landroid/app/Activity;Landroid/view/View;)V", "animatorSet", "Landroid/animation/Animator;", "height", "", "isAnimating", "", "isSlidingIn", "Ljava/lang/Boolean;", "offsetX", "offsetY", "padding", "getPadding", "()I", "setPadding", "(I)V", "safeInsetTop", "snappedEdgeOffset", "getSnappedEdgeOffset", "width", "slideIn", "", "slideOut", "translateView", "tray", "Lcom/bytedance/android/livesdk/floatwindow/AbsFloatView;", "startX", "endX", "updatePadding", "iconSize", "updateSafeInsetTop", "top", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class TrayView extends com.bytedance.android.livesdk.floatwindow.e {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private int e;
    private int f;
    private Animator g;
    private boolean h;
    private Boolean i;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TrayView(android.app.Activity r3, android.view.View r4) {
        /*
            r2 = this;
            java.lang.Class<android.app.Activity> r0 = android.app.Activity.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.app.Activity r3 = (android.app.Activity) r3
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "contentView"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3)
            r3 = 1109393408(0x42200000, float:40.0)
            int r3 = com.bytedance.android.live.core.utils.an.a(r3)
            r2.a = r3
            r2.b = r3
            int r0 = -r3
            r2.c = r0
            r2.d = r3
            r1 = 2
            int r1 = com.bytedance.android.live.core.utils.ay.b(r1)
            r2.f = r1
            r2.a(r4)
            r2.b(r3, r3)
            r4 = 8388659(0x800033, float:1.1755015E-38)
            r2.a(r4, r0, r3)
            r2.j()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.TrayView.<init>(android.app.Activity, android.view.View):void");
    }

    /* renamed from: a, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final int b() {
        return -this.e;
    }

    public final void a(int i) {
        int i2 = this.b;
        if (1 <= i && i2 > i) {
            this.f = (i2 - i) / 2;
        }
    }

    public final void b(int i) {
        if (i > 0) {
            c(f() - i);
        } else {
            c(f() + this.e);
        }
        this.e = i;
    }

    public final void c() {
        if (f() >= (-this.a) - this.e) {
            Logger.d("TrayView", "slideOut, current x = " + f());
            a((com.bytedance.android.livesdk.floatwindow.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.floatwindow.a.class, "com.byted.broadcast.lite"), f(), (-this.a) - this.e, false);
            return;
        }
        Logger.d("TrayView", "slideOut failed, current x = " + f() + ", -width - safeInsetTop = " + ((-this.a) - this.e));
    }

    public final void d() {
        if (f() < 0 - this.e) {
            Logger.d("TrayView", "slideIn, current x = " + f());
            a((com.bytedance.android.livesdk.floatwindow.a) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.livesdk.floatwindow.a.class, "com.byted.broadcast.lite"), f(), 0 - this.e, true);
            return;
        }
        Logger.d("TrayView", "slideIn failed, current x = " + f() + ", ORIGIN_X - safeInsetTop = " + (0 - this.e));
    }

    private final void a(com.bytedance.android.livesdk.floatwindow.a aVar, int i, int i2, boolean z) {
        if (this.h) {
            if (kotlin.jvm.internal.l.a(this.i, Boolean.valueOf(z))) {
                Logger.d("TrayView", "Same isSlidingIn = " + z + ", returning...");
                return;
            }
            Animator animator = this.g;
            if (animator != null) {
                animator.cancel();
            }
            Logger.d("TrayView", "isSlidingIn changed, animator are canceled.");
        }
        this.i = Boolean.valueOf(z);
        Logger.d("TrayView", "New isSlidingIn = " + z + ", animator are created.");
        ValueAnimator ofInt = ObjectAnimator.ofInt(i, i2);
        kotlin.jvm.internal.l.b(ofInt, "translateAnimator");
        ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new AccelerateDecelerateInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(aVar), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        ofInt.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        ValueAnimator ofFloat = z ? ObjectAnimator.ofFloat(0.0f, 1.0f) : ObjectAnimator.ofFloat(1.0f, 0.0f);
        kotlin.jvm.internal.l.b(ofFloat, "alphaAnimator");
        ofFloat.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), TimeInterpolator.class, "com.byted.broadcast.lite"));
        ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(aVar), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"));
        animatorSet.start();
        this.g = (Animator) ZeusTransformUtils.preCheckCast(animatorSet, Animator.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameTrayView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "valueAnimator", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ com.bytedance.android.livesdk.floatwindow.a a;

        a(com.bytedance.android.livesdk.floatwindow.a aVar) {
            this.a = aVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "valueAnimator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            this.a.c(((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue());
        }
    }

    /* compiled from: LiveGameTrayView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/broadcast/floatwindow/game/window/TrayView$translateView$2", "Landroid/animation/Animator$AnimatorListener;", "onAnimationCancel", "", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.m$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
        }

        b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            TrayView.this.h = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.d(animation, "animation");
            TrayView.this.h = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveGameTrayView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "valueAnimator", "Landroid/animation/ValueAnimator;", "onAnimationUpdate"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.broadcast.floatwindow.game.window.m$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ com.bytedance.android.livesdk.floatwindow.a a;

        c(com.bytedance.android.livesdk.floatwindow.a aVar) {
            this.a = aVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            kotlin.jvm.internal.l.d(valueAnimator, "valueAnimator");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
            View e = this.a.e();
            kotlin.jvm.internal.l.b(e, "tray.contentView");
            e.setAlpha(floatValue);
        }
    }
}
