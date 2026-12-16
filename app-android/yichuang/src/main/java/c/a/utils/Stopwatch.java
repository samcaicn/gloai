package c.a.utils;

import c.a.concurrent.clock.DefaultClock;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: Stopwatch.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\b\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lbytekn/foundation/utils/Stopwatch;", "", "startTick", "", "(J)V", "getStartTick", "()J", "setStartTick", "elapsedMillis", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.g.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Stopwatch {

    /* renamed from: a, reason: collision with root package name */
    public static final a f286a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private long f287b;

    public Stopwatch(long j) {
        this.f287b = j;
    }

    public final long a() {
        return DefaultClock.f188a.b() - this.f287b;
    }

    /* compiled from: Stopwatch.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lbytekn/foundation/utils/Stopwatch$Companion;", "", "()V", "createStarted", "Lbytekn/foundation/utils/Stopwatch;", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.g.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final Stopwatch a() {
            return new Stopwatch(DefaultClock.f188a.b());
        }
    }
}
