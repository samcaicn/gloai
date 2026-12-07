package com.yunke.module_base.vm;
final class BaseViewModel$httpRequest$2$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function3 {
    final synthetic kotlin.jvm.functions.Function1 $success;
    synthetic Object L$0;
    int label;

    public BaseViewModel$httpRequest$2$2$1$1(kotlin.jvm.functions.Function1 p1, kotlin.coroutines.Continuation p2)
    {
        this.$success = p1;
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), p2, ((kotlin.coroutines.Continuation) p3));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, Object p2, kotlin.coroutines.Continuation p3)
    {
        com.yunke.module_base.vm.BaseViewModel$httpRequest$2$2$1$1 v1_1 = new com.yunke.module_base.vm.BaseViewModel$httpRequest$2$2$1$1(this.$success, p3);
        v1_1.L$0 = p2;
        return v1_1.invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p3)
    {
        Object v0 = this.L$0;
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            br2.j("call to \'resume\' before \'invoke\' with coroutine");
            return 0;
        } else {
            kotlin.ResultKt.throwOnFailure(p3);
            this.$success.invoke(v0);
            return kotlin.Unit.INSTANCE;
        }
    }
}
