package java.util.concurrent.atomic;

import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class AtomicBoolean implements Serializable {
    private static final VarHandle VALUE;
    private static final long serialVersionUID = 4654671469794556979L;
    private volatile int value;

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            VALUE = l.findVarHandle(AtomicBoolean.class, "value", Integer.TYPE);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public AtomicBoolean(boolean initialValue) {
        if (initialValue) {
            this.value = 1;
        }
    }

    public AtomicBoolean() {
    }

    public final boolean get() {
        return this.value != 0;
    }

    public final boolean compareAndSet(boolean z, boolean z2) {
        return (boolean) VALUE.compareAndSet(this, z ? 1 : 0, z2 ? 1 : 0);
    }

    @Deprecated(since = "9")
    public boolean weakCompareAndSet(boolean z, boolean z2) {
        return (boolean) VALUE.weakCompareAndSetPlain(this, z ? 1 : 0, z2 ? 1 : 0);
    }

    public boolean weakCompareAndSetPlain(boolean z, boolean z2) {
        return (boolean) VALUE.weakCompareAndSetPlain(this, z ? 1 : 0, z2 ? 1 : 0);
    }

    public final void set(boolean z) {
        this.value = z ? 1 : 0;
    }

    public final void lazySet(boolean z) {
        (void) VALUE.setRelease(this, z ? 1 : 0);
    }

    public final boolean getAndSet(boolean z) {
        return (int) VALUE.getAndSet(this, z ? 1 : 0) != 0;
    }

    public String toString() {
        return Boolean.toString(get());
    }

    public final boolean getPlain() {
        return (int) VALUE.get(this) != 0;
    }

    public final void setPlain(boolean z) {
        (void) VALUE.set(this, z ? 1 : 0);
    }

    public final boolean getOpaque() {
        return (int) VALUE.getOpaque(this) != 0;
    }

    public final void setOpaque(boolean z) {
        (void) VALUE.setOpaque(this, z ? 1 : 0);
    }

    public final boolean getAcquire() {
        return (int) VALUE.getAcquire(this) != 0;
    }

    public final void setRelease(boolean z) {
        (void) VALUE.setRelease(this, z ? 1 : 0);
    }

    public final boolean compareAndExchange(boolean z, boolean z2) {
        return (int) VALUE.compareAndExchange(this, z ? 1 : 0, z2 ? 1 : 0) != 0;
    }

    public final boolean compareAndExchangeAcquire(boolean z, boolean z2) {
        return (int) VALUE.compareAndExchangeAcquire(this, z ? 1 : 0, z2 ? 1 : 0) != 0;
    }

    public final boolean compareAndExchangeRelease(boolean z, boolean z2) {
        return (int) VALUE.compareAndExchangeRelease(this, z ? 1 : 0, z2 ? 1 : 0) != 0;
    }

    public final boolean weakCompareAndSetVolatile(boolean z, boolean z2) {
        return (boolean) VALUE.weakCompareAndSet(this, z ? 1 : 0, z2 ? 1 : 0);
    }

    public final boolean weakCompareAndSetAcquire(boolean z, boolean z2) {
        return (boolean) VALUE.weakCompareAndSetAcquire(this, z ? 1 : 0, z2 ? 1 : 0);
    }

    public final boolean weakCompareAndSetRelease(boolean z, boolean z2) {
        return (boolean) VALUE.weakCompareAndSetRelease(this, z ? 1 : 0, z2 ? 1 : 0);
    }
}
