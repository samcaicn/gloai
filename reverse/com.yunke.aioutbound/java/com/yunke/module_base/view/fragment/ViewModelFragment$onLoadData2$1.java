package com.yunke.module_base.view.fragment;
final class ViewModelFragment$onLoadData2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;
    final synthetic com.yunke.module_base.view.fragment.ViewModelFragment this$0;

    public ViewModelFragment$onLoadData2$1(com.yunke.module_base.view.fragment.ViewModelFragment p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.module_base.view.fragment.ViewModelFragment$onLoadData2$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.module_base.view.fragment.ViewModelFragment$onLoadData2$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.this$0.setLoadData(0);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(100, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        this.this$0.loadData();
        return kotlin.Unit.INSTANCE;
    }
}
