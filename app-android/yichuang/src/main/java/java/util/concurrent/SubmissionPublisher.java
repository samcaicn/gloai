package java.util.concurrent;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Flow;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SubmissionPublisher<T> implements Flow.Publisher<T>, AutoCloseable {
    private static final Executor ASYNC_POOL;
    static final int BUFFER_CAPACITY_LIMIT = 1073741824;
    static final int INITIAL_CAPACITY = 32;
    BufferedSubscription<T> clients;
    volatile boolean closed;
    volatile Throwable closedException;
    final Executor executor;
    final ReentrantLock lock;
    final int maxBufferCapacity;
    final BiConsumer<? super Flow.Subscriber<? super T>, ? super Throwable> onNextHandler;
    Thread owner;
    boolean subscribed;

    static final int roundCapacity(int cap) {
        int n = cap - 1;
        int n2 = n | (n >>> 1);
        int n3 = n2 | (n2 >>> 2);
        int n4 = n3 | (n3 >>> 4);
        int n5 = n4 | (n4 >>> 8);
        int n6 = n5 | (n5 >>> 16);
        if (n6 <= 0) {
            return 1;
        }
        return n6 >= BUFFER_CAPACITY_LIMIT ? BUFFER_CAPACITY_LIMIT : n6 + 1;
    }

    static {
        ASYNC_POOL = ForkJoinPool.getCommonPoolParallelism() > 1 ? ForkJoinPool.commonPool() : new ThreadPerTaskExecutor();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class ThreadPerTaskExecutor implements Executor {
        ThreadPerTaskExecutor() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable r) {
            new Thread(r).start();
        }
    }

    public SubmissionPublisher(Executor executor, int maxBufferCapacity, BiConsumer<? super Flow.Subscriber<? super T>, ? super Throwable> handler) {
        if (executor == null) {
            throw new NullPointerException();
        }
        if (maxBufferCapacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.lock = new ReentrantLock();
        this.executor = executor;
        this.onNextHandler = handler;
        this.maxBufferCapacity = roundCapacity(maxBufferCapacity);
    }

    public SubmissionPublisher(Executor executor, int maxBufferCapacity) {
        this(executor, maxBufferCapacity, null);
    }

    public SubmissionPublisher() {
        this(ASYNC_POOL, Flow.defaultBufferSize(), null);
    }

    @Override // java.util.concurrent.Flow.Publisher
    public void subscribe(Flow.Subscriber<? super T> subscriber) {
        if (subscriber == null) {
            throw new NullPointerException();
        }
        ReentrantLock lock = this.lock;
        int max = this.maxBufferCapacity;
        int i = 32;
        if (max < 32) {
            i = max;
        }
        Object[] array = new Object[i];
        BufferedSubscription<T> subscription = new BufferedSubscription<>(subscriber, this.executor, this.onNextHandler, array, max);
        lock.lock();
        try {
            if (!this.subscribed) {
                this.subscribed = true;
                this.owner = Thread.currentThread();
            }
            BufferedSubscription<T> b = this.clients;
            BufferedSubscription<T> pred = null;
            while (true) {
                if (b == null) {
                    subscription.onSubscribe();
                    Throwable ex = this.closedException;
                    if (ex != null) {
                        subscription.onError(ex);
                    } else if (this.closed) {
                        subscription.onComplete();
                    } else if (pred == null) {
                        this.clients = subscription;
                    } else {
                        pred.next = subscription;
                    }
                } else {
                    BufferedSubscription<T> next = b.next;
                    if (b.isClosed()) {
                        b.next = null;
                        if (pred == null) {
                            this.clients = next;
                        } else {
                            pred.next = next;
                        }
                    } else {
                        if (subscriber.equals(b.subscriber)) {
                            b.onError(new IllegalStateException("Duplicate subscribe"));
                            break;
                        }
                        pred = b;
                    }
                    b = next;
                }
            }
        } finally {
            lock.unlock();
        }
    }

    private int doOffer(T item, long nanos, BiPredicate<Flow.Subscriber<? super T>, ? super T> onDrop) {
        int lag;
        boolean cleanMe;
        BufferedSubscription<T> retries;
        BufferedSubscription<T> rtail;
        boolean complete;
        if (item == null) {
            throw new NullPointerException();
        }
        int lag2 = 0;
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Thread t = Thread.currentThread();
            BufferedSubscription<T> b = this.clients;
            Thread o = this.owner;
            boolean z = o != t;
            boolean unowned = z;
            if (z && o != null) {
                this.owner = null;
            }
            if (b == null) {
                complete = this.closed;
            } else {
                boolean cleanMe2 = false;
                BufferedSubscription<T> retries2 = null;
                BufferedSubscription<T> rtail2 = null;
                while (true) {
                    BufferedSubscription<T> next = b.next;
                    int stat = b.offer(item, unowned);
                    if (stat == 0) {
                        b.nextRetry = null;
                        if (rtail2 == null) {
                            retries2 = b;
                        } else {
                            rtail2.nextRetry = b;
                        }
                        BufferedSubscription<T> rtail3 = b;
                        lag = lag2;
                        cleanMe = cleanMe2;
                        retries = retries2;
                        rtail = rtail3;
                    } else if (stat < 0) {
                        lag = lag2;
                        cleanMe = true;
                        retries = retries2;
                        rtail = rtail2;
                    } else if (stat <= lag2) {
                        lag = lag2;
                        cleanMe = cleanMe2;
                        retries = retries2;
                        rtail = rtail2;
                    } else {
                        lag = stat;
                        cleanMe = cleanMe2;
                        retries = retries2;
                        rtail = rtail2;
                    }
                    if (next == null) {
                        break;
                    }
                    lag2 = lag;
                    cleanMe2 = cleanMe;
                    retries2 = retries;
                    rtail2 = rtail;
                    b = next;
                }
                if (retries == null && !cleanMe) {
                    complete = false;
                    lag2 = lag;
                } else {
                    try {
                        lag2 = retryOffer(item, nanos, onDrop, retries, lag, cleanMe);
                        complete = false;
                    } catch (Throwable th) {
                        th = th;
                        lock.unlock();
                        throw th;
                    }
                }
            }
            lock.unlock();
            if (complete) {
                throw new IllegalStateException("Closed");
            }
            return lag2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private int retryOffer(T item, long nanos, BiPredicate<Flow.Subscriber<? super T>, ? super T> onDrop, BufferedSubscription<T> retries, int lag, boolean cleanMe) {
        BufferedSubscription<T> r = retries;
        while (r != null) {
            BufferedSubscription<T> nextRetry = r.nextRetry;
            r.nextRetry = null;
            if (nanos > 0) {
                r.awaitSpace(nanos);
            }
            int stat = r.retryOffer(item);
            if (stat == 0 && onDrop != null && onDrop.test(r.subscriber, item)) {
                stat = r.retryOffer(item);
            }
            if (stat == 0) {
                lag = lag >= 0 ? -1 : lag - 1;
            } else if (stat < 0) {
                cleanMe = true;
            } else if (lag >= 0 && stat > lag) {
                lag = stat;
            }
            r = nextRetry;
        }
        if (cleanMe) {
            cleanAndCount();
        }
        return lag;
    }

    private int cleanAndCount() {
        int count = 0;
        BufferedSubscription<T> pred = null;
        BufferedSubscription<T> b = this.clients;
        while (b != null) {
            BufferedSubscription<T> next = b.next;
            if (b.isClosed()) {
                b.next = null;
                if (pred == null) {
                    this.clients = next;
                } else {
                    pred.next = next;
                }
            } else {
                pred = b;
                count++;
            }
            b = next;
        }
        return count;
    }

    public int submit(T item) {
        return doOffer(item, Long.MAX_VALUE, null);
    }

    public int offer(T item, BiPredicate<Flow.Subscriber<? super T>, ? super T> onDrop) {
        return doOffer(item, 0L, onDrop);
    }

    public int offer(T item, long timeout, TimeUnit unit, BiPredicate<Flow.Subscriber<? super T>, ? super T> onDrop) {
        long nanos = unit.toNanos(timeout);
        if (nanos == Long.MAX_VALUE) {
            nanos--;
        }
        return doOffer(item, nanos, onDrop);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        ReentrantLock lock = this.lock;
        if (!this.closed) {
            lock.lock();
            try {
                BufferedSubscription<T> b = this.clients;
                this.clients = null;
                this.owner = null;
                this.closed = true;
                while (b != null) {
                    BufferedSubscription<T> next = b.next;
                    b.next = null;
                    b.onComplete();
                    b = next;
                }
            } finally {
                lock.unlock();
            }
        }
    }

    public void closeExceptionally(Throwable error) {
        if (error == null) {
            throw new NullPointerException();
        }
        ReentrantLock lock = this.lock;
        if (!this.closed) {
            lock.lock();
            try {
                BufferedSubscription<T> b = this.clients;
                if (!this.closed) {
                    this.closedException = error;
                    this.clients = null;
                    this.owner = null;
                    this.closed = true;
                }
                while (b != null) {
                    BufferedSubscription<T> next = b.next;
                    b.next = null;
                    b.onError(error);
                    b = next;
                }
            } finally {
                lock.unlock();
            }
        }
    }

    public boolean isClosed() {
        return this.closed;
    }

    public Throwable getClosedException() {
        return this.closedException;
    }

    public boolean hasSubscribers() {
        boolean nonEmpty = false;
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            BufferedSubscription<T> b = this.clients;
            while (true) {
                if (b == null) {
                    break;
                }
                BufferedSubscription<T> next = b.next;
                if (b.isClosed()) {
                    b.next = null;
                    this.clients = next;
                    b = next;
                } else {
                    nonEmpty = true;
                    break;
                }
            }
            return nonEmpty;
        } finally {
            lock.unlock();
        }
    }

    public int getNumberOfSubscribers() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            int n = cleanAndCount();
            return n;
        } finally {
            lock.unlock();
        }
    }

    public Executor getExecutor() {
        return this.executor;
    }

    public int getMaxBufferCapacity() {
        return this.maxBufferCapacity;
    }

    public List<Flow.Subscriber<? super T>> getSubscribers() {
        ArrayList<Flow.Subscriber<? super T>> subs = new ArrayList<>();
        ReentrantLock lock = this.lock;
        lock.lock();
        BufferedSubscription<T> pred = null;
        try {
            BufferedSubscription<T> b = this.clients;
            while (b != null) {
                BufferedSubscription<T> next = b.next;
                if (b.isClosed()) {
                    b.next = null;
                    if (pred == null) {
                        this.clients = next;
                    } else {
                        pred.next = next;
                    }
                } else {
                    subs.add(b.subscriber);
                    pred = b;
                }
                b = next;
            }
            return subs;
        } finally {
            lock.unlock();
        }
    }

    public boolean isSubscribed(Flow.Subscriber<? super T> subscriber) {
        if (subscriber == null) {
            throw new NullPointerException();
        }
        boolean subscribed = false;
        ReentrantLock lock = this.lock;
        if (!this.closed) {
            lock.lock();
            BufferedSubscription<T> pred = null;
            try {
                BufferedSubscription<T> b = this.clients;
                while (b != null) {
                    BufferedSubscription<T> next = b.next;
                    if (b.isClosed()) {
                        b.next = null;
                        if (pred == null) {
                            this.clients = next;
                        } else {
                            pred.next = next;
                        }
                    } else {
                        boolean equals = subscriber.equals(b.subscriber);
                        subscribed = equals;
                        if (equals) {
                            break;
                        }
                        pred = b;
                    }
                    b = next;
                }
            } finally {
                lock.unlock();
            }
        }
        return subscribed;
    }

    public long estimateMinimumDemand() {
        long min = Long.MAX_VALUE;
        boolean nonEmpty = false;
        ReentrantLock lock = this.lock;
        lock.lock();
        BufferedSubscription<T> pred = null;
        try {
            BufferedSubscription<T> b = this.clients;
            while (b != null) {
                BufferedSubscription<T> next = b.next;
                int n = b.estimateLag();
                if (n < 0) {
                    b.next = null;
                    if (pred == null) {
                        this.clients = next;
                    } else {
                        pred.next = next;
                    }
                } else {
                    long d = b.demand - n;
                    if (d < min) {
                        min = d;
                    }
                    nonEmpty = true;
                    pred = b;
                }
                b = next;
            }
            if (nonEmpty) {
                return min;
            }
            return 0L;
        } finally {
            lock.unlock();
        }
    }

    public int estimateMaximumLag() {
        int max = 0;
        ReentrantLock lock = this.lock;
        lock.lock();
        BufferedSubscription<T> pred = null;
        try {
            BufferedSubscription<T> b = this.clients;
            while (b != null) {
                BufferedSubscription<T> next = b.next;
                int n = b.estimateLag();
                if (n < 0) {
                    b.next = null;
                    if (pred == null) {
                        this.clients = next;
                    } else {
                        pred.next = next;
                    }
                } else {
                    if (n > max) {
                        max = n;
                    }
                    pred = b;
                }
                b = next;
            }
            return max;
        } finally {
            lock.unlock();
        }
    }

    public CompletableFuture<Void> consume(Consumer<? super T> consumer) {
        if (consumer == null) {
            throw new NullPointerException();
        }
        CompletableFuture<Void> status = new CompletableFuture<>();
        subscribe(new ConsumerSubscriber(status, consumer));
        return status;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class ConsumerSubscriber<T> implements Flow.Subscriber<T> {
        final Consumer<? super T> consumer;
        final CompletableFuture<Void> status;
        Flow.Subscription subscription;

        ConsumerSubscriber(CompletableFuture<Void> status, Consumer<? super T> consumer) {
            this.status = status;
            this.consumer = consumer;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onSubscribe(final Flow.Subscription subscription) {
            this.subscription = subscription;
            this.status.whenComplete(new BiConsumer() { // from class: java.util.concurrent.SubmissionPublisher$ConsumerSubscriber$$ExternalSyntheticLambda0
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    Flow.Subscription.this.cancel();
                }
            });
            if (!this.status.isDone()) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onError(Throwable ex) {
            this.status.completeExceptionally(ex);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onComplete() {
            this.status.complete(null);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onNext(T item) {
            try {
                this.consumer.accept(item);
            } catch (Throwable ex) {
                this.subscription.cancel();
                this.status.completeExceptionally(ex);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class ConsumerTask<T> extends ForkJoinTask<Void> implements Runnable, CompletableFuture.AsynchronousCompletionTask {
        final BufferedSubscription<T> consumer;

        ConsumerTask(BufferedSubscription<T> consumer) {
            this.consumer = consumer;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final Void getRawResult() {
            return null;
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final void setRawResult(Void v) {
        }

        @Override // java.util.concurrent.ForkJoinTask
        public final boolean exec() {
            this.consumer.consume();
            return false;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.consumer.consume();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class BufferedSubscription<T> implements Flow.Subscription, ForkJoinPool.ManagedBlocker {
        static final int ACTIVE = 2;
        static final int CLOSED = 1;
        static final int COMPLETE = 16;
        static final VarHandle CTL;
        static final VarHandle DEMAND;
        static final int ERROR = 8;
        static final long INTERRUPTED = -1;
        static final int OPEN = 64;
        static final VarHandle QA;
        static final int REQS = 4;
        static final int RUN = 32;
        Object[] array;
        volatile int ctl;
        volatile long demand;
        Executor executor;
        int head;
        final int maxCapacity;
        BufferedSubscription<T> next;
        BufferedSubscription<T> nextRetry;
        final BiConsumer<? super Flow.Subscriber<? super T>, ? super Throwable> onNextHandler;
        Throwable pendingError;
        final Flow.Subscriber<? super T> subscriber;
        int tail;
        long timeout;
        Thread waiter;
        volatile int waiting;

        BufferedSubscription(Flow.Subscriber<? super T> subscriber, Executor executor, BiConsumer<? super Flow.Subscriber<? super T>, ? super Throwable> onNextHandler, Object[] array, int maxBufferCapacity) {
            this.subscriber = subscriber;
            this.executor = executor;
            this.onNextHandler = onNextHandler;
            this.array = array;
            this.maxCapacity = maxBufferCapacity;
        }

        final boolean weakCasCtl(int cmp, int val) {
            return (boolean) CTL.weakCompareAndSet(this, cmp, val);
        }

        final int getAndBitwiseOrCtl(int bits) {
            return (int) CTL.getAndBitwiseOr(this, bits);
        }

        final long subtractDemand(int k) {
            long n = -k;
            return (long) DEMAND.getAndAdd(this, n) + n;
        }

        final boolean casDemand(long cmp, long val) {
            return (boolean) DEMAND.compareAndSet(this, cmp, val);
        }

        final boolean isClosed() {
            return (this.ctl & 1) != 0;
        }

        final int estimateLag() {
            int c = this.ctl;
            int n = this.tail - this.head;
            if ((c & 1) != 0) {
                return -1;
            }
            if (n < 0) {
                return 0;
            }
            return n;
        }

        final int offer(T item, boolean unowned) {
            boolean added;
            int stat = 0;
            Object[] a = this.array;
            int cap = a == null ? 0 : a.length;
            int t = this.tail;
            int i = (cap - 1) & t;
            int n = (t + 1) - this.head;
            if (cap > 0) {
                if (n >= cap && cap < this.maxCapacity) {
                    added = growAndOffer(item, a, t);
                } else if (n >= cap || unowned) {
                    added = (boolean) QA.compareAndSet(a, i, null, item);
                } else {
                    (void) QA.setRelease(a, i, item);
                    added = true;
                }
                if (added) {
                    this.tail = t + 1;
                    stat = n;
                }
            }
            return startOnOffer(stat);
        }

        final boolean growAndOffer(T item, Object[] a, int t) {
            int cap = 0;
            int newCap = 0;
            Object[] newArray = null;
            if (a != null) {
                int length = a.length;
                cap = length;
                if (length > 0) {
                    int i = cap << 1;
                    newCap = i;
                    if (i > 0) {
                        try {
                            newArray = new Object[newCap];
                        } catch (OutOfMemoryError e) {
                        }
                    }
                }
            }
            if (newArray == null) {
                return false;
            }
            int newMask = newCap - 1;
            int t2 = t - 1;
            newArray[t & newMask] = item;
            int mask = cap - 1;
            int k = mask;
            while (k >= 0) {
                Object x = (Object) QA.getAndSet(a, t2 & mask, null);
                if (x == null) {
                    break;
                }
                newArray[t2 & newMask] = x;
                k--;
                t2--;
            }
            this.array = newArray;
            VarHandle.releaseFence();
            return true;
        }

        final int retryOffer(T item) {
            int cap;
            int stat = 0;
            int t = this.tail;
            int h = this.head;
            Object[] a = this.array;
            if (a != null && (cap = a.length) > 0 && (boolean) QA.compareAndSet(a, (cap - 1) & t, null, item)) {
                int i = t + 1;
                this.tail = i;
                stat = i - h;
            }
            return startOnOffer(stat);
        }

        final int startOnOffer(int stat) {
            int i = this.ctl;
            int c = i;
            if ((i & 6) == 4) {
                int andBitwiseOrCtl = getAndBitwiseOrCtl(34);
                c = andBitwiseOrCtl;
                if ((andBitwiseOrCtl & 33) == 0) {
                    tryStart();
                    return stat;
                }
            }
            if ((c & 1) != 0) {
                return -1;
            }
            return stat;
        }

        final void tryStart() {
            try {
                ConsumerTask<T> task = new ConsumerTask<>(this);
                Executor e = this.executor;
                if (e != null) {
                    e.execute(task);
                }
            } catch (Error | RuntimeException ex) {
                getAndBitwiseOrCtl(9);
                throw ex;
            }
        }

        final void startOnSignal(int bits) {
            if ((this.ctl & bits) != bits && (getAndBitwiseOrCtl(bits) & 33) == 0) {
                tryStart();
            }
        }

        final void onSubscribe() {
            startOnSignal(34);
        }

        final void onComplete() {
            startOnSignal(50);
        }

        final void onError(Throwable ex) {
            if (ex != null) {
                this.pendingError = ex;
            }
            int c = getAndBitwiseOrCtl(42);
            if ((c & 1) == 0) {
                if ((c & 32) == 0) {
                    tryStart();
                    return;
                }
                Object[] a = this.array;
                if (a != null) {
                    Arrays.fill(a, (Object) null);
                }
            }
        }

        @Override // java.util.concurrent.Flow.Subscription
        public final void cancel() {
            onError(null);
        }

        @Override // java.util.concurrent.Flow.Subscription
        public final void request(long n) {
            long p;
            long d;
            if (n <= 0) {
                onError(new IllegalArgumentException("non-positive subscription request"));
                return;
            }
            do {
                p = this.demand;
                d = p + n;
            } while (!casDemand(p, d < p ? Long.MAX_VALUE : d));
            startOnSignal(38);
        }

        final void consume() {
            Flow.Subscriber<? super T> s = this.subscriber;
            if (s != null) {
                subscribeOnOpen(s);
                long d = this.demand;
                int h = this.head;
                int bit = this.tail;
                while (true) {
                    int c = this.ctl;
                    if ((c & 8) != 0) {
                        closeOnError(s, null);
                        return;
                    }
                    int taken = takeItems(s, d, h);
                    if (taken > 0) {
                        int i = h + taken;
                        h = i;
                        this.head = i;
                        d = subtractDemand(taken);
                    } else {
                        long j = this.demand;
                        d = j;
                        if (j == 0 && (c & 4) != 0) {
                            weakCasCtl(c, c & (-5));
                        } else if (d != 0 && (c & 4) == 0) {
                            weakCasCtl(c, c | 4);
                        } else {
                            int t = this.tail;
                            if (bit == t) {
                                boolean z = t == h;
                                boolean empty = z;
                                if (z && (c & 16) != 0) {
                                    closeOnComplete(s);
                                    return;
                                } else if (empty || d == 0) {
                                    int bit2 = (c & 2) != 0 ? 2 : 32;
                                    if (weakCasCtl(c, (~bit2) & c) && bit2 == 32) {
                                        return;
                                    }
                                }
                            }
                            bit = t;
                        }
                    }
                }
            }
        }

        final int takeItems(Flow.Subscriber<? super T> s, long d, int h) {
            int cap;
            int k = 0;
            Object[] a = this.array;
            if (a != null && (cap = a.length) > 0) {
                int m = cap - 1;
                int b = (m >>> 3) + 1;
                int n = d < ((long) b) ? (int) d : b;
                while (k < n) {
                    Object x = (Object) QA.getAndSet(a, h & m, null);
                    if (this.waiting != 0) {
                        signalWaiter();
                    }
                    if (x == null || !consumeNext(s, x)) {
                        break;
                    }
                    h++;
                    k++;
                }
            }
            return k;
        }

        final boolean consumeNext(Flow.Subscriber<? super T> s, Object x) {
            if (s != null) {
                try {
                    s.onNext(x);
                    return true;
                } catch (Throwable ex) {
                    handleOnNext(s, ex);
                    return false;
                }
            }
            return true;
        }

        final void handleOnNext(Flow.Subscriber<? super T> s, Throwable ex) {
            try {
                BiConsumer<? super Flow.Subscriber<? super T>, ? super Throwable> h = this.onNextHandler;
                if (h != null) {
                    h.accept(s, ex);
                }
            } catch (Throwable th) {
            }
            closeOnError(s, ex);
        }

        final void subscribeOnOpen(Flow.Subscriber<? super T> s) {
            if ((this.ctl & 64) == 0 && (getAndBitwiseOrCtl(64) & 64) == 0) {
                consumeSubscribe(s);
            }
        }

        final void consumeSubscribe(Flow.Subscriber<? super T> s) {
            if (s != null) {
                try {
                    s.onSubscribe(this);
                } catch (Throwable ex) {
                    closeOnError(s, ex);
                }
            }
        }

        final void closeOnComplete(Flow.Subscriber<? super T> s) {
            if ((1 & getAndBitwiseOrCtl(1)) == 0) {
                consumeComplete(s);
            }
        }

        final void consumeComplete(Flow.Subscriber<? super T> s) {
            if (s != null) {
                try {
                    s.onComplete();
                } catch (Throwable th) {
                }
            }
        }

        final void closeOnError(Flow.Subscriber<? super T> s, Throwable ex) {
            if ((getAndBitwiseOrCtl(9) & 1) == 0) {
                if (ex == null) {
                    ex = this.pendingError;
                }
                this.pendingError = null;
                this.executor = null;
                signalWaiter();
                consumeError(s, ex);
            }
        }

        final void consumeError(Flow.Subscriber<? super T> s, Throwable ex) {
            if (ex != null && s != null) {
                try {
                    s.onError(ex);
                } catch (Throwable th) {
                }
            }
        }

        final void signalWaiter() {
            this.waiting = 0;
            Thread w = this.waiter;
            if (w != null) {
                LockSupport.unpark(w);
            }
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public final boolean isReleasable() {
            int cap;
            if ((this.ctl & 1) != 0) {
                return true;
            }
            Object[] a = this.array;
            return a != null && (cap = a.length) > 0 && (Object) QA.getAcquire(a, (cap + (-1)) & this.tail) == null;
        }

        final void awaitSpace(long nanos) {
            if (!isReleasable()) {
                ForkJoinPool.helpAsyncBlocker(this.executor, this);
                if (!isReleasable()) {
                    this.timeout = nanos;
                    try {
                        ForkJoinPool.managedBlock(this);
                    } catch (InterruptedException e) {
                        this.timeout = -1L;
                    }
                    if (this.timeout == -1) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public final boolean block() {
            long nanos = this.timeout;
            boolean timed = nanos < Long.MAX_VALUE;
            long deadline = timed ? System.nanoTime() + nanos : 0L;
            while (!isReleasable()) {
                if (Thread.interrupted()) {
                    this.timeout = -1L;
                    if (timed) {
                        break;
                    }
                } else {
                    if (timed) {
                        long nanoTime = deadline - System.nanoTime();
                        nanos = nanoTime;
                        if (nanoTime <= 0) {
                            break;
                        }
                    }
                    if (this.waiter == null) {
                        this.waiter = Thread.currentThread();
                    } else if (this.waiting == 0) {
                        this.waiting = 1;
                    } else if (timed) {
                        LockSupport.parkNanos(this, nanos);
                    } else {
                        LockSupport.park(this);
                    }
                }
            }
            this.waiter = null;
            this.waiting = 0;
            return true;
        }

        static {
            try {
                MethodHandles.Lookup l = MethodHandles.lookup();
                CTL = l.findVarHandle(BufferedSubscription.class, "ctl", Integer.TYPE);
                DEMAND = l.findVarHandle(BufferedSubscription.class, "demand", Long.TYPE);
                QA = MethodHandles.arrayElementVarHandle(Object[].class);
            } catch (ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }
}
