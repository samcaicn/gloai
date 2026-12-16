package sun.misc;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.security.AccessController;
import java.security.PrivilegedAction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Cleaner extends PhantomReference<Object> {
    private static final ReferenceQueue<Object> dummyQueue = new ReferenceQueue<>();
    private static Cleaner first = null;
    private Cleaner next;
    private Cleaner prev;
    private final Runnable thunk;

    private static synchronized Cleaner add(Cleaner cl) {
        synchronized (Cleaner.class) {
            if (first != null) {
                cl.next = first;
                first.prev = cl;
            }
            first = cl;
        }
        return cl;
    }

    private static synchronized boolean remove(Cleaner cl) {
        synchronized (Cleaner.class) {
            if (cl.next == cl) {
                return false;
            }
            if (first == cl) {
                if (cl.next != null) {
                    first = cl.next;
                } else {
                    first = cl.prev;
                }
            }
            if (cl.next != null) {
                cl.next.prev = cl.prev;
            }
            if (cl.prev != null) {
                cl.prev.next = cl.next;
            }
            cl.next = cl;
            cl.prev = cl;
            return true;
        }
    }

    private Cleaner(Object referent, Runnable thunk) {
        super(referent, dummyQueue);
        this.next = null;
        this.prev = null;
        this.thunk = thunk;
    }

    public static boolean isCleanerQueue(ReferenceQueue q) {
        return q == dummyQueue;
    }

    public static void checkCleanerQueueEmpty() {
        if (dummyQueue.poll() != null) {
            throw new AssertionError((Object) "Unexpectly nonempty Cleaner placeholder queue");
        }
    }

    public Runnable getThunk() {
        return this.thunk;
    }

    public static Cleaner create(Object ob, Runnable thunk) {
        if (thunk == null) {
            return null;
        }
        return add(new Cleaner(ob, thunk));
    }

    public void clean() {
        if (!remove(this)) {
            return;
        }
        try {
            this.thunk.run();
        } catch (Throwable x) {
            AccessController.doPrivileged(new PrivilegedAction<Void>() { // from class: sun.misc.Cleaner.1
                @Override // java.security.PrivilegedAction
                public Void run() {
                    if (System.err != null) {
                        new Error("Cleaner terminated abnormally", x).printStackTrace();
                    }
                    System.exit(1);
                    return null;
                }
            });
        }
    }
}
