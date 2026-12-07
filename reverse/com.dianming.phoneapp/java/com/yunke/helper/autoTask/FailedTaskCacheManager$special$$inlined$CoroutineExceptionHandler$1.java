package com.yunke.helper.autoTask;
public final class FailedTaskCacheManager$special$$inlined$CoroutineExceptionHandler$1 extends kotlin.coroutines.AbstractCoroutineContextElement implements kotlinx.coroutines.CoroutineExceptionHandler {

    public FailedTaskCacheManager$special$$inlined$CoroutineExceptionHandler$1(kotlinx.coroutines.CoroutineExceptionHandler$Key p1)
    {
        super(p1);
        return;
    }

    public void handleException(kotlin.coroutines.CoroutineContext p2, Throwable p3)
    {
        String v2_0 = p3.getMessage();
        String v3_2 = new StringBuilder();
        v3_2.append("协程异常: ");
        v3_2.append(v2_0);
        com.yunke.util.j.c("FailedTaskCacheManager", v3_2.toString());
        return;
    }
}
