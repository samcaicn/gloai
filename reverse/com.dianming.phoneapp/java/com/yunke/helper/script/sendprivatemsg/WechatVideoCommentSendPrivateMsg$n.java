package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$n extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    boolean a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg c;
    int d;

    WechatVideoCommentSendPrivateMsg$n(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.n(this.c, 0, this);
    }
}
