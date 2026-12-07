package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage f;
    int g;

    XhsCombinedGuestStage$j(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.e = p3;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.r(this.f, 0, 0, this);
    }
}
