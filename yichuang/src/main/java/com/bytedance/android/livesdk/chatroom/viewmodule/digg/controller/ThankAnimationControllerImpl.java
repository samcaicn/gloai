package com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.barrage.ThankAnimationController;
import com.bytedance.android.livesdk.chatroom.service.BarrageInternalService;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: ThankAnimationControllerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0017J\b\u0010\u0016\u001a\u00020\u0012H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl;", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/ThankAnimationController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/ThankAnimationController$Initializer;)V", "animatorSet", "Landroid/animation/AnimatorSet;", "container", "Landroid/widget/FrameLayout;", "contentView", "Landroid/view/View;", "running", "", "getRunning", "()Z", "thankTextView", "Landroid/widget/TextView;", "animateThankText", "", "init", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "load", "unload", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ThankAnimationControllerImpl extends ThankAnimationController {

    @Deprecated
    public static final a a = new a(null);
    private static final int f = an.a(36.0f);
    private static final int g = an.a(2.0f);
    private FrameLayout b;
    private View c;
    private TextView d;
    private AnimatorSet e;

    public static final /* synthetic */ FrameLayout a(ThankAnimationControllerImpl thankAnimationControllerImpl) {
        FrameLayout frameLayout = thankAnimationControllerImpl.b;
        if (frameLayout == null) {
            l.c("container");
        }
        return frameLayout;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ThankAnimationControllerImpl(com.bytedance.android.livesdk.barrage.ThankAnimationController.a r3) {
        /*
            r2 = this;
            java.lang.Class<com.bytedance.android.livesdk.barrage.h$a> r0 = com.bytedance.android.livesdk.barrage.ThankAnimationController.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.bytedance.android.livesdk.barrage.h$a r3 = (com.bytedance.android.livesdk.barrage.ThankAnimationController.a) r3
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.ThankAnimationControllerImpl.<init>(com.bytedance.android.livesdk.barrage.h$a):void");
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        int i;
        String str;
        l.d(aVar, "dataCenter");
        boolean c2 = com.bytedance.android.live.core.utils.l.a(aVar).c();
        FrameLayout a2 = getA().a();
        a2.setVisibility(8);
        ViewParent parent = a2.getParent();
        if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
            parent = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            viewGroup.bringToFront();
        }
        a2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_digg_thank_text, "drawable", "ttlive_bg_digg_thank_text"));
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setTextSize(12.0f);
        if (c2) {
            i = R.string.ttlive_digg_thanks_for_digging_short;
            str = "ttlive_digg_thanks_for_digging_short";
        } else {
            i = R.string.ttlive_digg_thanks_for_digging;
            str = "ttlive_digg_thanks_for_digging";
        }
        textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        textView.setTextColor(-1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity(8388613);
        textView.setEllipsize((TextUtils.TruncateAt) ZeusTransformUtils.preCheckCast((Object) null, TextUtils.TruncateAt.class, "com.byted.broadcast.lite"));
        View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 19;
        layoutParams.leftMargin = g;
        a2.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.d = textView;
        this.b = a2;
        this.c = getA().b();
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void b() {
        BarrageInternalService.a.a((ThankAnimationControllerImpl) ZeusTransformUtils.preCheckCast(this, ThankAnimationControllerImpl.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void c() {
        BarrageInternalService.a.a((ThankAnimationControllerImpl) ZeusTransformUtils.preCheckCast((Object) null, ThankAnimationControllerImpl.class, "com.byted.broadcast.lite"));
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.e = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            l.c("container");
        }
        frameLayout.setScaleX(1.0f);
        frameLayout.setScaleY(1.0f);
        frameLayout.setVisibility(8);
        frameLayout.getLayoutParams().width = f;
    }

    public final boolean e() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            return animatorSet.isRunning();
        }
        return false;
    }

    public final void f() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet == null || !animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            Animator[] animatorArr = new Animator[4];
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(250L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorArr[0] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite");
            int[] iArr = new int[2];
            int i = f;
            iArr[0] = i;
            View view = this.c;
            if (view == null) {
                l.c("contentView");
            }
            iArr[1] = view.getWidth();
            ValueAnimator ofInt = ValueAnimator.ofInt(iArr);
            ofInt.setDuration(1200L);
            ofInt.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofInt.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new d(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr[1] = (Animator) ZeusTransformUtils.preCheckCast(ofInt, Animator.class, "com.byted.broadcast.lite");
            int[] iArr2 = new int[2];
            View view2 = this.c;
            if (view2 == null) {
                l.c("contentView");
            }
            iArr2[0] = view2.getWidth();
            iArr2[1] = i;
            ValueAnimator ofInt2 = ValueAnimator.ofInt(iArr2);
            ofInt2.setDuration(1000L);
            ofInt2.setStartDelay(2000L);
            ofInt2.setInterpolator((TimeInterpolator) ZeusTransformUtils.preCheckCast(PathInterpolatorCompat.create(0.32f, 0.94f, 0.6f, 1.0f), TimeInterpolator.class, "com.byted.broadcast.lite"));
            ofInt2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new e(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorArr[2] = (Animator) ZeusTransformUtils.preCheckCast(ofInt2, Animator.class, "com.byted.broadcast.lite");
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat2.setDuration(150L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new f(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new g(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorArr[3] = (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite");
            animatorSet2.playSequentially(animatorArr);
            animatorSet2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new h(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet2.start();
            this.e = animatorSet2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Number) ZeusTransformUtils.preCheckCast((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite"), Number.class, "com.byted.broadcast.lite")).floatValue();
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setScaleX(floatValue);
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setScaleY(floatValue);
        }
    }

    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$2"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).getLayoutParams();
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams.width = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$4"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            ViewGroup.LayoutParams layoutParams = ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).getLayoutParams();
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Int");
            }
            layoutParams.width = ((Integer) ZeusTransformUtils.preCheckCast(animatedValue, Integer.class, "com.byted.broadcast.lite")).intValue();
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$4$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$5"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            l.b(valueAnimator, "it");
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
            float floatValue = ((Number) ZeusTransformUtils.preCheckCast((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite"), Number.class, "com.byted.broadcast.lite")).floatValue();
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setScaleX(floatValue);
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setScaleY(floatValue);
        }
    }

    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$4$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$$special$$inlined$apply$lambda$6"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g extends AnimatorListenerAdapter {
        g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ThankAnimationControllerImpl.a(ThankAnimationControllerImpl.this).setVisibility(8);
        }
    }

    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$animateThankText$1$5", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h extends AnimatorListenerAdapter {
        h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ThankAnimationControllerImpl.this.e = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ThankAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/ThankAnimationControllerImpl$Companion;", "", "()V", "CONTAINER_WIDTH", "", "HIDE_DELAY", "", "HIDE_SCALE_DURATION", "HIDE_WIDTH_CHANGE_DURATION", "SHOW_SCALE_DURATION", "SHOW_WIDTH_CHANGE_DURATION", "TEXT_MARGIN_LEFT", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
