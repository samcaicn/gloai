package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg e;
    int f;

    WechatVideoCommentSendPrivateMsg$d(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.E(this);
    }
}
