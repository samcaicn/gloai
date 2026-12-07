package com.yunke.helper.script.notification;
final class WechatAutoBAddFriendSendPrivateMsg$sendMessage$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    boolean Z$0;
    boolean Z$1;
    boolean Z$2;
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg this$0;

    WechatAutoBAddFriendSendPrivateMsg$sendMessage$1(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p9)
    {
        this.result = p9;
        this.label = (this.label | -2147483648);
        return this.this$0.sendMessage(0, 0, 0, 0, 0, 0, this);
    }
}
