package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineNineManager$inputEditView$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager this$0;

    WechatSendSmallRoutineNineManager$inputEditView$1(com.yunke.helper.script.notification.WechatSendSmallRoutineNineManager p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.inputEditView(0, this);
    }
}
