package com.yunke.helper.autoTask;
final class FailedTaskCacheManager$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;

    FailedTaskCacheManager$g(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.autoTask.FailedTaskCacheManager$g(p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.FailedTaskCacheManager$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            kotlin.Unit v4_2 = com.yunke.helper.autoTask.FailedTaskCacheManager.a().readLock();
            v4_2.lock();
            StringBuilder v1_1 = com.yunke.helper.autoTask.FailedTaskCacheManager.b().toJson(com.yunke.helper.autoTask.FailedTaskCacheManager.c());
            v4_2.unlock();
            com.yunke.common.utils.b0.s("sp_key_failed_tasks_cache_v2", v1_1);
            kotlin.Unit v4_5 = com.yunke.helper.autoTask.FailedTaskCacheManager.c().size();
            StringBuilder v1_5 = new StringBuilder();
            v1_5.append("缓存已保存到磁盘，数据量: ");
            v1_5.append(v4_5);
            com.yunke.util.j.a("FailedTaskCacheManager", v1_5.toString());
            return kotlin.Unit.INSTANCE;
        }
    }
}
