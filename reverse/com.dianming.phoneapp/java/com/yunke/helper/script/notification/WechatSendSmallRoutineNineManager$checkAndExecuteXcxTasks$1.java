package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager this$0;

    WechatSendSmallRoutineNineManager$checkAndExecuteXcxTasks$1(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p8)
    {
        this.result = p8;
        this.label = (this.label | -2147483648);
        return this.this$0.checkAndExecuteXcxTasks(0, 0, 0, 0, 0, this);
    }
}
