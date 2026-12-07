package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg c;
    int d;

    WechatVideoCommentSendPrivateMsg$g(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.f(this.c, 0, 0, this);
    }
}
