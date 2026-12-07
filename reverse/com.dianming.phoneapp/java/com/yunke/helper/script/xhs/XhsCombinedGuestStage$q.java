package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$q extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage g;
    int h;

    XhsCombinedGuestStage$q(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.f = p2;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.J(this.g, 0, this);
    }
}
