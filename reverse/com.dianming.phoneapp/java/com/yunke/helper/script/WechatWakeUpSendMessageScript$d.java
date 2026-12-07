package com.yunke.helper.script;
final class WechatWakeUpSendMessageScript$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.helper.script.WechatWakeUpSendMessageScript c;
    int d;

    WechatWakeUpSendMessageScript$d(com.yunke.helper.script.WechatWakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p3)
    {
        this.b = p3;
        this.d = (this.d | -2147483648);
        return this.c.g(0, 0, this);
    }
}
