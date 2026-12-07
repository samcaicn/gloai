package com.yunke.helper.script.notification;
final class WechatSendSmallRoutineManager$findFriend$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatSendSmallRoutineManager this$0;

    WechatSendSmallRoutineManager$findFriend$1(com.yunke.helper.script.notification.WechatSendSmallRoutineManager p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return this.this$0.findFriend(0, this);
    }
}
