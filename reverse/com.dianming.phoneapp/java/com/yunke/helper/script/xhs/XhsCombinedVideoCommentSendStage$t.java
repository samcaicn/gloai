package com.yunke.helper.script.xhs;
final class XhsCombinedVideoCommentSendStage$t extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage b;
    int c;

    XhsCombinedVideoCommentSendStage$t(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.y(this.b, this);
    }
}
