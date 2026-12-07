package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgSendStage$n extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    int b;
    int c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage f;
    int g;

    XhsCombinedPrivateMsgSendStage$n(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.q(this.f, 0, 0, this);
    }
}
