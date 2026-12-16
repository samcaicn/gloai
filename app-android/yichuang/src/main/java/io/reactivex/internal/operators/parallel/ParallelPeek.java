package io.reactivex.internal.operators.parallel;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ParallelPeek<T> extends ParallelFlowable<T> {
    final Consumer<? super T> onAfterNext;
    final Action onAfterTerminated;
    final Action onCancel;
    final Action onComplete;
    final Consumer<? super Throwable> onError;
    final Consumer<? super T> onNext;
    final LongConsumer onRequest;
    final Consumer<? super d> onSubscribe;
    final ParallelFlowable<T> source;

    public ParallelPeek(ParallelFlowable<T> parallelFlowable, Consumer<? super T> consumer, Consumer<? super T> consumer2, Consumer<? super Throwable> consumer3, Action action, Action action2, Consumer<? super d> consumer4, LongConsumer longConsumer, Action action3) {
        Consumer consumer5 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, "com.byted.broadcast.lite");
        Consumer consumer6 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, "com.byted.broadcast.lite");
        Consumer consumer7 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer3, Consumer.class, "com.byted.broadcast.lite");
        Action action4 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        Action action5 = (Action) ZeusTransformUtils.wrapperContextForParams(action2, Action.class, "com.byted.broadcast.lite");
        Consumer consumer8 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer4, Consumer.class, "com.byted.broadcast.lite");
        LongConsumer longConsumer2 = (LongConsumer) ZeusTransformUtils.wrapperContextForParams(longConsumer, LongConsumer.class, "com.byted.broadcast.lite");
        Action action6 = (Action) ZeusTransformUtils.wrapperContextForParams(action3, Action.class, "com.byted.broadcast.lite");
        this.source = parallelFlowable;
        this.onNext = (Consumer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(consumer5, "onNext is null"), Consumer.class, "com.byted.broadcast.lite");
        this.onAfterNext = (Consumer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(consumer6, "onAfterNext is null"), Consumer.class, "com.byted.broadcast.lite");
        this.onError = (Consumer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(consumer7, "onError is null"), Consumer.class, "com.byted.broadcast.lite");
        this.onComplete = (Action) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(action4, "onComplete is null"), Action.class, "com.byted.broadcast.lite");
        this.onAfterTerminated = (Action) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(action5, "onAfterTerminated is null"), Action.class, "com.byted.broadcast.lite");
        this.onSubscribe = (Consumer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(consumer8, "onSubscribe is null"), Consumer.class, "com.byted.broadcast.lite");
        this.onRequest = (LongConsumer) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(longConsumer2, "onRequest is null"), LongConsumer.class, "com.byted.broadcast.lite");
        this.onCancel = (Action) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(action6, "onCancel is null"), Action.class, "com.byted.broadcast.lite");
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(c<? super T>[] cVarArr) {
        if (validate(cVarArr)) {
            int length = cVarArr.length;
            c<? super T>[] cVarArr2 = new c[length];
            for (int i = 0; i < length; i++) {
                cVarArr2[i] = new ParallelPeekSubscriber(cVarArr[i], this);
            }
            this.source.subscribe(cVarArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.source.parallelism();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, d {
        boolean done;
        final c<? super T> downstream;
        final ParallelPeek<T> parent;
        d upstream;

        ParallelPeekSubscriber(c<? super T> cVar, ParallelPeek<T> parallelPeek) {
            this.downstream = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            this.parent = parallelPeek;
        }

        @Override // org.a.d
        public void request(long j) {
            try {
                this.parent.onRequest.accept(j);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(th);
            }
            this.upstream.request(j);
        }

        @Override // org.a.d
        public void cancel() {
            try {
                this.parent.onCancel.run();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(th);
            }
            this.upstream.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.a.c
        public void onSubscribe(d dVar) {
            d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
            if (SubscriptionHelper.validate(this.upstream, dVar2)) {
                this.upstream = dVar2;
                try {
                    this.parent.onSubscribe.accept(dVar2);
                    this.downstream.onSubscribe(this);
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    dVar2.cancel();
                    this.downstream.onSubscribe(EmptySubscription.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // org.a.c
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            try {
                this.parent.onNext.accept(t);
                this.downstream.onNext(t);
                try {
                    this.parent.onAfterNext.accept(t);
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                onError(th2);
            }
        }

        @Override // org.a.c
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.done = true;
            try {
                this.parent.onError.accept(th);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                th = new CompositeException(th, th2);
            }
            this.downstream.onError(th);
            try {
                this.parent.onAfterTerminated.run();
            } catch (Throwable th3) {
                Exceptions.throwIfFatal(th3);
                RxJavaPlugins.onError(th3);
            }
        }

        @Override // org.a.c
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            try {
                this.parent.onComplete.run();
                this.downstream.onComplete();
                try {
                    this.parent.onAfterTerminated.run();
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    RxJavaPlugins.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                this.downstream.onError(th2);
            }
        }
    }
}
