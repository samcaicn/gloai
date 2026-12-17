package com.bytedance.android.live.core.rxutils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: RxCompat.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J=\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0000\u0010\u00062\"\u0010\u0007\u001a\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\t0\b\"\n\u0012\u0006\b\u0001\u0012\u0002H\u00060\tH\u0007¢\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0004\"\u0004\b\u0000\u0010\u0006H\u0007R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/core/rxutils/ObservableCompat;", "", "()V", "OBSERVABLE_NEVER_INSTANCE", "Lio/reactivex/Observable;", "ambArray", "T", "sources", "", "Lio/reactivex/ObservableSource;", "([Lio/reactivex/ObservableSource;)Lio/reactivex/Observable;", "interval", "", "period", "unit", "Ljava/util/concurrent/TimeUnit;", "scheduler", "Lio/reactivex/Scheduler;", "initialDelay", "never", "ObservableNever", "liveutility_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.rxutils.ObservableCompat, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ObservableCompat {

    /* renamed from: a, reason: collision with root package name */
    public static final ObservableCompat f3484a = new ObservableCompat();

    /* renamed from: b, reason: collision with root package name */
    private static final Observable<Object> f3485b = (Observable) ZeusTransformUtils.preCheckCast(new a(), Observable.class, "com.byted.broadcast.lite");

    private ObservableCompat() {
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Long> a(long j, long j2, TimeUnit timeUnit) {
        kotlin.jvm.internal.l.d(timeUnit, "unit");
        Scheduler computation = Schedulers.computation();
        kotlin.jvm.internal.l.b(computation, "Schedulers.computation()");
        return a(j, j2, timeUnit, computation);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<Long> a(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        kotlin.jvm.internal.l.d(timeUnit, "unit");
        kotlin.jvm.internal.l.d(scheduler, "scheduler");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        Observable<Long> onAssembly = RxJavaPlugins.onAssembly((Observable) ZeusTransformUtils.preCheckCast(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, scheduler), Observable.class, "com.byted.broadcast.lite"));
        kotlin.jvm.internal.l.b(onAssembly, "RxJavaPlugins.onAssembly…eriod), unit, scheduler))");
        return onAssembly;
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<Long> a(long j, TimeUnit timeUnit) {
        kotlin.jvm.internal.l.d(timeUnit, "unit");
        Scheduler computation = Schedulers.computation();
        kotlin.jvm.internal.l.b(computation, "Schedulers.computation()");
        return a(j, j, timeUnit, computation);
    }

    /* compiled from: RxCompat.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u0007H\u0014¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/core/rxutils/ObservableCompat$ObservableNever;", "Lio/reactivex/Observable;", "", "()V", "subscribeActual", "", "observer", "Lio/reactivex/Observer;", "liveutility_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.rxutils.ObservableCompat$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a extends Observable<Object> {
        public void subscribeActual(Observer<? super Object> observer) {
            Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(observer2, "observer");
            observer2.onSubscribe((Disposable) ZeusTransformUtils.preCheckCast(EmptyDisposable.NEVER, Disposable.class, "com.byted.broadcast.lite"));
        }
    }
}
