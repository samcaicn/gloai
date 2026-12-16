package io.reactivex.internal.operators.flowable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.a.b;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FlowableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {
    final Callable<? extends b<B>> boundarySupplier;
    final Callable<U> bufferSupplier;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowableBufferBoundarySupplier(Flowable<T> flowable, Callable<? extends b<B>> callable, Callable<U> callable2) {
        super(flowable);
        Callable<? extends b<B>> callable3 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        Callable<U> callable4 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable2, Callable.class, "com.byted.broadcast.lite");
        this.boundarySupplier = callable3;
        this.bufferSupplier = callable4;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(c<? super U> cVar) {
        this.source.subscribe((FlowableSubscriber) new BufferBoundarySupplierSubscriber(new SerializedSubscriber((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite")), this.bufferSupplier, this.boundarySupplier));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class BufferBoundarySupplierSubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Disposable, d {
        final Callable<? extends b<B>> boundarySupplier;
        U buffer;
        final Callable<U> bufferSupplier;
        final AtomicReference<Disposable> other;
        d upstream;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public /* synthetic */ boolean accept(c cVar, Object obj) {
            return accept((c<? super c>) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"), (c) ZeusTransformUtils.preCheckCast(obj, Collection.class, "com.byted.broadcast.lite"));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        BufferBoundarySupplierSubscriber(org.a.c<? super U> r3, java.util.concurrent.Callable<U> r4, java.util.concurrent.Callable<? extends org.a.b<B>> r5) {
            /*
                r2 = this;
                java.lang.Class<org.a.c> r0 = org.a.c.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                org.a.c r3 = (org.a.c) r3
                java.lang.Class<java.util.concurrent.Callable> r0 = java.util.concurrent.Callable.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                java.util.concurrent.Callable r4 = (java.util.concurrent.Callable) r4
                java.lang.Class<java.util.concurrent.Callable> r0 = java.util.concurrent.Callable.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                java.util.concurrent.Callable r5 = (java.util.concurrent.Callable) r5
                io.reactivex.internal.queue.MpscLinkedQueue r0 = new io.reactivex.internal.queue.MpscLinkedQueue
                r0.<init>()
                r2.<init>(r3, r0)
                java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
                r3.<init>()
                r2.other = r3
                r2.bufferSupplier = r4
                r2.boundarySupplier = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBufferBoundarySupplier.BufferBoundarySupplierSubscriber.<init>(org.a.c, java.util.concurrent.Callable, java.util.concurrent.Callable):void");
        }

        @Override // io.reactivex.FlowableSubscriber, org.a.c
        public void onSubscribe(d dVar) {
            d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
            if (SubscriptionHelper.validate(this.upstream, dVar2)) {
                this.upstream = dVar2;
                c<? super V> cVar = this.downstream;
                try {
                    this.buffer = (U) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null"), Collection.class, "com.byted.broadcast.lite");
                    try {
                        b bVar = (b) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary publisher supplied is null"), b.class, "com.byted.broadcast.lite");
                        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                        this.other.set(bufferBoundarySubscriber);
                        cVar.onSubscribe(this);
                        if (this.cancelled) {
                            return;
                        }
                        dVar2.request(Long.MAX_VALUE);
                        bVar.subscribe(bufferBoundarySubscriber);
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        this.cancelled = true;
                        dVar2.cancel();
                        EmptySubscription.error(th, cVar);
                    }
                } catch (Throwable th2) {
                    Exceptions.throwIfFatal(th2);
                    this.cancelled = true;
                    dVar2.cancel();
                    EmptySubscription.error(th2, cVar);
                }
            }
        }

        @Override // org.a.c
        public void onNext(T t) {
            synchronized (this) {
                U u = this.buffer;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        @Override // org.a.c
        public void onError(Throwable th) {
            cancel();
            this.downstream.onError(th);
        }

        @Override // org.a.c
        public void onComplete() {
            synchronized (this) {
                U u = this.buffer;
                if (u == null) {
                    return;
                }
                this.buffer = null;
                this.queue.offer(u);
                this.done = true;
                if (enter()) {
                    QueueDrainHelper.drainMaxLoop(this.queue, this.downstream, false, this, this);
                }
            }
        }

        @Override // org.a.d
        public void request(long j) {
            requested(j);
        }

        @Override // org.a.d
        public void cancel() {
            if (this.cancelled) {
                return;
            }
            this.cancelled = true;
            this.upstream.cancel();
            disposeOther();
            if (enter()) {
                this.queue.clear();
            }
        }

        void disposeOther() {
            DisposableHelper.dispose(this.other);
        }

        void next() {
            try {
                U u = (U) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The buffer supplied is null"), Collection.class, "com.byted.broadcast.lite");
                try {
                    b bVar = (b) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.boundarySupplier.call(), "The boundary publisher supplied is null"), b.class, "com.byted.broadcast.lite");
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    if (DisposableHelper.replace(this.other, bufferBoundarySubscriber)) {
                        synchronized (this) {
                            U u2 = this.buffer;
                            if (u2 == null) {
                                return;
                            }
                            this.buffer = u;
                            bVar.subscribe(bufferBoundarySubscriber);
                            fastPathEmitMax(u2, false, this);
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    this.cancelled = true;
                    this.upstream.cancel();
                    this.downstream.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                cancel();
                this.downstream.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            this.upstream.cancel();
            disposeOther();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.other.get() == DisposableHelper.DISPOSED;
        }

        public boolean accept(c<? super U> cVar, U u) {
            this.downstream.onNext((Collection) ZeusTransformUtils.wrapperContextForParams(u, Collection.class, "com.byted.broadcast.lite"));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {
        boolean once;
        final BufferBoundarySupplierSubscriber<T, U, B> parent;

        BufferBoundarySubscriber(BufferBoundarySupplierSubscriber<T, U, B> bufferBoundarySupplierSubscriber) {
            this.parent = bufferBoundarySupplierSubscriber;
        }

        @Override // org.a.c
        public void onNext(B b) {
            if (this.once) {
                return;
            }
            this.once = true;
            cancel();
            this.parent.next();
        }

        @Override // org.a.c
        public void onError(Throwable th) {
            if (this.once) {
                RxJavaPlugins.onError(th);
            } else {
                this.once = true;
                this.parent.onError(th);
            }
        }

        @Override // org.a.c
        public void onComplete() {
            if (this.once) {
                return;
            }
            this.once = true;
            this.parent.next();
        }
    }
}
