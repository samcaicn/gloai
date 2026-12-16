package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IntervalDredgeAbility;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadPoolExecutor;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class AdaptiveThreadPoolExecutor$mExecutor$2 extends Lambda implements Function0<ThreadPoolExecutor> {
    final /* synthetic */ int $corePoolSize;
    final /* synthetic */ int $maxPoolSize;
    final /* synthetic */ AdaptiveThreadPoolExecutor this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptiveThreadPoolExecutor$mExecutor$2(AdaptiveThreadPoolExecutor adaptiveThreadPoolExecutor, int i, int i2) {
        super(0);
        this.this$0 = adaptiveThreadPoolExecutor;
        this.$corePoolSize = i;
        this.$maxPoolSize = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ThreadPoolExecutor invoke() {
        DredgeHandler dredgeHandler;
        ThreadPoolExecutor newThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(this.$corePoolSize, this.$maxPoolSize, 60L, TimeUnit.SECONDS, (BlockingQueue) ZeusTransformUtils.preCheckCast(new LinkedBlockingQueue(), BlockingQueue.class, "com.byted.broadcast.lite"), Executors.defaultThreadFactory(), (RejectedExecutionHandler) ZeusTransformUtils.preCheckCast(new RejectedExecutionHandler() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.executor.AdaptiveThreadPoolExecutor$mExecutor$2.1
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("reject handler"), Throwable.class, "com.byted.broadcast.lite"));
            }
        }, RejectedExecutionHandler.class, "com.byted.broadcast.lite"));
        newThreadPool.allowCoreThreadTimeOut(true);
        dredgeHandler = this.this$0.mDredgeHandler;
        dredgeHandler.bindDredgeAbility((IDredgeAbility) ZeusTransformUtils.preCheckCast(new IntervalDredgeAbility(newThreadPool, 0, 2, null), IDredgeAbility.class, "com.byted.broadcast.lite"));
        return newThreadPool;
    }
}
