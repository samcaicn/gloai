package com.yunke.helper.script.xhs;
final class XhsCombinedVideoCommentSendStage$c0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage b;
    int c;

    XhsCombinedVideoCommentSendStage$c0(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.a = p3;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.J(this.b, 0, this);
    }
}
