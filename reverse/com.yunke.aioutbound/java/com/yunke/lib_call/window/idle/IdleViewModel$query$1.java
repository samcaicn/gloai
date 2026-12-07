package com.yunke.lib_call.window.idle;
final class IdleViewModel$query$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    final synthetic long $id;
    int label;
    final synthetic com.yunke.lib_call.window.idle.IdleViewModel this$0;

    public IdleViewModel$query$1(com.yunke.lib_call.window.idle.IdleViewModel p1, long p2, kotlin.coroutines.Continuation p4)
    {
        this.this$0 = p1;
        this.$id = p2;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        return new com.yunke.lib_call.window.idle.IdleViewModel$query$1(this.this$0, this.$id, p5);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.idle.IdleViewModel$query$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p4);
            this.this$0.getCallRecordLd().postValue(com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(this.$id));
            return kotlin.Unit.INSTANCE;
        }
    }
}
