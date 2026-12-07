package com.yunke.helper.script.sendprivatemsg;
final class TiktokVideoCommentSendPrivateMsg$r extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    synthetic Object c;
    final synthetic com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg d;
    int e;

    TiktokVideoCommentSendPrivateMsg$r(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.c = p2;
        this.e = (this.e | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.s(this.d, this);
    }
}
