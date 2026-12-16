package k.a.t.g;

import io.reactivex.internal.schedulers.RxThreadFactory;
import java.util.concurrent.ThreadFactory;
import k.a.m;

/* compiled from: NewThreadScheduler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class c extends m {
    public static final RxThreadFactory b = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    public final ThreadFactory a;

    public c() {
        this(b);
    }

    @Override // k.a.m
    public m.b a() {
        return new d(this.a);
    }

    public c(ThreadFactory threadFactory) {
        this.a = threadFactory;
    }
}
