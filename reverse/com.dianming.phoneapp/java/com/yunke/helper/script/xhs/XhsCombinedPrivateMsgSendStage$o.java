package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgSendStage$o extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    boolean d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage f;
    int g;

    XhsCombinedPrivateMsgSendStage$o(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgSendStage p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return this.f.M(0, 0, 0, this);
    }
}
