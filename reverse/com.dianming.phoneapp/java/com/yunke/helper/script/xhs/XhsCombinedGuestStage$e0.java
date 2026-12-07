package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$e0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    boolean e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage g;
    int h;

    XhsCombinedGuestStage$e0(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.f = p3;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.d0(this.g, 0, 0, this);
    }
}
