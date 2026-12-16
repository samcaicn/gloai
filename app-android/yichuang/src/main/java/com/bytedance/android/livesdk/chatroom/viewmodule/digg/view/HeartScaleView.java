package com.bytedance.android.livesdk.chatroom.viewmodule.digg.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: HeartScaleView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 32\u00020\u0001:\u00013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010(\u001a\u00020)J\u0006\u0010*\u001a\u00020)J\u0006\u0010+\u001a\u00020)J\u0006\u0010,\u001a\u00020)J\u000e\u0010-\u001a\u00020)2\u0006\u0010.\u001a\u00020$J\u0006\u0010/\u001a\u00020)J\u0010\u00100\u001a\u00020)2\u0006\u00101\u001a\u000202H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0014\u0010\u0010R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001e\u0010\u001bR\u001b\u0010 \u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0012\u001a\u0004\b!\u0010\u0010R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010%\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0012\u001a\u0004\b&\u0010\u0010¨\u00064"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "currentRotation", "", "currentScale", "heartBitmap", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "heartRectF", "Landroid/graphics/RectF;", "hideLargeAnimatorSet", "Landroid/animation/AnimatorSet;", "getHideLargeAnimatorSet", "()Landroid/animation/AnimatorSet;", "hideLargeAnimatorSet$delegate", "Lkotlin/Lazy;", "hideNormalAnimatorSet", "getHideNormalAnimatorSet", "hideNormalAnimatorSet$delegate", "paint", "Landroid/graphics/Paint;", "shakeInfiniteAnimator", "Landroid/animation/ValueAnimator;", "getShakeInfiniteAnimator", "()Landroid/animation/ValueAnimator;", "shakeInfiniteAnimator$delegate", "shakeOnceAnimator", "getShakeOnceAnimator", "shakeOnceAnimator$delegate", "showAnimatorSet", "getShowAnimatorSet", "showAnimatorSet$delegate", "tapCount", "", "turnLargeAnimatorSet", "getTurnLargeAnimatorSet", "turnLargeAnimatorSet$delegate", "animateHideLarge", "", "animateHideNormal", "animateShake", "animateShow", "animateTurnLarge", "count", "clear", "onDraw", "canvas", "Landroid/graphics/Canvas;", "Companion", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HeartScaleView extends View {

    @Deprecated
    public static final a a = new a(null);
    private float b;
    private float c;
    private final Paint d;
    private final RectF e;
    private int f;
    private final Bitmap g;
    private final kotlin.g h;
    private final kotlin.g i;
    private final kotlin.g j;
    private final kotlin.g k;
    private final kotlin.g l;
    private final kotlin.g m;

    private final AnimatorSet getHideLargeAnimatorSet() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.m.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet getHideNormalAnimatorSet() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.l.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator getShakeInfiniteAnimator() {
        return (ValueAnimator) ZeusTransformUtils.preCheckCast(this.i.a(), ValueAnimator.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ValueAnimator getShakeOnceAnimator() {
        return (ValueAnimator) ZeusTransformUtils.preCheckCast(this.h.a(), ValueAnimator.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet getShowAnimatorSet() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.j.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet getTurnLargeAnimatorSet() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.k.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HeartScaleView(android.content.Context r5) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r5, r0)
            r4.<init>(r5)
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r2 = 1
            r0.setAntiAlias(r2)
            r4.d = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.e = r0
            android.content.res.Resources r5 = com.volcengine.zeus.transform.ZeusTransformUtils.getResources(r5, r1)
            int r0 = com.byted.broadcast.lite.R.drawable.ttlive_ic_digg_anim_heart
            java.lang.String r2 = "drawable"
            java.lang.String r3 = "ttlive_ic_digg_anim_heart"
            int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r0, r2, r3)
            android.graphics.Bitmap r5 = android.graphics.BitmapFactory.decodeResource(r5, r0)
            r4.g = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$e r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$e
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.h = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$d r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$d
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.i = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.j = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.k = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$c r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$c
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.l = r5
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b r5 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b
            r5.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r0, r1)
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            kotlin.g r5 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r5)
            r4.m = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.HeartScaleView.<init>(android.content.Context):void");
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<ValueAnimator> {
        e() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueAnimator invoke() {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 18.0f, 0.0f);
            a unused = HeartScaleView.a;
            ofFloat.setDuration(200L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            return ofFloat;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$shakeOnceAnimator$2$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.c = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d extends m implements Function0<ValueAnimator> {
        d() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueAnimator invoke() {
            ValueAnimator clone = HeartScaleView.this.getShakeOnceAnimator().clone();
            clone.setRepeatMode(1);
            clone.setRepeatCount(-1);
            return clone;
        }
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f extends m implements Function0<AnimatorSet> {
        f() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            a unused = HeartScaleView.a;
            animatorSet.setStartDelay(200L);
            a unused2 = HeartScaleView.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 0.6764706f);
            a unused3 = HeartScaleView.a;
            ofFloat.setDuration(250L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            a unused4 = HeartScaleView.a;
            a unused5 = HeartScaleView.a;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.6764706f, 0.56470585f);
            a unused6 = HeartScaleView.a;
            ofFloat2.setDuration(150L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            a unused7 = HeartScaleView.a;
            a unused8 = HeartScaleView.a;
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.56470585f, 0.58823526f);
            a unused9 = HeartScaleView.a;
            ofFloat3.setDuration(600L);
            ofFloat3.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat3, Animator.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements ValueAnimator.AnimatorUpdateListener {
            b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$1$3$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$showAnimatorSet$2$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$f$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements ValueAnimator.AnimatorUpdateListener {
            c() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<AnimatorSet> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            a unused = HeartScaleView.a;
            a unused2 = HeartScaleView.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.58823526f, 1.0f);
            a unused3 = HeartScaleView.a;
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            a unused4 = HeartScaleView.a;
            a unused5 = HeartScaleView.a;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.8823529f);
            a unused6 = HeartScaleView.a;
            ofFloat2.setDuration(100L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$turnLargeAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$turnLargeAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$turnLargeAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$turnLargeAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements ValueAnimator.AnimatorUpdateListener {
            b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$turnLargeAnimatorSet$2$1$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$g$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends AnimatorListenerAdapter {
            c() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                HeartScaleView.this.getShakeInfiniteAnimator().start();
            }
        }
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c extends m implements Function0<AnimatorSet> {
        c() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            a unused = HeartScaleView.a;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(HeartScaleView.this.b, 0.6764706f);
            a unused2 = HeartScaleView.a;
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            a unused3 = HeartScaleView.a;
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.6764706f, 0.0f);
            a unused4 = HeartScaleView.a;
            ofFloat2.setDuration(250L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideNormalAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideNormalAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$c$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideNormalAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideNormalAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$c$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements ValueAnimator.AnimatorUpdateListener {
            b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }
    }

    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends m implements Function0<AnimatorSet> {
        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            a unused = HeartScaleView.a;
            animatorSet.setStartDelay(200L);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(HeartScaleView.this.b, 1.0f);
            a unused2 = HeartScaleView.a;
            ofFloat.setDuration(100L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            a unused3 = HeartScaleView.a;
            ofFloat2.setDuration(150L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new C0086b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideLargeAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideLargeAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideLargeAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideLargeAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0086b implements ValueAnimator.AnimatorUpdateListener {
            C0086b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                HeartScaleView heartScaleView = HeartScaleView.this;
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue != null) {
                    heartScaleView.b = ((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue();
                    HeartScaleView.this.invalidate();
                    return;
                }
                throw new u("null cannot be cast to non-null type kotlin.Float");
            }
        }

        /* compiled from: HeartScaleView.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$hideLargeAnimatorSet$2$1$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends AnimatorListenerAdapter {
            c() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                HeartScaleView.this.setVisibility(8);
            }
        }
    }

    public final void a() {
        if (getShakeOnceAnimator().isRunning()) {
            return;
        }
        setVisibility(0);
        getShakeOnceAnimator().start();
    }

    public final void b() {
        if (getShowAnimatorSet().isRunning()) {
            return;
        }
        setVisibility(0);
        getShowAnimatorSet().start();
    }

    public final void a(int i) {
        if (getTurnLargeAnimatorSet().isRunning()) {
            return;
        }
        setVisibility(0);
        this.f = i;
        getTurnLargeAnimatorSet().start();
    }

    public final void c() {
        if (getHideNormalAnimatorSet().isRunning()) {
            return;
        }
        setVisibility(0);
        getHideNormalAnimatorSet().start();
    }

    public final void d() {
        if (getHideLargeAnimatorSet().isRunning()) {
            return;
        }
        setVisibility(0);
        getShakeInfiniteAnimator().cancel();
        getHideLargeAnimatorSet().start();
    }

    public final void e() {
        setVisibility(8);
        getShakeOnceAnimator().cancel();
        getShakeInfiniteAnimator().cancel();
        getShowAnimatorSet().cancel();
        getTurnLargeAnimatorSet().cancel();
        getHideNormalAnimatorSet().cancel();
        getHideLargeAnimatorSet().cancel();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        canvas.save();
        RectF rectF = this.e;
        float f2 = 1;
        float f3 = 2;
        rectF.left = (getWidth() * (f2 - this.b)) / f3;
        rectF.top = (getHeight() * (f2 - this.b)) / f3;
        rectF.right = rectF.left + (getWidth() * this.b);
        rectF.bottom = rectF.top + (getHeight() * this.b);
        float f4 = this.c;
        if (f4 != 0.0f) {
            canvas.rotate(f4, this.e.centerX(), this.e.centerY());
        }
        canvas.drawBitmap(this.g, (Rect) null, this.e, this.d);
        canvas.restore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeartScaleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView$Companion;", "", "()V", "HIDE_LARGE_DELAY", "", "HIDE_LARGE_SCALE_DURATION_1", "HIDE_LARGE_SCALE_DURATION_2", "HIDE_NORMAL_DURATION_1", "HIDE_NORMAL_DURATION_2", "HIDE_NORMAL_SCALE_1", "", "MAX_SCALE", "ROTATION_DURATION", "SHOW_DELAY", "SHOW_DURATION_1", "SHOW_DURATION_2", "SHOW_DURATION_3", "SHOW_SCALE_1", "SHOW_SCALE_2", "SHOW_SCALE_3", "TURN_LARGE_DURATION_4", "TURN_LARGE_DURATION_FINAL", "TURN_LARGE_SCALE_4", "TURN_LARGE_SCALE_FINAL", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
