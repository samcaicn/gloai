package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$x extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    boolean a;
    Object b;
    Object c;
    synthetic Object d;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage e;
    int f;

    XhsCombinedGuestStage$x(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.e = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.d = p2;
        this.f = (this.f | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.R(this.e, 0, this);
    }
}
