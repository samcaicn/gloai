package io.reactivex.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ExceptionHelper {
    public static final Throwable TERMINATED = new Termination();

    private ExceptionHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static RuntimeException wrapOrThrow(Throwable th) {
        if (ZeusTransformUtils.instanceOf(th, Error.class)) {
            throw ((Error) ZeusTransformUtils.preCheckCast(th, Error.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(th, RuntimeException.class)) {
            return (RuntimeException) ZeusTransformUtils.preCheckCast(th, RuntimeException.class, "com.byted.broadcast.lite");
        }
        return new RuntimeException(th);
    }

    public static <T> boolean addThrowable(AtomicReference<Throwable> atomicReference, Throwable th) {
        Throwable th2;
        do {
            th2 = (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Throwable.class, "com.byted.broadcast.lite");
            if (th2 == TERMINATED) {
                return false;
            }
        } while (!atomicReference.compareAndSet(th2, th2 == null ? th : new CompositeException(th2, th)));
        return true;
    }

    public static <T> Throwable terminate(AtomicReference<Throwable> atomicReference) {
        Throwable th = (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Throwable.class, "com.byted.broadcast.lite");
        Throwable th2 = TERMINATED;
        return th != th2 ? (Throwable) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(th2), Throwable.class, "com.byted.broadcast.lite") : th;
    }

    public static List<Throwable> flatten(Throwable th) {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.offer(th);
        while (!arrayDeque.isEmpty()) {
            Throwable th2 = (Throwable) ZeusTransformUtils.preCheckCast(arrayDeque.removeFirst(), Throwable.class, "com.byted.broadcast.lite");
            if (ZeusTransformUtils.instanceOf(th2, CompositeException.class)) {
                List<Throwable> exceptions = ((CompositeException) ZeusTransformUtils.preCheckCast(th2, CompositeException.class, "com.byted.broadcast.lite")).getExceptions();
                for (int size = exceptions.size() - 1; size >= 0; size--) {
                    arrayDeque.offerFirst(exceptions.get(size));
                }
            } else {
                arrayList.add(th2);
            }
        }
        return arrayList;
    }

    public static <E extends Throwable> Exception throwIfThrowable(Throwable th) throws Throwable {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            return (Exception) ZeusTransformUtils.preCheckCast(th, Exception.class, "com.byted.broadcast.lite");
        }
        throw th;
    }

    public static String timeoutMessage(long j, TimeUnit timeUnit) {
        return "The source did not signal an event for " + j + " " + timeUnit.toString().toLowerCase() + " and has been terminated.";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class Termination extends Throwable {
        private static final long serialVersionUID = -4649703670690200604L;

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }

        Termination() {
            super("No further exceptions");
        }
    }
}
