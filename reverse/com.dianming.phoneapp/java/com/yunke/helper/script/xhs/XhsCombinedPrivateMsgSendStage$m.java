package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgSendStage$m extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage e;
    int f;

    XhsCombinedPrivateMsgSendStage$m(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage.p(this.e, 0, this);
    }
}
