package com.yunke.rpa.business.newinteraction;
final class DanmuRecordUploader$waitCloudUuid$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    long J$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.rpa.business.newinteraction.a this$0;

    public DanmuRecordUploader$waitCloudUuid$1(com.yunke.rpa.business.newinteraction.a p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return com.yunke.rpa.business.newinteraction.a.a(this.this$0, 0, this);
    }
}
