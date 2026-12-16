package c.a.concurrent.lock;

import kotlin.Metadata;

/* compiled from: AtomicBoolean.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\u0002J\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0004¨\u0006\u0011"}, d2 = {"Lbytekn/foundation/concurrent/lock/AtomicBoolean;", "", "value_", "", "(Z)V", "atom", "Lbytekn/foundation/concurrent/lock/AtomicInt;", "value", "getValue", "()Z", "setValue", "boolToInt", "", "b", "compareAndSet", "expected", "new", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AtomicBoolean {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInt f193a;

    private final int b(boolean z) {
        return z ? 1 : 0;
    }

    public AtomicBoolean(boolean z) {
        this.f193a = new AtomicInt(b(z));
    }

    public final boolean a() {
        return c.a(this.f193a) != 0;
    }

    public final void a(boolean z) {
        c.a(this.f193a, b(z));
    }
}
