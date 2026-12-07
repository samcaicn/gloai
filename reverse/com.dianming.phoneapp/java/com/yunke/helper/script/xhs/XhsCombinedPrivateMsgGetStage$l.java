package com.yunke.helper.script.xhs;
final class XhsCombinedPrivateMsgGetStage$l extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    boolean a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage c;
    int d;

    XhsCombinedPrivateMsgGetStage$l(com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return com.yunke.helper.script.xhs.XhsCombinedPrivateMsgGetStage.s(this.c, this);
    }
}
