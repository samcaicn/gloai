package com.yunke.helper.script.sendprivatemsg;
final class WechatVideoCommentSendPrivateMsg$l extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg d;
    int e;

    WechatVideoCommentSendPrivateMsg$l(com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.WechatVideoCommentSendPrivateMsg.k(this.d, this);
    }
}
