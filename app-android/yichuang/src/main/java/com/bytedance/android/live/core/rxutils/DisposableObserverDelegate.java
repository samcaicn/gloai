package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;

/* compiled from: RxUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u00032\b\u0012\u0004\u0012\u00020\u00030\u0004B#\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\t\u0010\r\u001a\u00020\bH\u0096\u0001J\u0013\u0010\u000e\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u0096\u0001J\u0018\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\u000f\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0003H\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/rxutils/DisposableObserverDelegate;", "T", "Lio/reactivex/Observer;", "Lio/reactivex/disposables/Disposable;", "Ljava/util/concurrent/atomic/AtomicReference;", "downstream", "doOnDispose", "Lkotlin/Function0;", "", "(Lio/reactivex/Observer;Lkotlin/jvm/functions/Function0;)V", "dispose", "isDisposed", "", "onComplete", "onError", "p0", "", "onNext", "(Ljava/lang/Object;)V", "onSubscribe", "d", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.rxutils.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DisposableObserverDelegate<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {

    /* renamed from: a, reason: collision with root package name */
    private final Observer<T> f3481a;

    /* renamed from: b, reason: collision with root package name */
    private final Function0<ab> f3482b;

    public void onComplete() {
        this.f3481a.onComplete();
    }

    public void onError(Throwable p0) {
        kotlin.jvm.internal.l.d(p0, "p0");
        this.f3481a.onError(p0);
    }

    public void onNext(T p0) {
        this.f3481a.onNext(p0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RxUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "T", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.rxutils.e$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class AnonymousClass1 extends kotlin.jvm.internal.m implements Function0<ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final AnonymousClass1 f3483a = new AnonymousClass1();

        AnonymousClass1() {
            super(0);
        }

        public final void a() {
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }
    }

    public /* synthetic */ DisposableObserverDelegate(Observer observer, Function0 function0, int i, kotlin.jvm.internal.g gVar) {
        this((Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (Function0) ZeusTransformUtils.preCheckCast(AnonymousClass1.f3483a, Function0.class, "com.byted.broadcast.lite") : (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite"));
    }

    public DisposableObserverDelegate(Observer<T> observer, Function0<ab> function0) {
        Observer<T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(observer2, "downstream");
        kotlin.jvm.internal.l.d(function02, "doOnDispose");
        this.f3481a = observer2;
        this.f3482b = function02;
    }

    public void onSubscribe(Disposable d) {
        Disposable disposable = (Disposable) ZeusTransformUtils.wrapperContextForParams(d, Disposable.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(disposable, "d");
        if (!compareAndSet(null, disposable)) {
            disposable.dispose();
        } else {
            this.f3481a.onSubscribe(disposable);
        }
    }

    public boolean isDisposed() {
        return ((Disposable) ZeusTransformUtils.preCheckCast(get(), Disposable.class, "com.byted.broadcast.lite")) == DisposableHelper.DISPOSED;
    }

    public void dispose() {
        Disposable disposable;
        Disposable disposable2 = DisposableHelper.DISPOSED;
        if (((Disposable) ZeusTransformUtils.preCheckCast(get(), Disposable.class, "com.byted.broadcast.lite")) == disposable2 || (disposable = (Disposable) ZeusTransformUtils.preCheckCast(getAndSet(disposable2), Disposable.class, "com.byted.broadcast.lite")) == disposable2) {
            return;
        }
        if (disposable != null) {
            disposable.dispose();
        }
        this.f3482b.invoke();
    }
}
