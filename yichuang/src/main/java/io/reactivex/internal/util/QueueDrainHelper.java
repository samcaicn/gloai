package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;
import org.a.c;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class QueueDrainHelper {
    static final long COMPLETED_MASK = Long.MIN_VALUE;
    static final long REQUESTED_MASK = Long.MAX_VALUE;

    private QueueDrainHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T, U> void drainMaxLoop(SimplePlainQueue<T> simplePlainQueue, c<? super U> cVar, boolean z, Disposable disposable, QueueDrain<T, U> queueDrain) {
        SimplePlainQueue simplePlainQueue2 = (SimplePlainQueue) ZeusTransformUtils.wrapperContextForParams(simplePlainQueue, SimplePlainQueue.class, "com.byted.broadcast.lite");
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        QueueDrain queueDrain2 = (QueueDrain) ZeusTransformUtils.wrapperContextForParams(queueDrain, QueueDrain.class, "com.byted.broadcast.lite");
        int i = 1;
        while (true) {
            boolean done = queueDrain2.done();
            Object poll = simplePlainQueue2.poll();
            boolean z2 = poll == null;
            if (checkTerminated(done, z2, cVar2, z, simplePlainQueue2, queueDrain2)) {
                if (disposable2 != null) {
                    disposable2.dispose();
                    return;
                }
                return;
            } else if (!z2) {
                long requested = queueDrain2.requested();
                if (requested != 0) {
                    if (queueDrain2.accept(cVar2, poll) && requested != REQUESTED_MASK) {
                        queueDrain2.produced(1L);
                    }
                } else {
                    simplePlainQueue2.clear();
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    cVar2.onError(new MissingBackpressureException("Could not emit value due to lack of requests."));
                    return;
                }
            } else {
                i = queueDrain2.leave(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }

    public static <T, U> boolean checkTerminated(boolean z, boolean z2, c<?> cVar, boolean z3, SimpleQueue<?> simpleQueue, QueueDrain<T, U> queueDrain) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        SimpleQueue simpleQueue2 = (SimpleQueue) ZeusTransformUtils.wrapperContextForParams(simpleQueue, SimpleQueue.class, "com.byted.broadcast.lite");
        QueueDrain queueDrain2 = (QueueDrain) ZeusTransformUtils.wrapperContextForParams(queueDrain, QueueDrain.class, "com.byted.broadcast.lite");
        if (queueDrain2.cancelled()) {
            simpleQueue2.clear();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            Throwable error = queueDrain2.error();
            if (error != null) {
                cVar2.onError(error);
            } else {
                cVar2.onComplete();
            }
            return true;
        }
        Throwable error2 = queueDrain2.error();
        if (error2 != null) {
            simpleQueue2.clear();
            cVar2.onError(error2);
            return true;
        }
        if (!z2) {
            return false;
        }
        cVar2.onComplete();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0055, code lost:
    
        r1 = r15.leave(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (r1 != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005c, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static <T, U> void drainLoop(io.reactivex.internal.fuseable.SimplePlainQueue<T> r11, io.reactivex.Observer<? super U> r12, boolean r13, io.reactivex.disposables.Disposable r14, io.reactivex.internal.util.ObservableQueueDrain<T, U> r15) {
        /*
            java.lang.Class<io.reactivex.internal.fuseable.SimplePlainQueue> r0 = io.reactivex.internal.fuseable.SimplePlainQueue.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
            io.reactivex.internal.fuseable.SimplePlainQueue r11 = (io.reactivex.internal.fuseable.SimplePlainQueue) r11
            java.lang.Class<io.reactivex.Observer> r0 = io.reactivex.Observer.class
            java.lang.Object r12 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r12, r0, r1)
            io.reactivex.Observer r12 = (io.reactivex.Observer) r12
            java.lang.Class<io.reactivex.disposables.Disposable> r0 = io.reactivex.disposables.Disposable.class
            java.lang.Object r14 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r14, r0, r1)
            io.reactivex.disposables.Disposable r14 = (io.reactivex.disposables.Disposable) r14
            java.lang.Class<io.reactivex.internal.util.ObservableQueueDrain> r0 = io.reactivex.internal.util.ObservableQueueDrain.class
            java.lang.Object r15 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r15, r0, r1)
            io.reactivex.internal.util.ObservableQueueDrain r15 = (io.reactivex.internal.util.ObservableQueueDrain) r15
            r0 = 1
            r1 = 1
        L24:
            boolean r2 = r15.done()
            boolean r3 = r11.isEmpty()
            r4 = r12
            r5 = r13
            r6 = r11
            r7 = r14
            r8 = r15
            boolean r2 = checkTerminated(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L38
            return
        L38:
            boolean r2 = r15.done()
            java.lang.Object r9 = r11.poll()
            if (r9 != 0) goto L44
            r10 = 1
            goto L46
        L44:
            r3 = 0
            r10 = 0
        L46:
            r3 = r10
            r4 = r12
            r5 = r13
            r6 = r11
            r7 = r14
            r8 = r15
            boolean r2 = checkTerminated(r2, r3, r4, r5, r6, r7, r8)
            if (r2 == 0) goto L53
            return
        L53:
            if (r10 == 0) goto L5d
            int r1 = -r1
            int r1 = r15.leave(r1)
            if (r1 != 0) goto L24
            return
        L5d:
            r15.accept(r12, r9)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.util.QueueDrainHelper.drainLoop(io.reactivex.internal.fuseable.SimplePlainQueue, io.reactivex.Observer, boolean, io.reactivex.disposables.Disposable, io.reactivex.internal.util.ObservableQueueDrain):void");
    }

    public static <T, U> boolean checkTerminated(boolean z, boolean z2, Observer<?> observer, boolean z3, SimpleQueue<?> simpleQueue, Disposable disposable, ObservableQueueDrain<T, U> observableQueueDrain) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        SimpleQueue simpleQueue2 = (SimpleQueue) ZeusTransformUtils.wrapperContextForParams(simpleQueue, SimpleQueue.class, "com.byted.broadcast.lite");
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        ObservableQueueDrain observableQueueDrain2 = (ObservableQueueDrain) ZeusTransformUtils.wrapperContextForParams(observableQueueDrain, ObservableQueueDrain.class, "com.byted.broadcast.lite");
        if (observableQueueDrain2.cancelled()) {
            simpleQueue2.clear();
            disposable2.dispose();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            if (disposable2 != null) {
                disposable2.dispose();
            }
            Throwable error = observableQueueDrain2.error();
            if (error != null) {
                observer2.onError(error);
            } else {
                observer2.onComplete();
            }
            return true;
        }
        Throwable error2 = observableQueueDrain2.error();
        if (error2 != null) {
            simpleQueue2.clear();
            if (disposable2 != null) {
                disposable2.dispose();
            }
            observer2.onError(error2);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (disposable2 != null) {
            disposable2.dispose();
        }
        observer2.onComplete();
        return true;
    }

    public static <T> SimpleQueue<T> createQueue(int i) {
        if (i < 0) {
            return new SpscLinkedArrayQueue(-i);
        }
        return new SpscArrayQueue(i);
    }

    public static void request(d dVar, int i) {
        ((d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite")).request(i < 0 ? REQUESTED_MASK : i);
    }

    public static <T> boolean postCompleteRequest(long j, c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j2;
        long j3;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        Queue queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, "com.byted.broadcast.lite");
        BooleanSupplier booleanSupplier2 = (BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite");
        do {
            j2 = atomicLong.get();
            j3 = REQUESTED_MASK & j2;
        } while (!atomicLong.compareAndSet(j2, BackpressureHelper.addCap(j3, j) | (j2 & COMPLETED_MASK)));
        if (j2 != COMPLETED_MASK) {
            return false;
        }
        postCompleteDrain(COMPLETED_MASK | j, cVar2, queue2, atomicLong, booleanSupplier2);
        return true;
    }

    static boolean isCancelled(BooleanSupplier booleanSupplier) {
        try {
            return ((BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite")).getAsBoolean();
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static <T> boolean postCompleteDrain(long j, c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        Queue queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, "com.byted.broadcast.lite");
        BooleanSupplier booleanSupplier2 = (BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite");
        long j2 = j & COMPLETED_MASK;
        while (true) {
            if (j2 != j) {
                if (isCancelled(booleanSupplier2)) {
                    return true;
                }
                Object poll = queue2.poll();
                if (poll == null) {
                    cVar2.onComplete();
                    return true;
                }
                cVar2.onNext(poll);
                j2++;
            } else {
                if (isCancelled(booleanSupplier2)) {
                    return true;
                }
                if (queue2.isEmpty()) {
                    cVar2.onComplete();
                    return true;
                }
                j = atomicLong.get();
                if (j == j2) {
                    long addAndGet = atomicLong.addAndGet(-(j2 & REQUESTED_MASK));
                    if ((REQUESTED_MASK & addAndGet) == 0) {
                        return false;
                    }
                    j = addAndGet;
                    j2 = addAndGet & COMPLETED_MASK;
                } else {
                    continue;
                }
            }
        }
    }

    public static <T> void postComplete(c<? super T> cVar, Queue<T> queue, AtomicLong atomicLong, BooleanSupplier booleanSupplier) {
        long j;
        long j2;
        c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
        Queue queue2 = (Queue) ZeusTransformUtils.wrapperContextForParams(queue, Queue.class, "com.byted.broadcast.lite");
        BooleanSupplier booleanSupplier2 = (BooleanSupplier) ZeusTransformUtils.wrapperContextForParams(booleanSupplier, BooleanSupplier.class, "com.byted.broadcast.lite");
        if (queue2.isEmpty()) {
            cVar2.onComplete();
            return;
        }
        if (postCompleteDrain(atomicLong.get(), cVar2, queue2, atomicLong, booleanSupplier2)) {
            return;
        }
        do {
            j = atomicLong.get();
            if ((j & COMPLETED_MASK) != 0) {
                return;
            } else {
                j2 = COMPLETED_MASK | j;
            }
        } while (!atomicLong.compareAndSet(j, j2));
        if (j != 0) {
            postCompleteDrain(j2, cVar2, queue2, atomicLong, booleanSupplier2);
        }
    }
}
