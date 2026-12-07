package com.yunke.helper.script.notification;
final class WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg this$0;

    WechatAutoBAddFriendSendPrivateMsg$startTaskTo$1(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.result = p3;
        this.label = (this.label | -2147483648);
        return this.this$0.startTaskTo(0, 0, this);
    }
}
