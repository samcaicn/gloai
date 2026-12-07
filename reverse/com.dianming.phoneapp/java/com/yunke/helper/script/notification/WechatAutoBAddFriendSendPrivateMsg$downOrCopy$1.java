package com.yunke.helper.script.notification;
final class WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    synthetic Object result;
    final synthetic com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg this$0;

    WechatAutoBAddFriendSendPrivateMsg$downOrCopy$1(com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.helper.script.notification.WechatAutoBAddFriendSendPrivateMsg.access$downOrCopy(this.this$0, 0, this);
    }
}
