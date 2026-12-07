package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$i extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    int d;
    synthetic Object e;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage f;
    int g;

    XhsCombinedGuestStage$i(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.f = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.e = p2;
        this.g = (this.g | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.p(this.f, 0, this);
    }
}
