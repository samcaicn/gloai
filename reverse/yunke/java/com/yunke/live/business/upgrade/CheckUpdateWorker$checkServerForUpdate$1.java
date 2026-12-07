package com.yunke.live.business.upgrade;
final class CheckUpdateWorker$checkServerForUpdate$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.business.upgrade.CheckUpdateWorker this$0;

    public CheckUpdateWorker$checkServerForUpdate$1(com.yunke.live.business.upgrade.CheckUpdateWorker p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.live.business.upgrade.CheckUpdateWorker.access$checkServerForUpdate(this.this$0, this);
    }
}
