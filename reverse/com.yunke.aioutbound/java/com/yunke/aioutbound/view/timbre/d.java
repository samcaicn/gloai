package com.yunke.aioutbound.view.timbre;
public final class d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.aioutbound.view.timbre.RecordSoundViewModel this$0;

    public d(com.yunke.aioutbound.view.timbre.RecordSoundViewModel p1, kotlin.coroutines.jvm.internal.ContinuationImpl p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.aioutbound.view.timbre.RecordSoundViewModel.b(this.this$0, this);
    }
}
