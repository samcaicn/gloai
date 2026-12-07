package com.yunke.lib_common.manage;
final class DelayManage$execute$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $time;
    final synthetic kotlin.jvm.functions.Function0 $tryBlock;
    int label;

    public DelayManage$execute$1(long p1, kotlin.jvm.functions.Function0 p3, kotlin.coroutines.Continuation p4)
    {
        this.$time = p1;
        this.$tryBlock = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.lib_common.manage.DelayManage$execute$1(this.$time, this.$tryBlock, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_common.manage.DelayManage$execute$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_common.manage.DelayManage$execute$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.ResultKt.throwOnFailure(p7);
            int v4_1 = this.$time;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(v4_1, this) != v0) {
                kotlinx.coroutines.MainCoroutineDispatcher v7_2 = kotlinx.coroutines.Dispatchers.getMain();
                com.yunke.lib_common.manage.DelayManage$execute$1$1 v1_1 = new com.yunke.lib_common.manage.DelayManage$execute$1$1(this.$tryBlock, 0);
                this.label = 2;
                if (kotlinx.coroutines.BuildersKt.withContext(v7_2, v1_1, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.ResultKt.throwOnFailure(p7);
            } else {
                if (v1_2 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(p7);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
