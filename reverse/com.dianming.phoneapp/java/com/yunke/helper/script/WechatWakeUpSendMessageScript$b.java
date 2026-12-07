package com.yunke.helper.script;
final class WechatWakeUpSendMessageScript$b extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    int g;
    int h;
    synthetic Object i;
    final synthetic com.yunke.helper.script.WechatWakeUpSendMessageScript j;
    int k;

    WechatWakeUpSendMessageScript$b(com.yunke.helper.script.WechatWakeUpSendMessageScript p1, kotlin.coroutines.Continuation p2)
    {
        this.j = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.i = p2;
        this.k = (this.k | -2147483648);
        return this.j.e(0, 0, this);
    }
}
