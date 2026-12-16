package c.a.concurrent.scheduler;

import c.a.concurrent.lock.AtomicReference;
import c.a.concurrent.lock.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.c.d;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.x;

/* compiled from: Schedulers.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010\"\u0011\u0010\u0000\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\"\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\b\"\u0011\u0010\t\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0003\"\"\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u00058\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\f\u0010\b¨\u0006\u0012"}, d2 = {"ioScheduler", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "getIoScheduler", "()Lbytekn/foundation/concurrent/scheduler/Scheduler;", "ioSchedulerFactory", "Lbytekn/foundation/concurrent/lock/AtomicReference;", "Lkotlin/Lazy;", "ioSchedulerFactory$annotations", "()V", "mainScheduler", "getMainScheduler", "mainSchedulerFactory", "mainSchedulerFactory$annotations", "overrideSchedulers", "", "main", "Lkotlin/Function0;", "io", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private static final AtomicReference<g<Scheduler>> f220a = new AtomicReference<>(h.a((Function0) ZeusTransformUtils.preCheckCast(b.f223a, Function0.class, "com.byted.broadcast.lite")));

    /* renamed from: b, reason: collision with root package name */
    private static final AtomicReference<g<Scheduler>> f221b = new AtomicReference<>(h.a((Function0) ZeusTransformUtils.preCheckCast(a.f222a, Function0.class, "com.byted.broadcast.lite")));

    public static final Scheduler a() {
        return (Scheduler) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(f.a(f220a), g.class, "com.byted.broadcast.lite")).a(), Scheduler.class, "com.byted.broadcast.lite");
    }

    public static final Scheduler b() {
        return (Scheduler) ZeusTransformUtils.preCheckCast(((g) ZeusTransformUtils.preCheckCast(f.a(f221b), g.class, "com.byted.broadcast.lite")).a(), Scheduler.class, "com.byted.broadcast.lite");
    }

    /* compiled from: Schedulers.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class b extends j implements Function0<Scheduler> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f223a = new b();

        b() {
            super(0);
        }

        public final String getName() {
            return "createMainScheduler";
        }

        public final d getOwner() {
            return x.a(c.class, "kn_common_release");
        }

        public final String getSignature() {
            return "createMainScheduler()Lbytekn/foundation/concurrent/scheduler/Scheduler;";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Scheduler invoke() {
            return c.a();
        }
    }

    /* compiled from: Schedulers.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final /* synthetic */ class a extends j implements Function0<Scheduler> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f222a = new a();

        a() {
            super(0);
        }

        public final String getName() {
            return "createIoScheduler";
        }

        public final d getOwner() {
            return x.a(c.a.concurrent.scheduler.b.class, "kn_common_release");
        }

        public final String getSignature() {
            return "createIoScheduler()Lbytekn/foundation/concurrent/scheduler/Scheduler;";
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Scheduler invoke() {
            return c.a.concurrent.scheduler.b.a();
        }
    }
}
