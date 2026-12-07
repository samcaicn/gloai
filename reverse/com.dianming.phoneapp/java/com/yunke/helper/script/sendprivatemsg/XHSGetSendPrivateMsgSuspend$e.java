package com.yunke.helper.script.sendprivatemsg;
final class XHSGetSendPrivateMsgSuspend$e extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend c;
    int d;

    XHSGetSendPrivateMsgSuspend$e(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.b = p2;
        this.d = (this.d | -2147483648);
        return this.c.E(this);
    }
}
