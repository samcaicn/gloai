package com.yunke.module_base.vm;
final class BaseViewModel$requestComplete$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.module_base.vm.BaseViewModel this$0;

    public BaseViewModel$requestComplete$1(com.yunke.module_base.vm.BaseViewModel p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return com.yunke.module_base.vm.BaseViewModel.requestComplete$suspendImpl(this.this$0, 0, 0, this);
    }
}
