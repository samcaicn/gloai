package io.reactivex;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.functions.Function4;
import io.reactivex.functions.Function5;
import io.reactivex.functions.Function6;
import io.reactivex.functions.Function7;
import io.reactivex.functions.Function8;
import io.reactivex.functions.Function9;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.FuseToMaybe;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.observers.BiConsumerSingleObserver;
import io.reactivex.internal.observers.BlockingMultiObserver;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.observers.FutureSingleObserver;
import io.reactivex.internal.operators.completable.CompletableFromSingle;
import io.reactivex.internal.operators.completable.CompletableToFlowable;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.operators.flowable.FlowableConcatMapPublisher;
import io.reactivex.internal.operators.flowable.FlowableFlatMapPublisher;
import io.reactivex.internal.operators.flowable.FlowableSingleSingle;
import io.reactivex.internal.operators.maybe.MaybeFilterSingle;
import io.reactivex.internal.operators.maybe.MaybeFromSingle;
import io.reactivex.internal.operators.mixed.SingleFlatMapObservable;
import io.reactivex.internal.operators.observable.ObservableConcatMap;
import io.reactivex.internal.operators.observable.ObservableSingleSingle;
import io.reactivex.internal.operators.single.SingleAmb;
import io.reactivex.internal.operators.single.SingleCache;
import io.reactivex.internal.operators.single.SingleContains;
import io.reactivex.internal.operators.single.SingleCreate;
import io.reactivex.internal.operators.single.SingleDefer;
import io.reactivex.internal.operators.single.SingleDelay;
import io.reactivex.internal.operators.single.SingleDelayWithCompletable;
import io.reactivex.internal.operators.single.SingleDelayWithObservable;
import io.reactivex.internal.operators.single.SingleDelayWithPublisher;
import io.reactivex.internal.operators.single.SingleDelayWithSingle;
import io.reactivex.internal.operators.single.SingleDematerialize;
import io.reactivex.internal.operators.single.SingleDetach;
import io.reactivex.internal.operators.single.SingleDoAfterSuccess;
import io.reactivex.internal.operators.single.SingleDoAfterTerminate;
import io.reactivex.internal.operators.single.SingleDoFinally;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import io.reactivex.internal.operators.single.SingleDoOnError;
import io.reactivex.internal.operators.single.SingleDoOnEvent;
import io.reactivex.internal.operators.single.SingleDoOnSubscribe;
import io.reactivex.internal.operators.single.SingleDoOnSuccess;
import io.reactivex.internal.operators.single.SingleEquals;
import io.reactivex.internal.operators.single.SingleError;
import io.reactivex.internal.operators.single.SingleFlatMap;
import io.reactivex.internal.operators.single.SingleFlatMapCompletable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableFlowable;
import io.reactivex.internal.operators.single.SingleFlatMapIterableObservable;
import io.reactivex.internal.operators.single.SingleFlatMapMaybe;
import io.reactivex.internal.operators.single.SingleFlatMapPublisher;
import io.reactivex.internal.operators.single.SingleFromCallable;
import io.reactivex.internal.operators.single.SingleFromPublisher;
import io.reactivex.internal.operators.single.SingleFromUnsafeSource;
import io.reactivex.internal.operators.single.SingleHide;
import io.reactivex.internal.operators.single.SingleInternalHelper;
import io.reactivex.internal.operators.single.SingleJust;
import io.reactivex.internal.operators.single.SingleLift;
import io.reactivex.internal.operators.single.SingleMap;
import io.reactivex.internal.operators.single.SingleMaterialize;
import io.reactivex.internal.operators.single.SingleNever;
import io.reactivex.internal.operators.single.SingleObserveOn;
import io.reactivex.internal.operators.single.SingleOnErrorReturn;
import io.reactivex.internal.operators.single.SingleResumeNext;
import io.reactivex.internal.operators.single.SingleSubscribeOn;
import io.reactivex.internal.operators.single.SingleTakeUntil;
import io.reactivex.internal.operators.single.SingleTimeout;
import io.reactivex.internal.operators.single.SingleTimer;
import io.reactivex.internal.operators.single.SingleToFlowable;
import io.reactivex.internal.operators.single.SingleToObservable;
import io.reactivex.internal.operators.single.SingleUnsubscribeOn;
import io.reactivex.internal.operators.single.SingleUsing;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.internal.operators.single.SingleZipIterable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.TestObserver;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Schedulers;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.a.b;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class Single<T> implements SingleSource<T> {
    public abstract void subscribeActual(SingleObserver<? super T> singleObserver);

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> amb(Iterable<? extends SingleSource<? extends T>> iterable) {
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(iterable2, "sources is null");
        return RxJavaPlugins.onAssembly(new SingleAmb(null, iterable2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> ambArray(SingleSource<? extends T>... singleSourceArr) {
        if (singleSourceArr.length == 0) {
            return error(SingleInternalHelper.emptyThrower());
        }
        if (singleSourceArr.length == 1) {
            return wrap(singleSourceArr[0]);
        }
        return RxJavaPlugins.onAssembly(new SingleAmb(singleSourceArr, null));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(Iterable<? extends SingleSource<? extends T>> iterable) {
        return concat(Flowable.fromIterable((Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Observable<T> concat(ObservableSource<? extends SingleSource<? extends T>> observableSource) {
        ObservableSource observableSource2 = (ObservableSource) ZeusTransformUtils.wrapperContextForParams(observableSource, ObservableSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(observableSource2, "sources is null");
        return RxJavaPlugins.onAssembly(new ObservableConcatMap(observableSource2, SingleInternalHelper.toObservable(), 2, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(b<? extends SingleSource<? extends T>> bVar) {
        return concat((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"), 2);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(b<? extends SingleSource<? extends T>> bVar, int i) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "sources is null");
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new FlowableConcatMapPublisher(bVar2, SingleInternalHelper.toFlowable(), i, ErrorMode.IMMEDIATE));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        SingleSource singleSource3 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource3, "source1 is null");
        ObjectHelper.requireNonNull(singleSource4, "source2 is null");
        return concat(Flowable.fromArray(singleSource3, singleSource4));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource4, "source1 is null");
        ObjectHelper.requireNonNull(singleSource5, "source2 is null");
        ObjectHelper.requireNonNull(singleSource6, "source3 is null");
        return concat(Flowable.fromArray(singleSource4, singleSource5, singleSource6));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concat(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource5, "source1 is null");
        ObjectHelper.requireNonNull(singleSource6, "source2 is null");
        ObjectHelper.requireNonNull(singleSource7, "source3 is null");
        ObjectHelper.requireNonNull(singleSource8, "source4 is null");
        return concat(Flowable.fromArray(singleSource5, singleSource6, singleSource7, singleSource8));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatArray(SingleSource<? extends T>... singleSourceArr) {
        return RxJavaPlugins.onAssembly(new FlowableConcatMap(Flowable.fromArray(singleSourceArr), SingleInternalHelper.toFlowable(), 2, ErrorMode.BOUNDARY));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatArrayEager(SingleSource<? extends T>... singleSourceArr) {
        return Flowable.fromArray(singleSourceArr).concatMapEager(SingleInternalHelper.toFlowable());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(b<? extends SingleSource<? extends T>> bVar) {
        return Flowable.fromPublisher((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite")).concatMapEager(SingleInternalHelper.toFlowable());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> concatEager(Iterable<? extends SingleSource<? extends T>> iterable) {
        return Flowable.fromIterable((Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite")).concatMapEager(SingleInternalHelper.toFlowable());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> create(SingleOnSubscribe<T> singleOnSubscribe) {
        SingleOnSubscribe singleOnSubscribe2 = (SingleOnSubscribe) ZeusTransformUtils.wrapperContextForParams(singleOnSubscribe, SingleOnSubscribe.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleOnSubscribe2, "source is null");
        return RxJavaPlugins.onAssembly(new SingleCreate(singleOnSubscribe2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> defer(Callable<? extends SingleSource<? extends T>> callable) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "singleSupplier is null");
        return RxJavaPlugins.onAssembly(new SingleDefer(callable2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> error(Callable<? extends Throwable> callable) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "errorSupplier is null");
        return RxJavaPlugins.onAssembly(new SingleError(callable2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> error(Throwable th) {
        ObjectHelper.requireNonNull(th, "error is null");
        return error((Callable<? extends Throwable>) Functions.justCallable(th));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> fromCallable(Callable<? extends T> callable) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "callable is null");
        return RxJavaPlugins.onAssembly(new SingleFromCallable(callable2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future) {
        return toSingle(Flowable.fromFuture((Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        return toSingle(Flowable.fromFuture((Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite"), j, timeUnit));
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return toSingle(Flowable.fromFuture((Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite"), j, timeUnit, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public static <T> Single<T> fromFuture(Future<? extends T> future, Scheduler scheduler) {
        return toSingle(Flowable.fromFuture((Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite"), scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.UNBOUNDED_IN)
    @CheckReturnValue
    public static <T> Single<T> fromPublisher(b<? extends T> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "publisher is null");
        return RxJavaPlugins.onAssembly(new SingleFromPublisher(bVar2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> fromObservable(ObservableSource<? extends T> observableSource) {
        ObservableSource observableSource2 = (ObservableSource) ZeusTransformUtils.wrapperContextForParams(observableSource, ObservableSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(observableSource2, "observableSource is null");
        return RxJavaPlugins.onAssembly(new ObservableSingleSingle(observableSource2, null));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> just(T t) {
        ObjectHelper.requireNonNull(t, "value is null");
        return RxJavaPlugins.onAssembly(new SingleJust(t));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(Iterable<? extends SingleSource<? extends T>> iterable) {
        return merge(Flowable.fromIterable((Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(b<? extends SingleSource<? extends T>> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableFlatMapPublisher(bVar2, SingleInternalHelper.toFlowable(), false, Integer.MAX_VALUE, Flowable.bufferSize()));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> merge(SingleSource<? extends SingleSource<? extends T>> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "source is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMap(singleSource2, Functions.identity()));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        SingleSource singleSource3 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource3, "source1 is null");
        ObjectHelper.requireNonNull(singleSource4, "source2 is null");
        return merge(Flowable.fromArray(singleSource3, singleSource4));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource4, "source1 is null");
        ObjectHelper.requireNonNull(singleSource5, "source2 is null");
        ObjectHelper.requireNonNull(singleSource6, "source3 is null");
        return merge(Flowable.fromArray(singleSource4, singleSource5, singleSource6));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> merge(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource5, "source1 is null");
        ObjectHelper.requireNonNull(singleSource6, "source2 is null");
        ObjectHelper.requireNonNull(singleSource7, "source3 is null");
        ObjectHelper.requireNonNull(singleSource8, "source4 is null");
        return merge(Flowable.fromArray(singleSource5, singleSource6, singleSource7, singleSource8));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(Iterable<? extends SingleSource<? extends T>> iterable) {
        return mergeDelayError(Flowable.fromIterable((Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(b<? extends SingleSource<? extends T>> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "sources is null");
        return RxJavaPlugins.onAssembly(new FlowableFlatMapPublisher(bVar2, SingleInternalHelper.toFlowable(), true, Integer.MAX_VALUE, Flowable.bufferSize()));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        SingleSource singleSource3 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource3, "source1 is null");
        ObjectHelper.requireNonNull(singleSource4, "source2 is null");
        return mergeDelayError(Flowable.fromArray(singleSource3, singleSource4));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3) {
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource4, "source1 is null");
        ObjectHelper.requireNonNull(singleSource5, "source2 is null");
        ObjectHelper.requireNonNull(singleSource6, "source3 is null");
        return mergeDelayError(Flowable.fromArray(singleSource4, singleSource5, singleSource6));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public static <T> Flowable<T> mergeDelayError(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2, SingleSource<? extends T> singleSource3, SingleSource<? extends T> singleSource4) {
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource5, "source1 is null");
        ObjectHelper.requireNonNull(singleSource6, "source2 is null");
        ObjectHelper.requireNonNull(singleSource7, "source3 is null");
        ObjectHelper.requireNonNull(singleSource8, "source4 is null");
        return mergeDelayError(Flowable.fromArray(singleSource5, singleSource6, singleSource7, singleSource8));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> never() {
        return RxJavaPlugins.onAssembly(SingleNever.INSTANCE);
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit) {
        return timer(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public static Single<Long> timer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleTimer(j, timeUnit, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<Boolean> equals(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        SingleSource singleSource3 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource3, "first is null");
        ObjectHelper.requireNonNull(singleSource4, "second is null");
        return RxJavaPlugins.onAssembly(new SingleEquals(singleSource3, singleSource4));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> unsafeCreate(SingleSource<T> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "onSubscribe is null");
        if (ZeusTransformUtils.instanceOf(singleSource2, Single.class)) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return RxJavaPlugins.onAssembly(new SingleFromUnsafeSource(singleSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer) {
        return using((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite"), (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), true);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T, U> Single<T> using(Callable<U> callable, Function<? super U, ? extends SingleSource<? extends T>> function, Consumer<? super U> consumer, boolean z) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "resourceSupplier is null");
        ObjectHelper.requireNonNull(function2, "singleFunction is null");
        ObjectHelper.requireNonNull(consumer2, "disposer is null");
        return RxJavaPlugins.onAssembly(new SingleUsing(callable2, function2, consumer2, z));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T> Single<T> wrap(SingleSource<T> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "source is null");
        if (ZeusTransformUtils.instanceOf(singleSource2, Single.class)) {
            return RxJavaPlugins.onAssembly((Single) ZeusTransformUtils.preCheckCast(singleSource2, Single.class, "com.byted.broadcast.lite"));
        }
        return RxJavaPlugins.onAssembly(new SingleFromUnsafeSource(singleSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T, R> Single<R> zip(Iterable<? extends SingleSource<? extends T>> iterable, Function<? super Object[], ? extends R> function) {
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "zipper is null");
        ObjectHelper.requireNonNull(iterable2, "sources is null");
        return RxJavaPlugins.onAssembly(new SingleZipIterable(iterable2, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, BiFunction<? super T1, ? super T2, ? extends R> biFunction) {
        SingleSource singleSource3 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource3, "source1 is null");
        ObjectHelper.requireNonNull(singleSource4, "source2 is null");
        return zipArray(Functions.toFunction(biFunction2), singleSource3, singleSource4);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, Function3<? super T1, ? super T2, ? super T3, ? extends R> function3) {
        SingleSource singleSource4 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        Function3 function32 = (Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource4, "source1 is null");
        ObjectHelper.requireNonNull(singleSource5, "source2 is null");
        ObjectHelper.requireNonNull(singleSource6, "source3 is null");
        return zipArray(Functions.toFunction(function32), singleSource4, singleSource5, singleSource6);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, Function4<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> function4) {
        SingleSource singleSource5 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        Function4 function42 = (Function4) ZeusTransformUtils.wrapperContextForParams(function4, Function4.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource5, "source1 is null");
        ObjectHelper.requireNonNull(singleSource6, "source2 is null");
        ObjectHelper.requireNonNull(singleSource7, "source3 is null");
        ObjectHelper.requireNonNull(singleSource8, "source4 is null");
        return zipArray(Functions.toFunction(function42), singleSource5, singleSource6, singleSource7, singleSource8);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, Function5<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> function5) {
        SingleSource singleSource6 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource9 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource10 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource5, SingleSource.class, "com.byted.broadcast.lite");
        Function5 function52 = (Function5) ZeusTransformUtils.wrapperContextForParams(function5, Function5.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource6, "source1 is null");
        ObjectHelper.requireNonNull(singleSource7, "source2 is null");
        ObjectHelper.requireNonNull(singleSource8, "source3 is null");
        ObjectHelper.requireNonNull(singleSource9, "source4 is null");
        ObjectHelper.requireNonNull(singleSource10, "source5 is null");
        return zipArray(Functions.toFunction(function52), singleSource6, singleSource7, singleSource8, singleSource9, singleSource10);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, Function6<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> function6) {
        SingleSource singleSource7 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource9 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource10 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource11 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource5, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource12 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource6, SingleSource.class, "com.byted.broadcast.lite");
        Function6 function62 = (Function6) ZeusTransformUtils.wrapperContextForParams(function6, Function6.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource7, "source1 is null");
        ObjectHelper.requireNonNull(singleSource8, "source2 is null");
        ObjectHelper.requireNonNull(singleSource9, "source3 is null");
        ObjectHelper.requireNonNull(singleSource10, "source4 is null");
        ObjectHelper.requireNonNull(singleSource11, "source5 is null");
        ObjectHelper.requireNonNull(singleSource12, "source6 is null");
        return zipArray(Functions.toFunction(function62), singleSource7, singleSource8, singleSource9, singleSource10, singleSource11, singleSource12);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, Function7<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> function7) {
        SingleSource singleSource8 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource9 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource10 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource11 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource12 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource5, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource13 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource6, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource14 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource7, SingleSource.class, "com.byted.broadcast.lite");
        Function7 function72 = (Function7) ZeusTransformUtils.wrapperContextForParams(function7, Function7.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource8, "source1 is null");
        ObjectHelper.requireNonNull(singleSource9, "source2 is null");
        ObjectHelper.requireNonNull(singleSource10, "source3 is null");
        ObjectHelper.requireNonNull(singleSource11, "source4 is null");
        ObjectHelper.requireNonNull(singleSource12, "source5 is null");
        ObjectHelper.requireNonNull(singleSource13, "source6 is null");
        ObjectHelper.requireNonNull(singleSource14, "source7 is null");
        return zipArray(Functions.toFunction(function72), singleSource8, singleSource9, singleSource10, singleSource11, singleSource12, singleSource13, singleSource14);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, Function8<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> function8) {
        SingleSource singleSource9 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource10 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource11 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource12 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource13 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource5, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource14 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource6, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource15 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource7, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource16 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource8, SingleSource.class, "com.byted.broadcast.lite");
        Function8 function82 = (Function8) ZeusTransformUtils.wrapperContextForParams(function8, Function8.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource9, "source1 is null");
        ObjectHelper.requireNonNull(singleSource10, "source2 is null");
        ObjectHelper.requireNonNull(singleSource11, "source3 is null");
        ObjectHelper.requireNonNull(singleSource12, "source4 is null");
        ObjectHelper.requireNonNull(singleSource13, "source5 is null");
        ObjectHelper.requireNonNull(singleSource14, "source6 is null");
        ObjectHelper.requireNonNull(singleSource15, "source7 is null");
        ObjectHelper.requireNonNull(singleSource16, "source8 is null");
        return zipArray(Functions.toFunction(function82), singleSource9, singleSource10, singleSource11, singleSource12, singleSource13, singleSource14, singleSource15, singleSource16);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> Single<R> zip(SingleSource<? extends T1> singleSource, SingleSource<? extends T2> singleSource2, SingleSource<? extends T3> singleSource3, SingleSource<? extends T4> singleSource4, SingleSource<? extends T5> singleSource5, SingleSource<? extends T6> singleSource6, SingleSource<? extends T7> singleSource7, SingleSource<? extends T8> singleSource8, SingleSource<? extends T9> singleSource9, Function9<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> function9) {
        SingleSource singleSource10 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource11 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource2, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource12 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource3, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource13 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource4, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource14 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource5, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource15 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource6, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource16 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource7, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource17 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource8, SingleSource.class, "com.byted.broadcast.lite");
        SingleSource singleSource18 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource9, SingleSource.class, "com.byted.broadcast.lite");
        Function9 function92 = (Function9) ZeusTransformUtils.wrapperContextForParams(function9, Function9.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource10, "source1 is null");
        ObjectHelper.requireNonNull(singleSource11, "source2 is null");
        ObjectHelper.requireNonNull(singleSource12, "source3 is null");
        ObjectHelper.requireNonNull(singleSource13, "source4 is null");
        ObjectHelper.requireNonNull(singleSource14, "source5 is null");
        ObjectHelper.requireNonNull(singleSource15, "source6 is null");
        ObjectHelper.requireNonNull(singleSource16, "source7 is null");
        ObjectHelper.requireNonNull(singleSource17, "source8 is null");
        ObjectHelper.requireNonNull(singleSource18, "source9 is null");
        return zipArray(Functions.toFunction(function92), singleSource10, singleSource11, singleSource12, singleSource13, singleSource14, singleSource15, singleSource16, singleSource17, singleSource18);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public static <T, R> Single<R> zipArray(Function<? super Object[], ? extends R> function, SingleSource<? extends T>... singleSourceArr) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "zipper is null");
        ObjectHelper.requireNonNull(singleSourceArr, "sources is null");
        if (singleSourceArr.length == 0) {
            return error(new NoSuchElementException());
        }
        return RxJavaPlugins.onAssembly(new SingleZipArray(singleSourceArr, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> ambWith(SingleSource<? extends T> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "other is null");
        return ambArray(this, singleSource2);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> R as(SingleConverter<T, ? extends R> singleConverter) {
        return (R) ((SingleConverter) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((SingleConverter) ZeusTransformUtils.wrapperContextForParams(singleConverter, SingleConverter.class, "com.byted.broadcast.lite"), "converter is null"), SingleConverter.class, "com.byted.broadcast.lite")).apply(this);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> hide() {
        return RxJavaPlugins.onAssembly(new SingleHide(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Single<R> compose(SingleTransformer<? super T, ? extends R> singleTransformer) {
        return wrap(((SingleTransformer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((SingleTransformer) ZeusTransformUtils.wrapperContextForParams(singleTransformer, SingleTransformer.class, "com.byted.broadcast.lite"), "transformer is null"), SingleTransformer.class, "com.byted.broadcast.lite")).apply(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> cache() {
        return RxJavaPlugins.onAssembly(new SingleCache(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <U> Single<U> cast(Class<? extends U> cls) {
        ObjectHelper.requireNonNull(cls, "clazz is null");
        return (Single<U>) map(Functions.castFunction(cls));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> concatWith(SingleSource<? extends T> singleSource) {
        return concat(this, (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit) {
        return delay(j, timeUnit, Schedulers.computation(), false);
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, boolean z) {
        return delay(j, timeUnit, Schedulers.computation(), z);
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delay(j, timeUnit, scheduler, false);
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> delay(long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleDelay(this, j, timeUnit, scheduler, z));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> delaySubscription(CompletableSource completableSource) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(completableSource2, "other is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithCompletable(this, completableSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(SingleSource<U> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "other is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithSingle(this, singleSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(ObservableSource<U> observableSource) {
        ObservableSource observableSource2 = (ObservableSource) ZeusTransformUtils.wrapperContextForParams(observableSource, ObservableSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(observableSource2, "other is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithObservable(this, observableSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <U> Single<T> delaySubscription(b<U> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "other is null");
        return RxJavaPlugins.onAssembly(new SingleDelayWithPublisher(this, bVar2));
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit) {
        return delaySubscription(j, timeUnit, Schedulers.computation());
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> delaySubscription(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return delaySubscription(Observable.timer(j, timeUnit, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Maybe<R> dematerialize(Function<? super T, Notification<R>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "selector is null");
        return RxJavaPlugins.onAssembly(new SingleDematerialize(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doAfterSuccess(Consumer<? super T> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "doAfterSuccess is null");
        return RxJavaPlugins.onAssembly(new SingleDoAfterSuccess(this, consumer2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doAfterTerminate(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new SingleDoAfterTerminate(this, action2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doFinally(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onFinally is null");
        return RxJavaPlugins.onAssembly(new SingleDoFinally(this, action2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doOnSubscribe(Consumer<? super Disposable> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnSubscribe(this, consumer2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doOnSuccess(Consumer<? super T> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onSuccess is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnSuccess(this, consumer2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doOnEvent(BiConsumer<? super T, ? super Throwable> biConsumer) {
        BiConsumer biConsumer2 = (BiConsumer) ZeusTransformUtils.wrapperContextForParams(biConsumer, BiConsumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(biConsumer2, "onEvent is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnEvent(this, biConsumer2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doOnError(Consumer<? super Throwable> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnError(this, consumer2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> doOnDispose(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onDispose is null");
        return RxJavaPlugins.onAssembly(new SingleDoOnDispose(this, action2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Maybe<T> filter(Predicate<? super T> predicate) {
        Predicate predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(predicate2, "predicate is null");
        return RxJavaPlugins.onAssembly(new MaybeFilterSingle(this, predicate2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Single<R> flatMap(Function<? super T, ? extends SingleSource<? extends R>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMap(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Maybe<R> flatMapMaybe(Function<? super T, ? extends MaybeSource<? extends R>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapMaybe(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <R> Flowable<R> flatMapPublisher(Function<? super T, ? extends b<? extends R>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapPublisher(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <U> Flowable<U> flattenAsFlowable(Function<? super T, ? extends Iterable<? extends U>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapIterableFlowable(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <U> Observable<U> flattenAsObservable(Function<? super T, ? extends Iterable<? extends U>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapIterableObservable(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Observable<R> flatMapObservable(Function<? super T, ? extends ObservableSource<? extends R>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapObservable(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Completable flatMapCompletable(Function<? super T, ? extends CompletableSource> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleFlatMapCompletable(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final T blockingGet() {
        BlockingMultiObserver blockingMultiObserver = new BlockingMultiObserver();
        subscribe(blockingMultiObserver);
        return (T) blockingMultiObserver.blockingGet();
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Single<R> lift(SingleOperator<? extends R, ? super T> singleOperator) {
        SingleOperator singleOperator2 = (SingleOperator) ZeusTransformUtils.wrapperContextForParams(singleOperator, SingleOperator.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleOperator2, "onLift is null");
        return RxJavaPlugins.onAssembly(new SingleLift(this, singleOperator2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> Single<R> map(Function<? super T, ? extends R> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        return RxJavaPlugins.onAssembly(new SingleMap(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<Notification<T>> materialize() {
        return RxJavaPlugins.onAssembly(new SingleMaterialize(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj) {
        return contains(obj, ObjectHelper.equalsPredicate());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<Boolean> contains(Object obj, BiPredicate<Object, Object> biPredicate) {
        BiPredicate biPredicate2 = (BiPredicate) ZeusTransformUtils.wrapperContextForParams(biPredicate, BiPredicate.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(obj, "value is null");
        ObjectHelper.requireNonNull(biPredicate2, "comparer is null");
        return RxJavaPlugins.onAssembly(new SingleContains(this, obj, biPredicate2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> mergeWith(SingleSource<? extends T> singleSource) {
        return merge(this, (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite"));
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> observeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleObserveOn(this, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> onErrorReturn(Function<Throwable, ? extends T> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "resumeFunction is null");
        return RxJavaPlugins.onAssembly(new SingleOnErrorReturn(this, function2, null));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> onErrorReturnItem(T t) {
        ObjectHelper.requireNonNull(t, "value is null");
        return RxJavaPlugins.onAssembly(new SingleOnErrorReturn(this, null, t));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Single<? extends T> single) {
        ObjectHelper.requireNonNull(single, "resumeSingleInCaseOfError is null");
        return onErrorResumeNext(Functions.justFunction(single));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> onErrorResumeNext(Function<? super Throwable, ? extends SingleSource<? extends T>> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "resumeFunctionInCaseOfError is null");
        return RxJavaPlugins.onAssembly(new SingleResumeNext(this, function2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> onTerminateDetach() {
        return RxJavaPlugins.onAssembly(new SingleDetach(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeat() {
        return toFlowable().repeat();
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeat(long j) {
        return toFlowable().repeat(j);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeatWhen(Function<? super Flowable<Object>, ? extends b<?>> function) {
        return toFlowable().repeatWhen((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> repeatUntil(BooleanSupplier booleanSupplier) {
        return toFlowable().repeatUntil((BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite"));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retry() {
        return toSingle(toFlowable().retry());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retry(long j) {
        return toSingle(toFlowable().retry(j));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retry(BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        return toSingle(toFlowable().retry((BiPredicate<? super Integer, ? super Throwable>) ZeusTransformUtils.wrapperContextForParams(biPredicate, BiPredicate.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retry(long j, Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().retry(j, (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retry(Predicate<? super Throwable> predicate) {
        return toSingle(toFlowable().retry((Predicate<? super Throwable>) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> retryWhen(Function<? super Flowable<Throwable>, ? extends b<?>> function) {
        return toSingle(toFlowable().retryWhen((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    public final Disposable subscribe() {
        return subscribe(Functions.emptyConsumer(), Functions.ON_ERROR_MISSING);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Disposable subscribe(BiConsumer<? super T, ? super Throwable> biConsumer) {
        BiConsumer biConsumer2 = (BiConsumer) ZeusTransformUtils.wrapperContextForParams(biConsumer, BiConsumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(biConsumer2, "onCallback is null");
        BiConsumerSingleObserver biConsumerSingleObserver = new BiConsumerSingleObserver(biConsumer2);
        subscribe(biConsumerSingleObserver);
        return biConsumerSingleObserver;
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer) {
        return subscribe((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite"), Functions.ON_ERROR_MISSING);
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Disposable subscribe(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2) {
        Consumer consumer3 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        Consumer consumer4 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer3, "onSuccess is null");
        ObjectHelper.requireNonNull(consumer4, "onError is null");
        ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(consumer3, consumer4);
        subscribe(consumerSingleObserver);
        return consumerSingleObserver;
    }

    @Override // io.reactivex.SingleSource
    @SchedulerSupport(SchedulerSupport.NONE)
    public final void subscribe(SingleObserver<? super T> singleObserver) {
        SingleObserver singleObserver2 = (SingleObserver) ZeusTransformUtils.wrapperContextForParams(singleObserver, SingleObserver.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleObserver2, "subscriber is null");
        SingleObserver<? super T> onSubscribe = RxJavaPlugins.onSubscribe(this, singleObserver2);
        ObjectHelper.requireNonNull(onSubscribe, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(onSubscribe);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <E extends SingleObserver<? super T>> E subscribeWith(E e2) {
        E e3 = (E) ZeusTransformUtils.wrapperContextForParams(e2, SingleObserver.class, "com.byted.broadcast.lite");
        subscribe(e3);
        return e3;
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> subscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleSubscribeOn(this, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Single<T> takeUntil(CompletableSource completableSource) {
        CompletableSource completableSource2 = (CompletableSource) ZeusTransformUtils.wrapperContextForParams(completableSource, CompletableSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(completableSource2, "other is null");
        return takeUntil(new CompletableToFlowable(completableSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final <E> Single<T> takeUntil(b<E> bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "other is null");
        return RxJavaPlugins.onAssembly(new SingleTakeUntil(this, bVar2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <E> Single<T> takeUntil(SingleSource<? extends E> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "other is null");
        return takeUntil(new SingleToFlowable(singleSource2));
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit) {
        return timeout0(j, timeUnit, Schedulers.computation(), null);
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler) {
        return timeout0(j, timeUnit, scheduler, null);
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        SingleSource<? extends T> singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "other is null");
        return timeout0(j, timeUnit, scheduler, singleSource2);
    }

    @SchedulerSupport(SchedulerSupport.COMPUTATION)
    @CheckReturnValue
    public final Single<T> timeout(long j, TimeUnit timeUnit, SingleSource<? extends T> singleSource) {
        SingleSource<? extends T> singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(singleSource2, "other is null");
        return timeout0(j, timeUnit, Schedulers.computation(), singleSource2);
    }

    private Single<T> timeout0(long j, TimeUnit timeUnit, Scheduler scheduler, SingleSource<? extends T> singleSource) {
        SingleSource singleSource2 = (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(timeUnit, "unit is null");
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleTimeout(this, j, timeUnit, scheduler, singleSource2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <R> R to(Function<? super Single<T>, R> function) {
        try {
            return (R) ((Function) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), "convert is null"), Function.class, "com.byted.broadcast.lite")).apply(this);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    @Deprecated
    public final Completable toCompletable() {
        return RxJavaPlugins.onAssembly(new CompletableFromSingle(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Completable ignoreElement() {
        return RxJavaPlugins.onAssembly(new CompletableFromSingle(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> toFlowable() {
        if (ZeusTransformUtils.instanceOf(this, FuseToFlowable.class)) {
            return ((FuseToFlowable) ZeusTransformUtils.preCheckCast(this, FuseToFlowable.class, "com.byted.broadcast.lite")).fuseToFlowable();
        }
        return RxJavaPlugins.onAssembly(new SingleToFlowable(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Future<T> toFuture() {
        return (Future) ZeusTransformUtils.preCheckCast(subscribeWith(new FutureSingleObserver()), Future.class, "com.byted.broadcast.lite");
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Maybe<T> toMaybe() {
        if (ZeusTransformUtils.instanceOf(this, FuseToMaybe.class)) {
            return ((FuseToMaybe) ZeusTransformUtils.preCheckCast(this, FuseToMaybe.class, "com.byted.broadcast.lite")).fuseToMaybe();
        }
        return RxJavaPlugins.onAssembly(new MaybeFromSingle(this));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final Observable<T> toObservable() {
        if (ZeusTransformUtils.instanceOf(this, FuseToObservable.class)) {
            return ((FuseToObservable) ZeusTransformUtils.preCheckCast(this, FuseToObservable.class, "com.byted.broadcast.lite")).fuseToObservable();
        }
        return RxJavaPlugins.onAssembly(new SingleToObservable(this));
    }

    @SchedulerSupport(SchedulerSupport.CUSTOM)
    @CheckReturnValue
    public final Single<T> unsubscribeOn(Scheduler scheduler) {
        ObjectHelper.requireNonNull(scheduler, "scheduler is null");
        return RxJavaPlugins.onAssembly(new SingleUnsubscribeOn(this, scheduler));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final <U, R> Single<R> zipWith(SingleSource<U> singleSource, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        return zip(this, (SingleSource) ZeusTransformUtils.wrapperContextForParams(singleSource, SingleSource.class, "com.byted.broadcast.lite"), (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite"));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final TestObserver<T> test() {
        TestObserver<T> testObserver = new TestObserver<>();
        subscribe(testObserver);
        return testObserver;
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @CheckReturnValue
    public final TestObserver<T> test(boolean z) {
        TestObserver<T> testObserver = new TestObserver<>();
        if (z) {
            testObserver.cancel();
        }
        subscribe(testObserver);
        return testObserver;
    }

    private static <T> Single<T> toSingle(Flowable<T> flowable) {
        return RxJavaPlugins.onAssembly(new FlowableSingleSingle(flowable, null));
    }
}
