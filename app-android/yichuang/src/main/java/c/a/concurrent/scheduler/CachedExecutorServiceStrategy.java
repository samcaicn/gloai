package c.a.concurrent.scheduler;

import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.c.d;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.x;

/* compiled from: CachedExecutorServiceStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/CachedExecutorServiceStrategy;", "Lbytekn/foundation/concurrent/scheduler/ExecutorServiceStrategy;", "keepAliveTimeoutMillis", "", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "(JLjava/util/concurrent/ThreadFactory;)V", "destroy", "", "get", "Ljava/util/concurrent/ScheduledExecutorService;", "recycle", "executorService", "Companion", "kn_common_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: c.a.b.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CachedExecutorServiceStrategy implements ExecutorServiceStrategy {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final a f198a = new a(null);
    private static final g d = h.a((Function0) ZeusTransformUtils.preCheckCast(b.f201a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: b, reason: collision with root package name */
    private final long f199b;

    /* renamed from: c, reason: collision with root package name */
    private final ThreadFactory f200c;

    public CachedExecutorServiceStrategy(long j, ThreadFactory threadFactory) {
        ThreadFactory threadFactory2 = (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite");
        l.d(threadFactory2, "threadFactory");
        this.f199b = j;
        this.f200c = threadFactory2;
    }

    @Override // c.a.concurrent.scheduler.ExecutorServiceStrategy
    public ScheduledExecutorService a() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) ZeusTransformUtils.preCheckCast(f198a.a().a(), ScheduledExecutorService.class, "com.byted.broadcast.lite");
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        ScheduledExecutorService newScheduledThreadPool = PThreadExecutorsUtils.newScheduledThreadPool(5, this.f200c);
        l.b(newScheduledThreadPool, "Executors.newScheduledTh…READ_SIZE, threadFactory)");
        return newScheduledThreadPool;
    }

    /* compiled from: CachedExecutorServiceStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lbytekn/foundation/concurrent/scheduler/ExpirationPool;", "Ljava/util/concurrent/ScheduledExecutorService;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b extends m implements Function0<ExpirationPool<ScheduledExecutorService>> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f201a = new b();

        b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: CachedExecutorServiceStrategy.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "p1", "Ljava/util/concurrent/ScheduledExecutorService;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: c.a.b.d.a$b$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final /* synthetic */ class AnonymousClass1 extends j implements Function1<ExecutorService, ab> {

            /* renamed from: a, reason: collision with root package name */
            public static final AnonymousClass1 f202a = new AnonymousClass1();

            AnonymousClass1() {
                super(1);
            }

            public final String getName() {
                return "shutdown";
            }

            public final d getOwner() {
                return x.b(ScheduledExecutorService.class);
            }

            public final String getSignature() {
                return "shutdown()V";
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ScheduledExecutorService) ZeusTransformUtils.preCheckCast(obj, ScheduledExecutorService.class, "com.byted.broadcast.lite"));
                return ab.a;
            }

            public final void a(ScheduledExecutorService scheduledExecutorService) {
                ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) ZeusTransformUtils.wrapperContextForParams(scheduledExecutorService, ScheduledExecutorService.class, "com.byted.broadcast.lite");
                l.d(scheduledExecutorService2, "p1");
                scheduledExecutorService2.shutdown();
            }
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExpirationPool<ScheduledExecutorService> invoke() {
            return new ExpirationPool<>((Function1) ZeusTransformUtils.preCheckCast(AnonymousClass1.f202a, Function1.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: CachedExecutorServiceStrategy.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lbytekn/foundation/concurrent/scheduler/CachedExecutorServiceStrategy$Companion;", "", "()V", "MAX_THREAD_SIZE", "", "pool", "Lbytekn/foundation/concurrent/scheduler/ExpirationPool;", "Ljava/util/concurrent/ScheduledExecutorService;", "getPool", "()Lbytekn/foundation/concurrent/scheduler/ExpirationPool;", "pool$delegate", "Lkotlin/Lazy;", "kn_common_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: c.a.b.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public final ExpirationPool<ScheduledExecutorService> a() {
            g gVar = CachedExecutorServiceStrategy.d;
            a unused = CachedExecutorServiceStrategy.f198a;
            return (ExpirationPool) ZeusTransformUtils.preCheckCast(gVar.a(), ExpirationPool.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
