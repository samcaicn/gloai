package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$r extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    boolean b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg d;
    int e;

    WechatVideoCommentSendPrivateMsg$r(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return this.d.b0(0, 0, this);
    }
}
