package java.util.concurrent.locks;

import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LockSupport {
    private static final Unsafe U = Unsafe.getUnsafe();
    private static final long PARKBLOCKER = U.objectFieldOffset(Thread.class, "parkBlocker");
    private static final long TID = U.objectFieldOffset(Thread.class, "tid");

    private LockSupport() {
    }

    private static void setBlocker(Thread t, Object arg) {
        U.putReferenceOpaque(t, PARKBLOCKER, arg);
    }

    public static void setCurrentBlocker(Object blocker) {
        U.putReferenceOpaque(Thread.currentThread(), PARKBLOCKER, blocker);
    }

    public static void unpark(Thread thread) {
        if (thread != null) {
            U.unpark(thread);
        }
    }

    public static void park(Object blocker) {
        Thread t = Thread.currentThread();
        setBlocker(t, blocker);
        U.park(false, 0L);
        setBlocker(t, null);
    }

    public static void parkNanos(Object blocker, long nanos) {
        if (nanos > 0) {
            Thread t = Thread.currentThread();
            setBlocker(t, blocker);
            U.park(false, nanos);
            setBlocker(t, null);
        }
    }

    public static void parkUntil(Object blocker, long deadline) {
        Thread t = Thread.currentThread();
        setBlocker(t, blocker);
        U.park(true, deadline);
        setBlocker(t, null);
    }

    public static Object getBlocker(Thread t) {
        if (t == null) {
            throw new NullPointerException();
        }
        return U.getReferenceOpaque(t, PARKBLOCKER);
    }

    public static void park() {
        U.park(false, 0L);
    }

    public static void parkNanos(long nanos) {
        if (nanos > 0) {
            U.park(false, nanos);
        }
    }

    public static void parkUntil(long deadline) {
        U.park(true, deadline);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long getThreadId(Thread thread) {
        return U.getLong(thread, TID);
    }

    public static void park(Object blocker, int ownerTid) {
        Thread t = Thread.currentThread();
        setBlocker(t, blocker);
        U.park(false, 0L, ownerTid);
        setBlocker(t, null);
    }

    public static void parkNanos(Object blocker, long nanos, int ownerTid) {
        if (nanos > 0) {
            Thread t = Thread.currentThread();
            setBlocker(t, blocker);
            U.park(false, nanos, ownerTid);
            setBlocker(t, null);
        }
    }

    public static void parkUntil(Object blocker, long deadline, int ownerTid) {
        Thread t = Thread.currentThread();
        setBlocker(t, blocker);
        U.park(true, deadline, ownerTid);
        setBlocker(t, null);
    }

    public static void park(int ownerTid) {
        U.park(false, 0L, ownerTid);
    }

    public static void parkNanos(long nanos, int ownerTid) {
        if (nanos > 0) {
            U.park(false, nanos, ownerTid);
        }
    }

    public static void parkUntil(long deadline, int ownerTid) {
        U.park(true, deadline, ownerTid);
    }
}
