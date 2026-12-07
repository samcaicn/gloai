package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineManager this$0;

    WechatSendSmallRoutineManager$inputSmallRoutineToFilePageStart$1(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.inputSmallRoutineToFilePageStart(0, 0, 0, this);
    }
}
