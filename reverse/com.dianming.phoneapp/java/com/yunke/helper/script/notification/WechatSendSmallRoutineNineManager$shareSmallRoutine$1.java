package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$shareSmallRoutine$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    double D$0;
    float F$0;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager this$0;

    WechatSendSmallRoutineNineManager$shareSmallRoutine$1(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p7)
    {
        this.result = p7;
        this.label = (this.label | -2147483648);
        return this.this$0.shareSmallRoutine(0, 0, 0, 0, this);
    }
}
