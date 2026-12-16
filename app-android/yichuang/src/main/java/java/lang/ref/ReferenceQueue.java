package java.lang.ref;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ReferenceQueue<T> {
    private static final Reference sQueueNextUnenqueued = new PhantomReference(null, null);
    private static Object currentTarget = null;
    public static Reference<?> unenqueued = null;
    private Reference<? extends T> head = null;
    private Reference<? extends T> tail = null;
    private final Object lock = new Object();

    private boolean enqueueLocked(Reference<? extends T> r) {
        if (r.queueNext != null) {
            return false;
        }
        if (this.tail == null) {
            this.head = r;
        } else {
            this.tail.queueNext = r;
        }
        this.tail = r;
        this.tail.queueNext = r;
        return true;
    }

    public static Object getCurrentTarget() {
        Object obj = currentTarget;
        if (obj instanceof sun.misc.Cleaner) {
            sun.misc.Cleaner cleaner = (sun.misc.Cleaner) obj;
            return cleaner.getThunk();
        }
        return currentTarget;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isEnqueued(Reference<? extends T> reference) {
        boolean z;
        synchronized (this.lock) {
            z = (reference.queueNext == null || reference.queueNext == sQueueNextUnenqueued) ? false : true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean enqueue(Reference<? extends T> reference) {
        synchronized (this.lock) {
            if (reference instanceof sun.misc.Cleaner) {
                sun.misc.Cleaner cl = (sun.misc.Cleaner) reference;
                cl.clean();
                reference.queueNext = sQueueNextUnenqueued;
                return true;
            }
            if (!enqueueLocked(reference)) {
                return false;
            }
            this.lock.notifyAll();
            return true;
        }
    }

    private Reference<? extends T> reallyPollLocked() {
        if (this.head == null) {
            return null;
        }
        Reference<? extends T> r = this.head;
        if (this.head == this.tail) {
            this.tail = null;
            this.head = null;
        } else {
            this.head = this.head.queueNext;
        }
        r.queueNext = sQueueNextUnenqueued;
        return r;
    }

    public Reference<? extends T> poll() {
        Reference<? extends T> reallyPollLocked;
        synchronized (this.lock) {
            reallyPollLocked = reallyPollLocked();
        }
        return reallyPollLocked;
    }

    public Reference<? extends T> remove(long timeout) throws IllegalArgumentException, InterruptedException {
        if (timeout < 0) {
            throw new IllegalArgumentException("Negative timeout value");
        }
        synchronized (this.lock) {
            Reference<? extends T> r = reallyPollLocked();
            if (r != null) {
                return r;
            }
            long start = timeout == 0 ? 0L : System.nanoTime();
            while (true) {
                this.lock.wait(timeout);
                Reference<? extends T> r2 = reallyPollLocked();
                if (r2 != null) {
                    return r2;
                }
                if (timeout != 0) {
                    long end = System.nanoTime();
                    timeout -= (end - start) / 1000000;
                    if (timeout <= 0) {
                        return null;
                    }
                    start = end;
                }
            }
        }
    }

    public Reference<? extends T> remove() throws InterruptedException {
        return remove(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void enqueuePending(Reference<?> list, AtomicInteger progressCounter) {
        do {
            ReferenceQueue<? super Object> referenceQueue = list.queue;
            if (referenceQueue == 0 || sun.misc.Cleaner.isCleanerQueue(referenceQueue)) {
                Reference<?> next = list.pendingNext;
                list.pendingNext = list;
                if (referenceQueue != 0) {
                    sun.misc.Cleaner cl = (sun.misc.Cleaner) list;
                    currentTarget = cl;
                    cl.clean();
                    list.queueNext = sQueueNextUnenqueued;
                }
                list = next;
            } else {
                currentTarget = referenceQueue;
                int i = 0;
                synchronized (((ReferenceQueue) referenceQueue).lock) {
                    do {
                        Reference<?> next2 = list.pendingNext;
                        list.pendingNext = list;
                        referenceQueue.enqueueLocked(list);
                        list = next2;
                        if (list == list || list.queue != referenceQueue) {
                            break;
                        } else {
                            i++;
                        }
                    } while (i < 100);
                    ((ReferenceQueue) referenceQueue).lock.notifyAll();
                }
            }
            progressCounter.incrementAndGet();
        } while (list != list);
        currentTarget = null;
        sun.misc.Cleaner.checkCleanerQueueEmpty();
    }

    static void add(Reference<?> list) {
        synchronized (ReferenceQueue.class) {
            if (unenqueued == null) {
                unenqueued = list;
            } else {
                Reference<?> last = unenqueued;
                while (last.pendingNext != unenqueued) {
                    last = last.pendingNext;
                }
                last.pendingNext = list;
                Reference<?> last2 = list;
                while (last2.pendingNext != list) {
                    last2 = last2.pendingNext;
                }
                last2.pendingNext = unenqueued;
            }
            ReferenceQueue.class.notifyAll();
        }
    }
}
