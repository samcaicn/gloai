package com.yunke.helper.autoTask;
final class WeChatTasksManager$a extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic String b;

    WeChatTasksManager$a(String p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.autoTask.WeChatTasksManager$a(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.WeChatTasksManager$a) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_2 = this.a;
        try {
            if (v1_2 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                String v6_11 = com.yunke.helper.autoTask.FailedTaskCacheManager.k();
                if (v6_11 > null) {
                    String v1_1 = new StringBuilder();
                    v1_1.append("已删除 ");
                    v1_1.append(v6_11);
                    v1_1.append(" 个非今天的失败任务");
                    com.yunke.util.j.a("WeChatTasksManager", v1_1.toString());
                }
                String v6_3 = this.b;
                this.a = 1;
                if (com.yunke.helper.autoTask.FailedTaskCacheManager.f(v6_3, this) == v0_0) {
                    return v0_0;
                }
            } else {
                if (v1_2 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (String v6_7) {
            String v6_8 = v6_7.getMessage();
            StringBuilder v0_3 = new StringBuilder();
            v0_3.append("失败任务处理异常: ");
            v0_3.append(v6_8);
            com.yunke.util.j.c("WeChatTasksManager", v0_3.toString());
        }
        return kotlin.Unit.INSTANCE;
    }
}
