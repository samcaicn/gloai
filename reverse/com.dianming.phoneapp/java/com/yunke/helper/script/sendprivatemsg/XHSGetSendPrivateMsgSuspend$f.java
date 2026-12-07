package com.yunke.helper.script.sendprivatemsg;
final class XHSGetSendPrivateMsgSuspend$f extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    int c;
    int d;
    int e;
    synthetic Object f;
    final synthetic com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend g;
    int h;

    XHSGetSendPrivateMsgSuspend$f(com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend p1, kotlin.coroutines.Continuation p2)
    {
        this.g = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.f = p3;
        this.h = (this.h | -2147483648);
        return com.yunke.helper.script.sendprivatemsg.XHSGetSendPrivateMsgSuspend.g(this.g, 0, 0, 0, this);
    }
}
