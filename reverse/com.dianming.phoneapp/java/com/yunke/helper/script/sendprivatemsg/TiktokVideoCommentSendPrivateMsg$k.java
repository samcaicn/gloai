package com.yunke.helper.script.sendprivatemsg;
final class TiktokVideoCommentSendPrivateMsg$k extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg c;
    int d;

    TiktokVideoCommentSendPrivateMsg$k(com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.TiktokVideoCommentSendPrivateMsg.k(this.c, 0, this);
    }
}
