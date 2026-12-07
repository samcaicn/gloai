package com.yunke.helper.script.xhs;
final class XhsCombinedVideoCommentSendStage$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage c;
    int d;

    XhsCombinedVideoCommentSendStage$e(com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedVideoCommentSendStage.i(this.c, this);
    }
}
