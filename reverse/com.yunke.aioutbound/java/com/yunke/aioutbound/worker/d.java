package com.yunke.aioutbound.worker;
public final class d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.worker.VoiceFileGeneratorWorker this$0;

    public d(com.yunke.aioutbound.worker.VoiceFileGeneratorWorker p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.doWork(this);
    }
}
