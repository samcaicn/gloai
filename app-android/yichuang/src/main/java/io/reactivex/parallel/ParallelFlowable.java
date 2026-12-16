package io.reactivex.parallel;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.BiConsumer;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.LongConsumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.parallel.ParallelCollect;
import io.reactivex.internal.operators.parallel.ParallelConcatMap;
import io.reactivex.internal.operators.parallel.ParallelDoOnNextTry;
import io.reactivex.internal.operators.parallel.ParallelFilter;
import io.reactivex.internal.operators.parallel.ParallelFilterTry;
import io.reactivex.internal.operators.parallel.ParallelFlatMap;
import io.reactivex.internal.operators.parallel.ParallelFromArray;
import io.reactivex.internal.operators.parallel.ParallelFromPublisher;
import io.reactivex.internal.operators.parallel.ParallelJoin;
import io.reactivex.internal.operators.parallel.ParallelMap;
import io.reactivex.internal.operators.parallel.ParallelMapTry;
import io.reactivex.internal.operators.parallel.ParallelPeek;
import io.reactivex.internal.operators.parallel.ParallelReduce;
import io.reactivex.internal.operators.parallel.ParallelReduceFull;
import io.reactivex.internal.operators.parallel.ParallelRunOn;
import io.reactivex.internal.operators.parallel.ParallelSortedJoin;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.ListAddBiConsumer;
import io.reactivex.internal.util.MergerBiFunction;
import io.reactivex.internal.util.SorterFunction;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.Callable;
import org.a.b;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class ParallelFlowable<T> {
    public abstract int parallelism();

    public abstract void subscribe(c<? super T>[] cVarArr);

    public final boolean validate(c<?>[] cVarArr) {
        int parallelism = parallelism();
        if (cVarArr.length == parallelism) {
            return true;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("parallelism = " + parallelism + ", subscribers = " + cVarArr.length);
        for (c<?> cVar : cVarArr) {
            EmptySubscription.error(illegalArgumentException, cVar);
        }
        return false;
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> from(b<? extends T> bVar) {
        return from((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"), Runtime.getRuntime().availableProcessors(), Flowable.bufferSize());
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> from(b<? extends T> bVar, int i) {
        return from((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"), i, Flowable.bufferSize());
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> from(b<? extends T> bVar, int i, int i2) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(bVar2, "source");
        ObjectHelper.verifyPositive(i, "parallelism");
        ObjectHelper.verifyPositive(i2, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelFromPublisher(bVar2, i, i2));
    }

    @CheckReturnValue
    public final <R> R as(ParallelFlowableConverter<T, R> parallelFlowableConverter) {
        return (R) ((ParallelFlowableConverter) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((ParallelFlowableConverter) ZeusTransformUtils.wrapperContextForParams(parallelFlowableConverter, ParallelFlowableConverter.class, "com.byted.broadcast.lite"), "converter is null"), ParallelFlowableConverter.class, "com.byted.broadcast.lite")).apply(this);
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> map(Function<? super T, ? extends R> function) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper");
        return RxJavaPlugins.onAssembly(new ParallelMap(this, function2));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> map(Function<? super T, ? extends R> function, ParallelFailureHandling parallelFailureHandling) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper");
        ObjectHelper.requireNonNull(parallelFailureHandling, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelMapTry(this, function2, parallelFailureHandling));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> map(Function<? super T, ? extends R> function, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper");
        ObjectHelper.requireNonNull(biFunction2, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelMapTry(this, function2, biFunction2));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> filter(Predicate<? super T> predicate) {
        Predicate predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(predicate2, "predicate");
        return RxJavaPlugins.onAssembly(new ParallelFilter(this, predicate2));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> filter(Predicate<? super T> predicate, ParallelFailureHandling parallelFailureHandling) {
        Predicate predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(predicate2, "predicate");
        ObjectHelper.requireNonNull(parallelFailureHandling, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelFilterTry(this, predicate2, parallelFailureHandling));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> filter(Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
        Predicate predicate2 = (Predicate) ZeusTransformUtils.wrapperContextForParams(predicate, Predicate.class, "com.byted.broadcast.lite");
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(predicate2, "predicate");
        ObjectHelper.requireNonNull(biFunction2, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelFilterTry(this, predicate2, biFunction2));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> runOn(Scheduler scheduler) {
        return runOn(scheduler, Flowable.bufferSize());
    }

    @CheckReturnValue
    public final ParallelFlowable<T> runOn(Scheduler scheduler, int i) {
        ObjectHelper.requireNonNull(scheduler, "scheduler");
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelRunOn(this, scheduler, i));
    }

    @CheckReturnValue
    public final Flowable<T> reduce(BiFunction<T, T, T> biFunction) {
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(biFunction2, "reducer");
        return RxJavaPlugins.onAssembly(new ParallelReduceFull(this, biFunction2));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> reduce(Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "initialSupplier");
        ObjectHelper.requireNonNull(biFunction2, "reducer");
        return RxJavaPlugins.onAssembly(new ParallelReduce(this, callable2, biFunction2));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> sequential() {
        return sequential(Flowable.bufferSize());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> sequential(int i) {
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelJoin(this, i, false));
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> sequentialDelayError() {
        return sequentialDelayError(Flowable.bufferSize());
    }

    @SchedulerSupport(SchedulerSupport.NONE)
    @BackpressureSupport(BackpressureKind.FULL)
    @CheckReturnValue
    public final Flowable<T> sequentialDelayError(int i) {
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelJoin(this, i, true));
    }

    @CheckReturnValue
    public final Flowable<T> sorted(Comparator<? super T> comparator) {
        return sorted((Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite"), 16);
    }

    @CheckReturnValue
    public final Flowable<T> sorted(Comparator<? super T> comparator, int i) {
        Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(comparator2, "comparator is null");
        ObjectHelper.verifyPositive(i, "capacityHint");
        return RxJavaPlugins.onAssembly(new ParallelSortedJoin(reduce(Functions.createArrayList((i / parallelism()) + 1), ListAddBiConsumer.instance()).map(new SorterFunction(comparator2)), comparator2));
    }

    @CheckReturnValue
    public final Flowable<List<T>> toSortedList(Comparator<? super T> comparator) {
        return toSortedList((Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite"), 16);
    }

    @CheckReturnValue
    public final Flowable<List<T>> toSortedList(Comparator<? super T> comparator, int i) {
        Comparator comparator2 = (Comparator) ZeusTransformUtils.wrapperContextForParams(comparator, Comparator.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(comparator2, "comparator is null");
        ObjectHelper.verifyPositive(i, "capacityHint");
        return RxJavaPlugins.onAssembly(reduce(Functions.createArrayList((i / parallelism()) + 1), ListAddBiConsumer.instance()).map(new SorterFunction(comparator2)).reduce(new MergerBiFunction(comparator2)));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnNext(Consumer<? super T> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onNext is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, consumer2, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnNext(Consumer<? super T> consumer, ParallelFailureHandling parallelFailureHandling) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onNext is null");
        ObjectHelper.requireNonNull(parallelFailureHandling, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelDoOnNextTry(this, consumer2, parallelFailureHandling));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnNext(Consumer<? super T> consumer, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        BiFunction biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onNext is null");
        ObjectHelper.requireNonNull(biFunction2, "errorHandler is null");
        return RxJavaPlugins.onAssembly(new ParallelDoOnNextTry(this, consumer2, biFunction2));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doAfterNext(Consumer<? super T> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onAfterNext is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), consumer2, Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnError(Consumer<Throwable> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onError is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), consumer2, Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnComplete(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onComplete is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), action2, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doAfterTerminated(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onAfterTerminate is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, action2, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnSubscribe(Consumer<? super d> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(consumer2, "onSubscribe is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, consumer2, Functions.EMPTY_LONG_CONSUMER, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnRequest(LongConsumer longConsumer) {
        LongConsumer longConsumer2 = (LongConsumer) ZeusTransformUtils.wrapperContextForParams(longConsumer, LongConsumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(longConsumer2, "onRequest is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), longConsumer2, Functions.EMPTY_ACTION));
    }

    @CheckReturnValue
    public final ParallelFlowable<T> doOnCancel(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "onCancel is null");
        return RxJavaPlugins.onAssembly(new ParallelPeek(this, Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.emptyConsumer(), Functions.EMPTY_ACTION, Functions.EMPTY_ACTION, Functions.emptyConsumer(), Functions.EMPTY_LONG_CONSUMER, action2));
    }

    @CheckReturnValue
    public final <C> ParallelFlowable<C> collect(Callable<? extends C> callable, BiConsumer<? super C, ? super T> biConsumer) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        BiConsumer biConsumer2 = (BiConsumer) ZeusTransformUtils.wrapperContextForParams(biConsumer, BiConsumer.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(callable2, "collectionSupplier is null");
        ObjectHelper.requireNonNull(biConsumer2, "collector is null");
        return RxJavaPlugins.onAssembly(new ParallelCollect(this, callable2, biConsumer2));
    }

    @CheckReturnValue
    public static <T> ParallelFlowable<T> fromArray(b<T>... bVarArr) {
        if (bVarArr.length == 0) {
            throw new IllegalArgumentException("Zero publishers not supported");
        }
        return RxJavaPlugins.onAssembly(new ParallelFromArray(bVarArr));
    }

    @CheckReturnValue
    public final <U> U to(Function<? super ParallelFlowable<T>, U> function) {
        try {
            return (U) ((Function) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), "converter is null"), Function.class, "com.byted.broadcast.lite")).apply(this);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    @CheckReturnValue
    public final <U> ParallelFlowable<U> compose(ParallelTransformer<T, U> parallelTransformer) {
        return RxJavaPlugins.onAssembly(((ParallelTransformer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull((ParallelTransformer) ZeusTransformUtils.wrapperContextForParams(parallelTransformer, ParallelTransformer.class, "com.byted.broadcast.lite"), "composer is null"), ParallelTransformer.class, "com.byted.broadcast.lite")).apply(this));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> flatMap(Function<? super T, ? extends b<? extends R>> function) {
        return flatMap((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), false, Integer.MAX_VALUE, Flowable.bufferSize());
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> flatMap(Function<? super T, ? extends b<? extends R>> function, boolean z) {
        return flatMap((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), z, Integer.MAX_VALUE, Flowable.bufferSize());
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> flatMap(Function<? super T, ? extends b<? extends R>> function, boolean z, int i) {
        return flatMap((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), z, i, Flowable.bufferSize());
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> flatMap(Function<? super T, ? extends b<? extends R>> function, boolean z, int i, int i2) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        ObjectHelper.verifyPositive(i, "maxConcurrency");
        ObjectHelper.verifyPositive(i2, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelFlatMap(this, function2, z, i, i2));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> concatMap(Function<? super T, ? extends b<? extends R>> function) {
        return concatMap((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), 2);
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> concatMap(Function<? super T, ? extends b<? extends R>> function, int i) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelConcatMap(this, function2, i, ErrorMode.IMMEDIATE));
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> concatMapDelayError(Function<? super T, ? extends b<? extends R>> function, boolean z) {
        return concatMapDelayError((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), 2, z);
    }

    @CheckReturnValue
    public final <R> ParallelFlowable<R> concatMapDelayError(Function<? super T, ? extends b<? extends R>> function, int i, boolean z) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(function2, "mapper is null");
        ObjectHelper.verifyPositive(i, "prefetch");
        return RxJavaPlugins.onAssembly(new ParallelConcatMap(this, function2, i, z ? ErrorMode.END : ErrorMode.BOUNDARY));
    }
}
