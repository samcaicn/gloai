package com.bytedance.android.livesdk.utils.c;

import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableBufferTimed;
import io.reactivex.internal.operators.observable.ObservableDistinct;
import io.reactivex.internal.operators.observable.ObservableInterval;
import io.reactivex.internal.operators.observable.ObservableIntervalRange;
import io.reactivex.internal.operators.observable.ObservableRetryPredicate;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.internal.util.ArrayListSupplier;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: ObservableWapper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b<T> {
    private Observable<T> a;

    private b(Observable<T> observable) {
        this.a = observable;
    }

    public static <T> b<T> a(Observable<T> observable) {
        return new b<>(observable);
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> a(long j, long j2, TimeUnit timeUnit) {
        return a(j, j2, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> a(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableInterval(Math.max(0L, j), Math.max(0L, j2), timeUnit, scheduler));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> a(long j, TimeUnit timeUnit) {
        return a(j, j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> a(long j) {
        return a(j, Functions.alwaysTrue());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> a(long j, Predicate<? super Throwable> predicate) {
        Predicate predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (j < 0) {
            throw new IllegalArgumentException("times >= 0 required but it was " + j);
        }
        ObjectHelper.requireNonNull(predicate2, "predicate is null");
        return RxJavaPlugins.onAssembly(new ObservableRetryPredicate(this.a, j, predicate2));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> a(Function<Observable<Throwable>, ObservableSource<?>> function) {
        return RxJavaPlugins.onAssembly(new ObservableRetryWhen(this.a, (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final Observable<T> a() {
        return (Observable) ZeusTransformUtils.preCheckCast(JavaCalls.callMethod(JavaCalls.callStaticMethod("io.reactivex.internal.operators.observable.ObservablePublish", "create", this.a), "refCount", new Object[0]), Observable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<T> b(Function<? super T, K> function) {
        return a((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Functions.createHashSet());
    }

    @SchedulerSupport("none")
    @CheckReturnValue
    public final <K> Observable<T> a(Function<? super T, K> function, Callable<? extends Collection<? super K>> callable) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ObjectHelper.requireNonNull(function2, "keySelector is null");
        ObjectHelper.requireNonNull(callable2, "collectionSupplier is null");
        return RxJavaPlugins.onAssembly(new ObservableDistinct(this.a, function2, callable2));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public static Observable<Long> a(long j, long j2, long j3, long j4, TimeUnit timeUnit) {
        return a(j, j2, j3, j4, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public static Observable<Long> a(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        if (j2 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j2);
        }
        if (j2 == 0) {
            return Observable.empty().delay(j3, timeUnit, scheduler);
        }
        long j5 = j + (j2 - 1);
        if (j > 0 && j5 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new ObservableIntervalRange(j, j5, Math.max(0L, j3), Math.max(0L, j4), timeUnit, scheduler));
    }

    @SchedulerSupport("io.reactivex:computation")
    @CheckReturnValue
    public final Observable<List<T>> b(long j, TimeUnit timeUnit) {
        return a(j, timeUnit, Schedulers.computation(), CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final Observable<List<T>> a(long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return (Observable<List<T>>) a(j, timeUnit, scheduler, i, (Callable) ArrayListSupplier.asCallable(), false);
    }

    @SchedulerSupport("custom")
    @CheckReturnValue
    public final <U extends Collection<? super T>> Observable<U> a(long j, TimeUnit timeUnit, Scheduler scheduler, int i, Callable<U> callable, boolean z) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        ObjectHelper.requireNonNull(callable2, "bufferSupplier is null");
        ObjectHelper.verifyPositive(i, "count");
        return RxJavaPlugins.onAssembly(new ObservableBufferTimed(this.a, j, j, timeUnit, scheduler, callable2, i, z));
    }
}
