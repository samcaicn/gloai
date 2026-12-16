package c.a.concurrent.scheduler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EnhancedDelayQueue.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001\u0014B\u0005¢\u0006\u0002\u0010\u0003J#\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\r\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0012J\u000b\u0010\u0013\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue;", "T", "", "()V", "queue", "Ljava/util/concurrent/DelayQueue;", "Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue$Entry;", "set", "", "offer", "", "item", "timeout", "", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)V", "removeFirst", "()Ljava/lang/Object;", "take", "Entry", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class EnhancedDelayQueue<T> {

    /* renamed from: a, reason: collision with root package name */
    private final DelayQueue<a<T>> f203a = new DelayQueue<>();

    /* renamed from: b, reason: collision with root package name */
    private final Set<a<T>> f204b;

    public EnhancedDelayQueue() {
        Set<a<T>> newSetFromMap = Collections.newSetFromMap((Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite"));
        l.b(newSetFromMap, "Collections.newSetFromMa…Map<Entry<T>, Boolean>())");
        this.f204b = newSetFromMap;
    }

    public final T a() {
        a aVar = (a) ZeusTransformUtils.preCheckCast(this.f203a.peek(), a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return null;
        }
        if (!this.f204b.remove(aVar)) {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        this.f203a.remove(aVar);
        if (aVar != null) {
            return (T) aVar.a();
        }
        return null;
    }

    public final T b() {
        T t;
        while (true) {
            a<T> take = this.f203a.take();
            if (!this.f204b.remove((a) ZeusTransformUtils.preCheckCast(take, a.class, "com.byted.broadcast.lite"))) {
                take = null;
            }
            a aVar = (a) ZeusTransformUtils.preCheckCast(take, a.class, "com.byted.broadcast.lite");
            if (aVar != null && (t = (T) aVar.a()) != null) {
                return t;
            }
        }
    }

    /* compiled from: EnhancedDelayQueue.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u0013*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001\u0013B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0002H\u0096\u0002J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue$Entry;", "T", "Ljava/util/concurrent/Delayed;", "item", "expirationNanoTime", "", "(Ljava/lang/Object;J)V", "getExpirationNanoTime", "()J", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "sequenceNumber", "compareTo", "", "other", "getDelay", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a<T> implements Delayed {

        /* renamed from: a, reason: collision with root package name */
        @Deprecated
        public static final C0007a f205a = new C0007a(null);
        private static final AtomicLong e = new AtomicLong();

        /* renamed from: b, reason: collision with root package name */
        private final long f206b;

        /* renamed from: c, reason: collision with root package name */
        private final T f207c;
        private final long d;

        @Override // java.lang.Comparable
        public /* synthetic */ int compareTo(Delayed delayed) {
            return a((Delayed) ZeusTransformUtils.preCheckCast(delayed, Delayed.class, "com.byted.broadcast.lite"));
        }

        public final T a() {
            return this.f207c;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            l.d(timeUnit, "timeUnit");
            return timeUnit.convert(this.d - System.nanoTime(), TimeUnit.NANOSECONDS);
        }

        public int a(Delayed delayed) {
            Delayed delayed2 = (Delayed) ZeusTransformUtils.wrapperContextForParams(delayed, Delayed.class, "com.byted.broadcast.lite");
            l.d(delayed2, "other");
            if (((a) ZeusTransformUtils.preCheckCast(this, a.class, "com.byted.broadcast.lite")) != delayed2) {
                if (ZeusTransformUtils.instanceOf(delayed2, a.class)) {
                    long j = this.d - ((a) ZeusTransformUtils.preCheckCast(delayed2, a.class, "com.byted.broadcast.lite")).d;
                    if (j >= 0) {
                        if (j > 0) {
                            return 1;
                        }
                        if (this.f206b >= ((a) ZeusTransformUtils.preCheckCast(delayed2, a.class, "com.byted.broadcast.lite")).f206b) {
                            if (this.f206b > ((a) ZeusTransformUtils.preCheckCast(delayed2, a.class, "com.byted.broadcast.lite")).f206b) {
                                return 1;
                            }
                        }
                    }
                    return -1;
                }
                long delay = getDelay(TimeUnit.NANOSECONDS) - delayed2.getDelay(TimeUnit.NANOSECONDS);
                if (delay >= 0) {
                    if (delay > 0) {
                        return 1;
                    }
                }
                return -1;
            }
            return 0;
        }

        /* compiled from: EnhancedDelayQueue.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/EnhancedDelayQueue$Entry$Companion;", "", "()V", "sequencer", "Ljava/util/concurrent/atomic/AtomicLong;", "kn_common_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: c.a.b.d.d$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        private static final class C0007a {
            private C0007a() {
            }

            public /* synthetic */ C0007a(g gVar) {
                this();
            }
        }
    }
}
