package com.yunke.helper.script.aiimg;
final class ByAi$tryFindByAiImageAndReturnString$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.aiimg.ByAi this$0;

    ByAi$tryFindByAiImageAndReturnString$1(com.yunke.helper.script.aiimg.ByAi p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p10)
    {
        this.result = p10;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.script.aiimg.ByAi.access$tryFindByAiImageAndReturnString(this.this$0, 0, 0, 0, 0, 0, 0, 0, this);
    }
}
