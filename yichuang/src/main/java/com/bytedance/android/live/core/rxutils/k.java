package com.bytedance.android.live.core.rxutils;

import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.w;
import kotlin.t;

/* compiled from: RxUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ð\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002\u001a\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u001a\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\n\u001a\u00020\u000b\u001a\u0018\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\r0\u0006\"\u0004\b\u0000\u0010\r\u001a!\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u000f\"\u0004\b\u0000\u0010\r2\b\u0010\u0010\u001a\u0004\u0018\u0001H\r¢\u0006\u0002\u0010\u0011\u001a&\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013\"\u0004\b\u0000\u0010\r2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0017\u001a7\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013\"\u0004\b\u0000\u0010\r2\u001e\u0010\u0018\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\r0\u00130\u0019\"\b\u0012\u0004\u0012\u0002H\r0\u0013¢\u0006\u0002\u0010\u001a\u001aB\u0010\u001b\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u001d\"\u0004\b\u0001\u0010\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001d0\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0\u00132\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u0002H\u001d\u0012\u0004\u0012\u0002H\r0\u0006\u001a(\u0010\u001b\u001a\u00020\u001c\"\u0004\b\u0000\u0010\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\r0\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013\u001aF\u0010!\u001a\b\u0012\u0004\u0012\u0002H\r0\"\"\u000e\b\u0000\u0010#*\b\u0012\u0004\u0012\u0002H\r0\u0013\"\u0004\b\u0001\u0010\r*\u0002H#2\u0019\b\u0002\u0010$\u001a\u0013\u0012\u0004\u0012\u0002H#\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b%¢\u0006\u0002\u0010&\u001a\u0019\u0010!\u001a\u00020\u001c\"\b\b\u0000\u0010\r*\u00020'*\u0002H\r¢\u0006\u0002\u0010(\u001a\"\u0010)\u001a\b\u0012\u0004\u0012\u0002H\r0\u0013\"\u0004\b\u0000\u0010\r*\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a\u0014\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0+*\u0004\u0018\u00010,\u001a\u0014\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0+*\u0004\u0018\u00010-\u001a!\u0010.\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020'*\u0002H\r2\u0006\u0010/\u001a\u000200¢\u0006\u0002\u00101\u001a!\u0010.\u001a\u0002H\r\"\b\b\u0000\u0010\r*\u00020\u001c*\u0002H\r2\u0006\u0010/\u001a\u000200¢\u0006\u0002\u00102\u001a*\u00103\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\r\u0012\u0004\u0012\u0002H\r040\u0001\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u0001\u001aQ\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H8060\u0001\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u00108*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H8090\u00012\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H70\u0006H\u0007¢\u0006\u0002\b;\u001aC\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H<060\u0001\"\u0004\b\u0000\u00107\"\u0004\b\u0001\u0010<*\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u0002H7\u0012\u0004\u0012\u0002H<0=0\u0001H\u0007¢\u0006\u0002\b>\u001a7\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H8\u0012\u0004\u0012\u0002H8060\u0001\"\u0004\b\u0000\u00108*\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H80?0\u0001H\u0007¢\u0006\u0002\b@\u001a\u001c\u0010A\u001a\b\u0012\u0004\u0012\u0002H\r0\u0001\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u0001\u001a\u001c\u0010A\u001a\b\u0012\u0004\u0012\u0002H\r0B\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0B\u001a5\u0010C\u001a\u0002HD\"\u0004\b\u0000\u0010D\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u00012\u0012\u0010E\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002HD0F¢\u0006\u0002\u0010G\u001a.\u0010H\u001a\u00020\u001c\"\b\b\u0000\u0010\r*\u00020I*\b\u0012\u0004\u0012\u0002H\r0J2\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a0\u0010H\u001a\u00020\u001c\"\b\b\u0000\u0010\r*\u00020I*\b\u0012\u0004\u0012\u0002H\r0L2\u0014\u0010K\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a\u001a\u0010M\u001a\u00020\u001c*\u00020N2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0P\u001a4\u0010M\u001a\n Q*\u0004\u0018\u00010\u001c0\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u000f2\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a4\u0010M\u001a\n Q*\u0004\u0018\u00010\u001c0\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u00012\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a,\u0010M\u001a\u00020\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0B2\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a\"\u0010S\u001a\u00020\u001c*\u00020N2\u0006\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020\b0P\u001a<\u0010S\u001a\n Q*\u0004\u0018\u00010\u001c0\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u000f2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a<\u0010S\u001a\n Q*\u0004\u0018\u00010\u001c0\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a4\u0010S\u001a\u00020\u001c\"\u0004\b\u0000\u0010\r*\b\u0012\u0004\u0012\u0002H\r0B2\u0006\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010R\u001a\u000e\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\b0\u0006\u001a(\u0010T\u001a\b\u0012\u0004\u0012\u0002H\r0\u0001\"\b\b\u0000\u0010\r*\u00020I*\b\u0012\u0004\u0012\u0002H\r0\u00012\u0006\u0010U\u001a\u00020N¨\u0006V"}, d2 = {"countDownTimer", "Lio/reactivex/Observable;", "", "totalMs", "intervalMs", "getOnErrorNoOp", "Lkotlin/Function1;", "", "", "getOnErrorTrace", "tag", "", "identity", "T", "maybeOf", "Lio/reactivex/Maybe;", "item", "(Ljava/lang/Object;)Lio/reactivex/Maybe;", "observerOf", "Lio/reactivex/Observer;", "f", "", "view", "Landroid/widget/TextView;", "observers", "", "([Lio/reactivex/Observer;)Lio/reactivex/Observer;", "oneWayBinding", "Lio/reactivex/disposables/Disposable;", "S", "source", "target", "transformer", "asDisposable", "Lcom/bytedance/android/live/core/rxutils/DisposableObserverDelegate;", "OB", "doOnDispose", "Lkotlin/ExtensionFunctionType;", "(Lio/reactivex/Observer;Lkotlin/jvm/functions/Function1;)Lcom/bytedance/android/live/core/rxutils/DisposableObserverDelegate;", "Landroid/animation/Animator;", "(Landroid/animation/Animator;)Lio/reactivex/disposables/Disposable;", "asObserver", "asWeakDisposable", "Lcom/bytedance/android/live/core/rxutils/WeakDisposable;", "Landroid/app/Dialog;", "Landroidx/fragment/app/DialogFragment;", "bind", "cd", "Lio/reactivex/disposables/CompositeDisposable;", "(Landroid/animation/Animator;Lio/reactivex/disposables/CompositeDisposable;)Landroid/animation/Animator;", "(Lio/reactivex/disposables/Disposable;Lio/reactivex/disposables/CompositeDisposable;)Lio/reactivex/disposables/Disposable;", "diff", "Lkotlin/Pair;", "flatDiff", "Lcom/bytedance/android/live/core/rxutils/ElemDiff;", "K", "E", "", "keySelector", "flatDiffIterable", "V", "", "flatDiffMap", "", "flatDiffSet", "observeOnUi", "Lio/reactivex/Single;", "rxAs", "R", "converter", "Lio/reactivex/ObservableConverter;", "(Lio/reactivex/Observable;Lio/reactivex/ObservableConverter;)Ljava/lang/Object;", "subscribeChangeWithNotify", "", "Lcom/bytedance/live/datacontext/IMutableNonNull;", "notify", "Lcom/bytedance/live/datacontext/IMutableNullable;", "subscribeOnErrorNoOp", "Lio/reactivex/Completable;", "onComplete", "Lkotlin/Function0;", "kotlin.jvm.PlatformType", "onNext", "subscribeOnErrorTrace", "takeUntil", "completable", "liveutility_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class k {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function1<Throwable, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f3500a = new d();

        d() {
            super(1);
        }

        public final void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "it");
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            return ab.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a^\u0012(\u0012&\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0004\u0012\u0002H\u0003 \u0004*\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u00020\u0002 \u0004*.\u0012(\u0012&\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0004\u0012\u0002H\u0003 \u0004*\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0003\u0012\u0004\u0012\u0002H\u0003\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u0001\"\u0004\b\u0000\u0010\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lio/reactivex/Observable;", "Lkotlin/Pair;", "T", "kotlin.jvm.PlatformType", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<V, T> implements Callable<ObservableSource<? extends T>> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Observable f3498a;

        c(Observable observable) {
            this.f3498a = observable;
        }

        @Override // java.util.concurrent.Callable
        public final Observable<kotlin.n<T, T>> call() {
            final w.d dVar = new w.d();
            dVar.a = null;
            return this.f3498a.map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.live.core.rxutils.k.c.1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final kotlin.n<T, T> apply(T t) {
                    kotlin.n<T, T> a2 = t.a(dVar.a, t);
                    dVar.a = t;
                    return a2;
                }
            }, Function.class, "com.byted.broadcast.lite"));
        }
    }

    public static final <T> Observable<kotlin.n<T, T>> a(Observable<T> observable) {
        kotlin.jvm.internal.l.d(observable, "$this$diff");
        Observable<kotlin.n<T, T>> defer = Observable.defer((Callable) ZeusTransformUtils.preCheckCast(new c(observable), Callable.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(defer, "Observable.defer {\n     …      ret\n        }\n    }");
        return defer;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0015\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/core/rxutils/RxUtilKt$observerOf$1", "Lcom/bytedance/android/live/core/rxutils/SimpleObserver;", "onNext", "", "t", "(Ljava/lang/Object;)V", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> extends SimpleObserver<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1 f3501a;

        e(Function1 function1) {
            this.f3501a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.core.rxutils.SimpleObserver
        public void onNext(T t) {
            this.f3501a.invoke(t);
        }
    }

    public static final <T> Observer<T> a(Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(function12, "f");
        return (Observer) ZeusTransformUtils.preCheckCast(new e(function12), Observer.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends kotlin.jvm.internal.m implements Function1<CharSequence, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f3502a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(TextView textView) {
            super(1);
            this.f3502a = textView;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((CharSequence) ZeusTransformUtils.preCheckCast(obj, CharSequence.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(CharSequence charSequence) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(charSequence2, "t");
            this.f3502a.setText(charSequence2);
        }
    }

    public static final Observer<CharSequence> a(TextView textView) {
        kotlin.jvm.internal.l.d(textView, "view");
        return a((Function1) ZeusTransformUtils.preCheckCast(new f(textView), Function1.class, "com.byted.broadcast.lite"));
    }

    public static final <S, T> Disposable a(Observable<S> observable, Observer<T> observer, Function1<? super S, ? extends T> function1) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(observable, "source");
        kotlin.jvm.internal.l.d(observer2, "target");
        kotlin.jvm.internal.l.d(function12, "transformer");
        Observer subscribeWith = observable.map((Function) ZeusTransformUtils.preCheckCast(new m(function12), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribeWith((Observer) ZeusTransformUtils.preCheckCast(new DisposableObserverDelegate(observer2, null, 2, null), Observer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribeWith, "source.map(transformer).…ObserverDelegate(target))");
        return (Disposable) ZeusTransformUtils.preCheckCast(subscribeWith, Disposable.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "", "kotlin.jvm.PlatformType", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f3493a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f3494b;

        b(long j, long j2) {
            this.f3493a = j;
            this.f3494b = j2;
        }

        /* compiled from: RxUtil.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/core/rxutils/RxUtilKt$countDownTimer$1$timer$1", "Landroid/os/CountDownTimer;", "onFinish", "", "onTick", "millisUntilFinished", "", "liveutility_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a extends CountDownTimer {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f3496a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ ObservableEmitter f3497b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar, ObservableEmitter observableEmitter, long j, long j2) {
                super(j, j2);
                ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
                this.f3496a = bVar;
                this.f3497b = observableEmitter2;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                this.f3497b.onNext(0L);
                this.f3497b.onComplete();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                this.f3497b.onNext(Long.valueOf(millisUntilFinished));
            }
        }

        public final void subscribe(ObservableEmitter<Long> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(observableEmitter2, "emitter");
            final a aVar = new a(this, observableEmitter2, this.f3493a, this.f3494b);
            observableEmitter2.setCancellable((Cancellable) ZeusTransformUtils.preCheckCast(new Cancellable() { // from class: com.bytedance.android.live.core.rxutils.k.b.1
                public final void cancel() {
                    a.this.cancel();
                }
            }, Cancellable.class, "com.byted.broadcast.lite"));
            aVar.start();
        }
    }

    public static final Observable<Long> a(long j, long j2) {
        Observable<Long> create = Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new b(j, j2), ObservableOnSubscribe.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(create, "Observable.create<Long> …      timer.start()\n    }");
        return create;
    }

    public static final Function1<Throwable, ab> a() {
        return (Function1) ZeusTransformUtils.preCheckCast(d.f3500a, Function1.class, "com.byted.broadcast.lite");
    }

    public static final <T> Disposable a(Observable<T> observable, Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(observable, "$this$subscribeOnErrorNoOp");
        kotlin.jvm.internal.l.d(function12, "onNext");
        Consumer consumer = (Consumer) ZeusTransformUtils.preCheckCast(new l(function12), Consumer.class, "com.byted.broadcast.lite");
        Function1<Throwable, ab> a2 = a();
        if (a2 != null) {
            a2 = new l(a2);
        }
        return observable.subscribe(consumer, (Consumer) ZeusTransformUtils.preCheckCast(a2, Consumer.class, "com.byted.broadcast.lite"));
    }

    public static final <T> Disposable a(Single<T> single, Function1<? super T, ab> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(single, "$this$subscribeOnErrorNoOp");
        kotlin.jvm.internal.l.d(function12, "onNext");
        Consumer consumer = (Consumer) ZeusTransformUtils.preCheckCast(new l(function12), Consumer.class, "com.byted.broadcast.lite");
        Function1<Throwable, ab> a2 = a();
        if (a2 != null) {
            a2 = new l(a2);
        }
        Disposable subscribe = single.subscribe(consumer, (Consumer) ZeusTransformUtils.preCheckCast(a2, Consumer.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(subscribe, "subscribe(onNext, getOnErrorNoOp())");
        return subscribe;
    }

    public static final <T> Observable<T> b(Observable<T> observable) {
        kotlin.jvm.internal.l.d(observable, "$this$observeOnUi");
        Observable<T> observeOn = observable.observeOn(AndroidSchedulers.mainThread());
        kotlin.jvm.internal.l.b(observeOn, "observeOn(AndroidSchedulers.mainThread())");
        return observeOn;
    }

    public static final <T extends Disposable> T a(T t, CompositeDisposable compositeDisposable) {
        T t2 = (T) ZeusTransformUtils.wrapperContextForParams(t, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(t2, "$this$bind");
        kotlin.jvm.internal.l.d(compositeDisposable, "cd");
        compositeDisposable.add(t2);
        return t2;
    }

    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroidx/fragment/app/DialogFragment;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function1<DialogFragment, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3492a = new a();

        a() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((DialogFragment) ZeusTransformUtils.preCheckCast(obj, DialogFragment.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(DialogFragment dialogFragment) {
            if (dialogFragment != null) {
                dialogFragment.dismissAllowingStateLoss();
            }
        }
    }

    public static final WeakDisposable<DialogFragment> a(DialogFragment dialogFragment) {
        return new WeakDisposable<>(dialogFragment, (Function1) ZeusTransformUtils.preCheckCast(a.f3492a, Function1.class, "com.byted.broadcast.lite"));
    }
}
