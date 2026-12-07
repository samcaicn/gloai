package com.yunke.helper.script.wework.weworkGroup;
final class WeworkSendGrowMsgScript$g extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript b;
    int c;

    WeworkSendGrowMsgScript$g(com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wework.weworkGroup.WeworkSendGrowMsgScript.c(this.b, this);
    }
}
