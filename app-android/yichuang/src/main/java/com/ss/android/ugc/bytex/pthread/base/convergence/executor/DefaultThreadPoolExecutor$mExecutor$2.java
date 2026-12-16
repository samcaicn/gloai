package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadPoolExecutor;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class DefaultThreadPoolExecutor$mExecutor$2 extends Lambda implements Function0<ThreadPoolExecutor> {
    public static final DefaultThreadPoolExecutor$mExecutor$2 INSTANCE = new DefaultThreadPoolExecutor$mExecutor$2();

    DefaultThreadPoolExecutor$mExecutor$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ThreadPoolExecutor invoke() {
        return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 0L, TimeUnit.MILLISECONDS, (BlockingQueue<Runnable>) ZeusTransformUtils.preCheckCast(new SynchronousQueue(), BlockingQueue.class, "com.byted.broadcast.lite"), Executors.defaultThreadFactory());
    }
}
