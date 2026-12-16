package c.a.concurrent.scheduler;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* compiled from: CreateIOScheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"}, d2 = {"createIoScheduler", "Lbytekn/foundation/concurrent/scheduler/Scheduler;", "kn_common_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    public static final Scheduler a() {
        return (Scheduler) ZeusTransformUtils.preCheckCast(new ExecutorServiceScheduler((ExecutorServiceStrategy) ZeusTransformUtils.preCheckCast(new CachedExecutorServiceStrategy(TimeUnit.MINUTES.toMillis(1L), (ThreadFactory) ZeusTransformUtils.preCheckCast(new ThreadFactoryImpl("IO"), ThreadFactory.class, "com.byted.broadcast.lite")), ExecutorServiceStrategy.class, "com.byted.broadcast.lite")), Scheduler.class, "com.byted.broadcast.lite");
    }
}
