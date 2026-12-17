package com.bytedance.android.livesdk.lottie;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieImageAsset;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.ac;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.utils.ah;
import com.bytedance.android.livesdk.utils.LottieResourceModel;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableConverter;
import io.reactivex.Single;
import io.reactivex.SingleConverter;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;

/* compiled from: CommonLottieAnimationWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J0\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f0\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001cH\u0002J\u0010\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/lottie/CommonLottieAnimationWidget;", "Lcom/bytedance/ies/sdk/widgets/Widget;", "()V", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "disposable", "Lio/reactivex/disposables/Disposable;", "getLayoutId", "", "handleAnimationEnd", "", "event", "Lcom/bytedance/android/livesdk/lottie/LottieAnimationEvent;", "loadLottie", "Lio/reactivex/Single;", "Lkotlin/Pair;", "Lcom/airbnb/lottie/LottieComposition;", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "lottieAssetRoot", "", "lottieResourceModel", "Lcom/bytedance/android/livesdk/utils/LottieResourceModel;", "loadLottieAnimation", "entity", "composition", "onCreate", "onDestroy", "onEvent", "Lcom/bytedance/android/livesdk/lottie/FinishLottieAnimationEvent;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class CommonLottieAnimationWidget extends Widget {
    private LottieAnimationView a;
    private Disposable b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a<T> implements Consumer<Long> {
        a() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            LottieAnimationView lottieAnimationView = CommonLottieAnimationWidget.this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Single;", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "it", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class b<T, R> implements Function<T, SingleSource<? extends R>> {
        final /* synthetic */ aw a;

        b(aw awVar) {
            this.a = (aw) ZeusTransformUtils.wrapperContextForParams(awVar, aw.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final Single<com.bytedance.android.livesdk.t.b> a(String str) {
            l.d(str, "it");
            return ah.a(str, this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0096\u0001\u0012D\u0012B\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004* \u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00020\u0002 \u0004*J\u0012D\u0012B\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005 \u0004* \u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "Lio/reactivex/Single;", "Lkotlin/Pair;", "Lcom/airbnb/lottie/LottieComposition;", "kotlin.jvm.PlatformType", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "it", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T, R> implements Function<T, SingleSource<? extends R>> {
        c() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((com.bytedance.android.livesdk.t.b) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.t.b.class, "com.byted.broadcast.lite"));
        }

        public final Single<n<LottieComposition, com.bytedance.android.livesdk.t.b>> a(com.bytedance.android.livesdk.t.b bVar) {
            l.d(bVar, "it");
            return ah.a(CommonLottieAnimationWidget.this.context, bVar).zipWith((SingleSource) ZeusTransformUtils.preCheckCast(Single.just(bVar), SingleSource.class, "com.byted.broadcast.lite"), (BiFunction) ZeusTransformUtils.preCheckCast(new com.bytedance.android.live.core.rxutils.i(), BiFunction.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/lottie/LottieAnimationEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class e<T> implements Consumer<LottieAnimationEvent> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((LottieAnimationEvent) ZeusTransformUtils.preCheckCast(obj, LottieAnimationEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(LottieAnimationEvent lottieAnimationEvent) {
            CommonLottieAnimationWidget commonLottieAnimationWidget = CommonLottieAnimationWidget.this;
            l.b(lottieAnimationEvent, "t");
            commonLottieAnimationWidget.a(lottieAnimationEvent);
        }
    }

    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "t", "Lcom/bytedance/android/livesdk/lottie/FinishLottieAnimationEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f<T> implements Consumer<FinishLottieAnimationEvent> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((FinishLottieAnimationEvent) ZeusTransformUtils.preCheckCast(obj, FinishLottieAnimationEvent.class, "com.byted.broadcast.lite"));
        }

        public final void a(FinishLottieAnimationEvent finishLottieAnimationEvent) {
            CommonLottieAnimationWidget commonLottieAnimationWidget = CommonLottieAnimationWidget.this;
            l.b(finishLottieAnimationEvent, "t");
            commonLottieAnimationWidget.a(finishLottieAnimationEvent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "pair", "Lkotlin/Pair;", "Lcom/airbnb/lottie/LottieComposition;", "Lcom/bytedance/android/livesdk/liveres/LocalLottieResourceEntity;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class h<T> implements Consumer<n<? extends LottieComposition, ? extends com.bytedance.android.livesdk.t.b>> {
        final /* synthetic */ LottieAnimationEvent b;

        h(LottieAnimationEvent lottieAnimationEvent) {
            this.b = lottieAnimationEvent;
        }

        public /* synthetic */ void accept(Object obj) {
            a((n) ZeusTransformUtils.preCheckCast(obj, n.class, "com.byted.broadcast.lite"));
        }

        public final void a(n<? extends LottieComposition, ? extends com.bytedance.android.livesdk.t.b> nVar) {
            CommonLottieAnimationWidget.this.a((com.bytedance.android.livesdk.t.b) ZeusTransformUtils.preCheckCast(nVar.d(), com.bytedance.android.livesdk.t.b.class, "com.byted.broadcast.lite"), (LottieComposition) ZeusTransformUtils.preCheckCast(nVar.c(), LottieComposition.class, "com.byted.broadcast.lite"));
            LottieAnimationView lottieAnimationView = CommonLottieAnimationWidget.this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.addAnimatorListener((Animator.AnimatorListener) ZeusTransformUtils.preCheckCast(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.lottie.CommonLottieAnimationWidget.h.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animation) {
                        super.onAnimationStart(animation);
                        h.this.b.getCallback().b();
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation, boolean isReverse) {
                        super.onAnimationEnd(animation, isReverse);
                        CommonLottieAnimationWidget.this.b(h.this.b);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation) {
                        super.onAnimationEnd(animation);
                        CommonLottieAnimationWidget.this.b(h.this.b);
                    }
                }, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
            }
            LottieAnimationView lottieAnimationView2 = CommonLottieAnimationWidget.this.a;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView3 = CommonLottieAnimationWidget.this.a;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.playAnimation();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class i<T> implements Consumer<Throwable> {
        final /* synthetic */ LottieAnimationEvent a;

        i(LottieAnimationEvent lottieAnimationEvent) {
            this.a = lottieAnimationEvent;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            this.a.getCallback().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\t\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class j extends m implements Function0<Long> {
        final /* synthetic */ LottieAnimationEvent a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(LottieAnimationEvent lottieAnimationEvent) {
            super(0);
            this.a = lottieAnimationEvent;
        }

        public /* synthetic */ Object invoke() {
            return Long.valueOf(a());
        }

        public final long a() {
            return this.a.getAssetId();
        }
    }

    public void onCreate() {
        super.onCreate();
        this.a = (LottieAnimationView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.lottie_animation_view, "id", "lottie_animation_view")), LottieAnimationView.class, "com.byted.broadcast.lite");
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(LottieAnimationEvent.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"));
        ((y) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ak.a.a().a(FinishLottieAnimationEvent.class).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/bytedance/android/livesdk/lottie/CommonLottieAnimationWidget$onEvent$1", "Lcom/bytedance/android/livesdk/utils/LottieResourceModel;", "ordinal", "", "getOrdinal", "()I", "subFolder", "", "getSubFolder", "()Ljava/lang/String;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class g implements aw {
        private final String a = "lottie";
        private final int b;

        g() {
        }

        /* renamed from: a, reason: from getter */
        public String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public int getB() {
            return this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(LottieAnimationEvent lottieAnimationEvent) {
        ((ac) ZeusTransformUtils.preCheckCast(a(ah.a((Function0) ZeusTransformUtils.preCheckCast(new j(lottieAnimationEvent), Function0.class, "com.byted.broadcast.lite")), (aw) ZeusTransformUtils.preCheckCast(new g(), aw.class, "com.byted.broadcast.lite")).compose((SingleTransformer) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.j.a(), SingleTransformer.class, "com.byted.broadcast.lite")).as((SingleConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite")), SingleConverter.class, "com.byted.broadcast.lite")), ac.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new h(lottieAnimationEvent), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new i(lottieAnimationEvent), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LottieAnimationEvent lottieAnimationEvent) {
        lottieAnimationEvent.getCallback().c();
        if (lottieAnimationEvent.getAutoFinish()) {
            LottieAnimationView lottieAnimationView = this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            return;
        }
        this.b = Observable.timer(4000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(FinishLottieAnimationEvent finishLottieAnimationEvent) {
        Disposable disposable;
        if (finishLottieAnimationEvent.getFinish()) {
            Disposable disposable2 = this.b;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
                disposable.dispose();
            }
            LottieAnimationView lottieAnimationView = this.a;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.a;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
        }
    }

    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        Disposable disposable2 = this.b;
        if (disposable2 == null || disposable2.isDisposed() || (disposable = this.b) == null) {
            return;
        }
        disposable.dispose();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_common_lottie_animation_widget, "layout", "ttlive_common_lottie_animation_widget");
    }

    private final Single<n<LottieComposition, com.bytedance.android.livesdk.t.b>> a(Single<String> single, aw awVar) {
        Single<n<LottieComposition, com.bytedance.android.livesdk.t.b>> observeOn = single.flatMap((Function) ZeusTransformUtils.preCheckCast(new b((aw) ZeusTransformUtils.wrapperContextForParams(awVar, aw.class, "com.byted.broadcast.lite")), Function.class, "com.byted.broadcast.lite")).flatMap((Function) ZeusTransformUtils.preCheckCast(new c(), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread());
        l.b(observeOn, "lottieAssetRoot.flatMap …dSchedulers.mainThread())");
        return observeOn;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.t.b bVar, LottieComposition lottieComposition) {
        LottieAnimationView lottieAnimationView = this.a;
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setProgress(0.0f);
            lottieAnimationView.setImageAssetDelegate((ImageAssetDelegate) ZeusTransformUtils.preCheckCast(new d(bVar, lottieComposition), ImageAssetDelegate.class, "com.byted.broadcast.lite"));
            lottieAnimationView.setComposition(lottieComposition);
        }
    }

    /* compiled from: CommonLottieAnimationWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/livesdk/lottie/CommonLottieAnimationWidget$loadLottieAnimation$1$1", "Lcom/bytedance/android/livesdk/livebuild/ImageAssetDelegateCompat;", "fetchBitmap", "Landroid/graphics/Bitmap;", "asset", "Lcom/airbnb/lottie/LottieImageAsset;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends com.bytedance.android.livesdk.livebuild.d {
        final /* synthetic */ com.bytedance.android.livesdk.t.b a;
        final /* synthetic */ LottieComposition b;

        d(com.bytedance.android.livesdk.t.b bVar, LottieComposition lottieComposition) {
            this.a = bVar;
            this.b = lottieComposition;
        }

        public Bitmap fetchBitmap(LottieImageAsset asset) {
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(this.a.e.get(asset != null ? asset.getFileName() : null), Bitmap.class, "com.byted.broadcast.lite");
            if (bitmap == null || bitmap.isRecycled()) {
                return null;
            }
            return bitmap;
        }
    }
}
