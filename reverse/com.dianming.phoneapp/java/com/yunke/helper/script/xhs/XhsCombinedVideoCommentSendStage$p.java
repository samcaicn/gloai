package com.yunke.helper.script.xhs;
final class XhsCombinedVideoCommentSendStage$p extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage c;
    int d;

    XhsCombinedVideoCommentSendStage$p(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.v(this.c, this);
    }
}
