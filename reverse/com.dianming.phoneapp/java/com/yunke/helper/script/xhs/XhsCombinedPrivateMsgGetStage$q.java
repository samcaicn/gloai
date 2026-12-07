package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgGetStage$q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    boolean c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage e;
    int f;

    XhsCombinedPrivateMsgGetStage$q(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return this.e.p0(0, 0, 0, this);
    }
}
