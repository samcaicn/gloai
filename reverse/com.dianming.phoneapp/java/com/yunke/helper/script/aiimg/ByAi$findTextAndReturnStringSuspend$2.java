package com.yunke.helper.script.aiimg;
final class ByAi$findTextAndReturnStringSuspend$2 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.aiimg.ByAi this$0;

    ByAi$findTextAndReturnStringSuspend$2(com.yunke.helper.script.aiimg.ByAi p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p18)
    {
        this.result = p18;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.script.aiimg.ByAi.access$findTextAndReturnStringSuspend(this.this$0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, this);
    }
}
