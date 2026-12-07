package com.yunke.helper.script.xhs;
final class XhsCombinedGuestStage$j0 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedGuestStage b;
    int c;

    XhsCombinedGuestStage$j0(com.yunke.helper.script.xhs.XhsCombinedGuestStage p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedGuestStage.l0(this.b, 0, this);
    }
}
