package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$m extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    synthetic Object g;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage h;
    int i;

    XhsCombinedGuestStage$m(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.h = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.g = p2;
        this.i = (this.i | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.y(this.h, this);
    }
}
