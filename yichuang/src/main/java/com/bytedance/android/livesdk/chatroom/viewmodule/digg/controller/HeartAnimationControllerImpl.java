package com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.livesdk.barrage.HeartAnimationController;
import com.bytedance.android.livesdk.chatroom.service.BarrageInternalService;
import com.bytedance.android.livesdk.chatroom.viewmodule.digg.view.HeartScaleView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.u;

/* compiled from: HeartAnimationControllerImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 :2\u00020\u0001:\u0002:;B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020(H\u0002J\b\u0010,\u001a\u00020(H\u0002J\u0010\u0010-\u001a\u00020(2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020(H\u0016J\u0018\u00101\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u00020(H\u0002J\b\u00105\u001a\u00020(H\u0002J\u0010\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020*H\u0002J\b\u00108\u001a\u00020(H\u0016J\u000e\u00109\u001a\u00020(2\u0006\u00107\u001a\u00020*R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0010\u001a\u0004\b\u001b\u0010\u000eR\u001e\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001b\u0010\"\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0010\u001a\u0004\b#\u0010\u000eR\u000e\u0010%\u001a\u00020&X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl;", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController;", "initializer", "Lcom/bytedance/android/livesdk/barrage/HeartAnimationController$Initializer;", "(Lcom/bytedance/android/livesdk/barrage/HeartAnimationController$Initializer;)V", "bubbleLottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "heartView", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/view/HeartScaleView;", "hideProgressAnimatorSet", "Landroid/animation/AnimatorSet;", "getHideProgressAnimatorSet", "()Landroid/animation/AnimatorSet;", "hideProgressAnimatorSet$delegate", "Lkotlin/Lazy;", "loveTextHideAnimator", "Landroid/animation/ValueAnimator;", "getLoveTextHideAnimator", "()Landroid/animation/ValueAnimator;", "loveTextHideAnimator$delegate", "loveTextView", "Landroid/widget/TextView;", "progressBar", "Landroid/widget/ProgressBar;", "showProgressAnimatorSet", "getShowProgressAnimatorSet", "showProgressAnimatorSet$delegate", "<set-?>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$State;", "state", "getState", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$State;", "turnLargeAnimatorSet", "getTurnLargeAnimatorSet", "turnLargeAnimatorSet$delegate", "userNameLayout", "Landroid/view/View;", "end", "", "count", "", "endLarge", "endNormal", "init", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "load", "logGone", "large", "", "resetStatesToNormal", "showProgress", "turnLarge", "value", "unload", "updateValue", "Companion", "State", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class HeartAnimationControllerImpl extends HeartAnimationController {

    @Deprecated
    public static final a a = new a(null);
    private static final int m = an.a(40.800003f);
    private static final int n = an.a(35.7f);
    private static final int o = an.a(4.6f);
    private static final int p = an.a(6.65f);
    private static final int q = an.a(50.0f);
    private static final int r = an.a(50.0f);
    private static final int s = an.a(46.0f);
    private static final int t = an.a(42.0f);
    private static final int u = an.a(18.0f);
    private static final int v = an.a(66.0f);
    private static final int w = an.a(6.0f);
    private static final int x = an.a(24.0f);
    private static final int y = an.a(22.0f);
    private final CompositeDisposable b;
    private HeartScaleView c;
    private LottieAnimationView d;
    private ProgressBar e;
    private TextView f;
    private View g;
    private b h;
    private final kotlin.g i;
    private final kotlin.g j;
    private final kotlin.g k;
    private final kotlin.g l;

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$State;", "", "(Ljava/lang/String;I)V", "CLEAR", "SHOWING", "PROGRESS", "TURNING_LARGE", "LARGE", "ENDING", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public enum b {
        CLEAR,
        SHOWING,
        PROGRESS,
        TURNING_LARGE,
        LARGE,
        ENDING;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, "com.byted.broadcast.lite");
        }
    }

    private final ValueAnimator g() {
        return (ValueAnimator) ZeusTransformUtils.preCheckCast(this.i.a(), ValueAnimator.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet h() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.j.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet i() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.k.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    private final AnimatorSet j() {
        return (AnimatorSet) ZeusTransformUtils.preCheckCast(this.l.a(), AnimatorSet.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "", "kotlin.jvm.PlatformType", "it", "apply", "(Ljava/lang/Long;)Lio/reactivex/Observable;"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T, R> implements Function<T, ObservableSource<? extends R>> {
        public static final c a = new c();

        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final Observable<Long> a(Long l) {
            l.d(l, "it");
            ThankAnimationControllerImpl d = BarrageInternalService.a.d();
            if (d != null) {
                d.f();
            }
            a unused = HeartAnimationControllerImpl.a;
            return Observable.timer(1450L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Consumer<Long> {
        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            HeartAnimationControllerImpl.this.n();
        }
    }

    public static final /* synthetic */ TextView b(HeartAnimationControllerImpl heartAnimationControllerImpl) {
        TextView textView = heartAnimationControllerImpl.f;
        if (textView == null) {
            l.c("loveTextView");
        }
        return textView;
    }

    public static final /* synthetic */ LottieAnimationView c(HeartAnimationControllerImpl heartAnimationControllerImpl) {
        LottieAnimationView lottieAnimationView = heartAnimationControllerImpl.d;
        if (lottieAnimationView == null) {
            l.c("bubbleLottieView");
        }
        return lottieAnimationView;
    }

    public static final /* synthetic */ ProgressBar d(HeartAnimationControllerImpl heartAnimationControllerImpl) {
        ProgressBar progressBar = heartAnimationControllerImpl.e;
        if (progressBar == null) {
            l.c("progressBar");
        }
        return progressBar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HeartAnimationControllerImpl(com.bytedance.android.livesdk.barrage.HeartAnimationController.a r4) {
        /*
            r3 = this;
            java.lang.Class<com.bytedance.android.livesdk.barrage.d$a> r0 = com.bytedance.android.livesdk.barrage.HeartAnimationController.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.bytedance.android.livesdk.barrage.d$a r4 = (com.bytedance.android.livesdk.barrage.HeartAnimationController.a) r4
            java.lang.String r0 = "initializer"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4)
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r3.b = r0
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$b r0 = com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.HeartAnimationControllerImpl.b.CLEAR
            r3.h = r0
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$g r0 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$g
            r0.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r2 = kotlin.jvm.functions.Function0.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.g r0 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r0)
            r3.i = r0
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h r0 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h
            r0.<init>(r3, r4)
            java.lang.Class<kotlin.jvm.functions.Function0> r2 = kotlin.jvm.functions.Function0.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.g r0 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r0)
            r3.j = r0
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e r0 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e
            r0.<init>(r3, r4)
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r4)
            r3.k = r4
            com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i r4 = new com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i
            r4.<init>()
            java.lang.Class<kotlin.jvm.functions.Function0> r0 = kotlin.jvm.functions.Function0.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            kotlin.g r4 = com.bytedance.android.livesdkapi.util.KotlinExtsKt.mainThreadLazy(r4)
            r3.l = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.digg.controller.HeartAnimationControllerImpl.<init>(com.bytedance.android.livesdk.barrage.d$a):void");
    }

    /* renamed from: e, reason: from getter */
    public final b getH() {
        return this.h;
    }

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g extends m implements Function0<ValueAnimator> {
        g() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ValueAnimator invoke() {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, -HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this).getWidth());
            a unused = HeartAnimationControllerImpl.a;
            ofFloat.setDuration(200L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return ofFloat;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$loveTextHideAnimator$2$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$g$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TextView b = HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this);
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                b.setTranslationX(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$loveTextHideAnimator$2$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$g$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                HeartAnimationControllerImpl.c(HeartAnimationControllerImpl.this).setVisibility(8);
                HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this).setVisibility(4);
            }
        }
    }

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class h extends m implements Function0<AnimatorSet> {
        final /* synthetic */ HeartAnimationControllerImpl a;
        final /* synthetic */ HeartAnimationController.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(HeartAnimationControllerImpl heartAnimationControllerImpl, HeartAnimationController.a aVar) {
            super(0);
            HeartAnimationController.a aVar2 = (HeartAnimationController.a) ZeusTransformUtils.wrapperContextForParams(aVar, HeartAnimationController.a.class, "com.byted.broadcast.lite");
            this.a = heartAnimationControllerImpl;
            this.b = aVar2;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            a unused = HeartAnimationControllerImpl.a;
            ofFloat.setDuration(200L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            a unused2 = HeartAnimationControllerImpl.a;
            ofFloat2.setDuration(200L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new e(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View b = h.this.b.b();
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                b.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                h.this.b.b().setVisibility(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements ValueAnimator.AnimatorUpdateListener {
            c() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ProgressBar d = HeartAnimationControllerImpl.d(h.this.a);
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                d.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$1$2$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$$special$$inlined$apply$lambda$4"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends AnimatorListenerAdapter {
            d() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                HeartAnimationControllerImpl.d(h.this.a).setVisibility(0);
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$showProgressAnimatorSet$2$1$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$h$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class e extends AnimatorListenerAdapter {
            e() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                h.this.a.h = b.PROGRESS;
            }
        }
    }

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e extends m implements Function0<AnimatorSet> {
        final /* synthetic */ HeartAnimationControllerImpl a;
        final /* synthetic */ HeartAnimationController.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(HeartAnimationControllerImpl heartAnimationControllerImpl, HeartAnimationController.a aVar) {
            super(0);
            HeartAnimationController.a aVar2 = (HeartAnimationController.a) ZeusTransformUtils.wrapperContextForParams(aVar, HeartAnimationController.a.class, "com.byted.broadcast.lite");
            this.a = heartAnimationControllerImpl;
            this.b = aVar2;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            a unused = HeartAnimationControllerImpl.a;
            ofFloat.setDuration(200L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new b(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            a unused2 = HeartAnimationControllerImpl.a;
            ofFloat2.setDuration(200L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new c(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet.playSequentially((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new C0081e(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ProgressBar d = HeartAnimationControllerImpl.d(e.this.a);
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                d.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$1$1$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b extends AnimatorListenerAdapter {
            b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                HeartAnimationControllerImpl.d(e.this.a).setVisibility(4);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$$special$$inlined$apply$lambda$3"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c implements ValueAnimator.AnimatorUpdateListener {
            c() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                View b = e.this.b.b();
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                b.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$1$2$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$$special$$inlined$apply$lambda$4"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends AnimatorListenerAdapter {
            d() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                e.this.b.b().setVisibility(0);
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$hideProgressAnimatorSet$2$1$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$e$e, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class C0081e extends AnimatorListenerAdapter {
            C0081e() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                e.this.a.h = b.CLEAR;
                ThankAnimationControllerImpl d = BarrageInternalService.a.d();
                if (d != null) {
                    d.f();
                }
                e.this.a.n();
            }
        }
    }

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/animation/AnimatorSet;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class i extends m implements Function0<AnimatorSet> {
        i() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnimatorSet invoke() {
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            a unused = HeartAnimationControllerImpl.a;
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new a(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(-HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this).getWidth(), 0.0f);
            a unused2 = HeartAnimationControllerImpl.a;
            ofFloat2.setDuration(200L);
            a unused3 = HeartAnimationControllerImpl.a;
            ofFloat2.setStartDelay(250L);
            ofFloat2.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.preCheckCast(new b(), ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
            ofFloat2.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new c(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            animatorSet.playTogether((Animator) ZeusTransformUtils.preCheckCast(ofFloat, Animator.class, "com.byted.broadcast.lite"), (Animator) ZeusTransformUtils.preCheckCast(ofFloat2, Animator.class, "com.byted.broadcast.lite"));
            animatorSet.addListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new d(), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            return animatorSet;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$1$1$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$$special$$inlined$apply$lambda$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class a implements ValueAnimator.AnimatorUpdateListener {
            a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                ProgressBar d = HeartAnimationControllerImpl.d(HeartAnimationControllerImpl.this);
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                d.setAlpha(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Landroid/animation/ValueAnimator;", "kotlin.jvm.PlatformType", "onAnimationUpdate", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$1$2$1", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$$special$$inlined$apply$lambda$2"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class b implements ValueAnimator.AnimatorUpdateListener {
            b() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                TextView b = HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this);
                l.b(valueAnimator, "it");
                Object animatedValue = valueAnimator.getAnimatedValue();
                if (animatedValue == null) {
                    throw new u("null cannot be cast to non-null type kotlin.Float");
                }
                b.setTranslationX(((Float) ZeusTransformUtils.preCheckCast(animatedValue, Float.class, "com.byted.broadcast.lite")).floatValue());
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$1$2$2", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationStart", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release", "com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$$special$$inlined$apply$lambda$3"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class c extends AnimatorListenerAdapter {
            c() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                HeartAnimationControllerImpl.b(HeartAnimationControllerImpl.this).setVisibility(0);
            }
        }

        /* compiled from: HeartAnimationControllerImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$turnLargeAnimatorSet$2$1$3", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
        /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$i$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
        public static final class d extends AnimatorListenerAdapter {
            d() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                HeartAnimationControllerImpl.this.h = b.LARGE;
            }
        }
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void a(com.bytedance.ies.sdk.widgets.a aVar) {
        int i2;
        l.d(aVar, "dataCenter");
        boolean c2 = com.bytedance.android.live.core.utils.l.a(aVar).c();
        FrameLayout a2 = getA().a();
        TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        textView.setVisibility(4);
        textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_digg_dont_stop_love_me, "string", "ttlive_digg_dont_stop_love_me"));
        textView.setTextSize(9.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setTextColor(Color.parseColor("#FFEC99"));
        View view = (View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 80;
        if (c2) {
            i2 = t;
        } else {
            i2 = s;
        }
        layoutParams.leftMargin = i2;
        layoutParams.bottomMargin = u;
        a2.addView(view, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.f = textView;
        ProgressBar progressBar = new ProgressBar((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setVisibility(8);
        progressBar.setProgressDrawable(an.c(ZeusTransformUtils.mapRes(R.drawable.ttlive_bg_digg_progress, "drawable", "ttlive_bg_digg_progress")));
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.DIGG_ANIM_STAGE_3_COUNT;
        l.b(settingKey, "LiveConfigSettingKeys.DIGG_ANIM_STAGE_3_COUNT");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.DI…_ANIM_STAGE_3_COUNT.value");
        progressBar.setMax(((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue());
        SettingKey<Integer> settingKey2 = LiveConfigSettingKeys.DIGG_ANIM_STAGE_2_COUNT;
        l.b(settingKey2, "LiveConfigSettingKeys.DIGG_ANIM_STAGE_2_COUNT");
        Object value2 = settingKey2.getValue();
        l.b(value2, "LiveConfigSettingKeys.DI…_ANIM_STAGE_2_COUNT.value");
        progressBar.setProgress(((Number) ZeusTransformUtils.preCheckCast(value2, Number.class, "com.byted.broadcast.lite")).intValue());
        View view2 = (View) ZeusTransformUtils.preCheckCast(progressBar, View.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(v, w);
        layoutParams2.gravity = 80;
        layoutParams2.leftMargin = x;
        layoutParams2.bottomMargin = y;
        a2.addView(view2, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.e = progressBar;
        LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new f(lottieAnimationView), Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
        View view3 = (View) ZeusTransformUtils.preCheckCast(lottieAnimationView, View.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(q, r);
        layoutParams3.gravity = 80;
        a2.addView(view3, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.d = lottieAnimationView;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        HeartScaleView heartScaleView = new HeartScaleView(context);
        heartScaleView.setVisibility(8);
        View view4 = (View) ZeusTransformUtils.preCheckCast(heartScaleView, View.class, "com.byted.broadcast.lite");
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(m, n);
        layoutParams4.gravity = 80;
        layoutParams4.leftMargin = o;
        layoutParams4.bottomMargin = p;
        a2.addView(view4, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        this.c = heartScaleView;
        this.g = getA().c();
    }

    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$init$1$5$1", "Landroid/animation/AnimatorListenerAdapter;", "onAnimationEnd", "", "animation", "Landroid/animation/Animator;", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f extends AnimatorListenerAdapter {
        final /* synthetic */ LottieAnimationView a;

        f(LottieAnimationView lottieAnimationView) {
            this.a = lottieAnimationView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (!l.a(this.a.getImageAssetsFolder(), "digg_heart_bubbles_flow/images")) {
                this.a.setAnimation("digg_heart_bubbles_flow/data.json");
                this.a.setImageAssetsFolder("digg_heart_bubbles_flow/images");
            }
            this.a.playAnimation();
        }
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void b() {
        BarrageInternalService.a.a((HeartAnimationControllerImpl) ZeusTransformUtils.preCheckCast(this, HeartAnimationControllerImpl.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.barrage.BaseController
    public void c() {
        this.b.clear();
        BarrageInternalService.a.a((HeartAnimationControllerImpl) ZeusTransformUtils.preCheckCast((Object) null, HeartAnimationControllerImpl.class, "com.byted.broadcast.lite"));
        h().cancel();
        g().cancel();
        i().cancel();
        j().cancel();
        n();
    }

    public final void a(int i2) {
        if (this.h.compareTo((b) ZeusTransformUtils.preCheckCast(b.ENDING, Enum.class, "com.byted.broadcast.lite")) >= 0) {
            return;
        }
        SettingKey<Integer> settingKey = LiveConfigSettingKeys.DIGG_ANIM_STAGE_3_COUNT;
        l.b(settingKey, "LiveConfigSettingKeys.DIGG_ANIM_STAGE_3_COUNT");
        Object value = settingKey.getValue();
        l.b(value, "LiveConfigSettingKeys.DI…_ANIM_STAGE_3_COUNT.value");
        if (l.a(i2, ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, "com.byted.broadcast.lite")).intValue()) < 0) {
            k();
            ProgressBar progressBar = this.e;
            if (progressBar == null) {
                l.c("progressBar");
            }
            progressBar.setProgress(i2);
            HeartScaleView heartScaleView = this.c;
            if (heartScaleView == null) {
                l.c("heartView");
            }
            heartScaleView.a();
            return;
        }
        c(i2);
    }

    private final void k() {
        if (this.h == b.SHOWING || this.h == b.PROGRESS || h().isRunning()) {
            return;
        }
        this.h = b.SHOWING;
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            l.c("progressBar");
        }
        ViewGroup.LayoutParams layoutParams = progressBar.getLayoutParams();
        View view = this.g;
        if (view == null) {
            l.c("userNameLayout");
        }
        layoutParams.width = view.getWidth();
        HeartScaleView heartScaleView = this.c;
        if (heartScaleView == null) {
            l.c("heartView");
        }
        heartScaleView.b();
        h().start();
    }

    private final void c(int i2) {
        if (this.h == b.TURNING_LARGE || this.h == b.LARGE || j().isRunning()) {
            return;
        }
        this.h = b.TURNING_LARGE;
        HeartScaleView heartScaleView = this.c;
        if (heartScaleView == null) {
            l.c("heartView");
        }
        heartScaleView.a(i2);
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("bubbleLottieView");
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setAnimation("digg_heart_bubbles/data.json");
        lottieAnimationView.setImageAssetsFolder("digg_heart_bubbles/images");
        lottieAnimationView.playAnimation();
        j().start();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("bonus_type", "big");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_like_bonus_effect_show", map, new Object[]{Room.class, s.class});
    }

    public final void b(int i2) {
        if (this.h == b.ENDING || this.h == b.CLEAR) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("bubbleLottieView");
        }
        lottieAnimationView.cancelAnimation();
        h().cancel();
        j().cancel();
        boolean z = this.h.compareTo((b) ZeusTransformUtils.preCheckCast(b.TURNING_LARGE, Enum.class, "com.byted.broadcast.lite")) >= 0;
        if (z) {
            m();
        } else {
            l();
        }
        this.h = b.ENDING;
        a(i2, z);
    }

    private final void a(int i2, boolean z) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("bonus_type", z ? "big" : "small");
        map.put("like_cnt", String.valueOf(i2));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_like_bonus_effect_disappear", map, new Object[]{Room.class, s.class});
    }

    private final void l() {
        i().start();
        HeartScaleView heartScaleView = this.c;
        if (heartScaleView == null) {
            l.c("heartView");
        }
        heartScaleView.c();
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("bubbleLottieView");
        }
        lottieAnimationView.setVisibility(8);
    }

    private final void m() {
        g().start();
        HeartScaleView heartScaleView = this.c;
        if (heartScaleView == null) {
            l.c("heartView");
        }
        heartScaleView.d();
        this.b.add(Observable.timer(450L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).flatMap((Function) ZeusTransformUtils.preCheckCast(c.a, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        HeartScaleView heartScaleView = this.c;
        if (heartScaleView == null) {
            l.c("heartView");
        }
        heartScaleView.setVisibility(8);
        heartScaleView.e();
        View b2 = getA().b();
        b2.setVisibility(0);
        b2.setAlpha(1.0f);
        ProgressBar progressBar = this.e;
        if (progressBar == null) {
            l.c("progressBar");
        }
        progressBar.setVisibility(8);
        progressBar.setProgress(0);
        TextView textView = this.f;
        if (textView == null) {
            l.c("loveTextView");
        }
        textView.setVisibility(4);
        textView.setTranslationX(0.0f);
        LottieAnimationView lottieAnimationView = this.d;
        if (lottieAnimationView == null) {
            l.c("bubbleLottieView");
        }
        lottieAnimationView.setVisibility(8);
        lottieAnimationView.cancelAnimation();
        this.h = b.CLEAR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: HeartAnimationControllerImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\r\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/controller/HeartAnimationControllerImpl$Companion;", "", "()V", "HEART_VIEW_HEIGHT", "", "HEART_VIEW_MARGIN_BOTTOM", "HEART_VIEW_MARGIN_LEFT", "HEART_VIEW_WIDTH", "LOTTIE_VIEW_HEIGHT", "LOTTIE_VIEW_WIDTH", "ORIGIN_UI_SHOW_DELAY", "", "PROGRESS_BAR_DEFAULT_WIDTH", "PROGRESS_BAR_HEIGHT", "PROGRESS_BAR_MARGIN_BOTTOM", "PROGRESS_BAR_MARGIN_LEFT", "PROGRESS_HIDE_DURATION", "TEXT_SHOW_DELAY", "TEXT_SHOW_DURATION", "TEXT_VIEW_MARGIN_BOTTOM", "TEXT_VIEW_MARGIN_LEFT", "TEXT_VIEW_MARGIN_LEFT_ANCHOR", "THANK_SHOW_DELAY", "VIEW_CROSS_SHOW_DURATION", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
