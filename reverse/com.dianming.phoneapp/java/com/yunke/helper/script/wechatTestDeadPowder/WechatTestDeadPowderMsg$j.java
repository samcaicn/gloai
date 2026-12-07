package com.yunke.helper.script.wechatTestDeadPowder;
final class WechatTestDeadPowderMsg$j extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg b;
    int c;

    WechatTestDeadPowderMsg$j(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderMsg.p(this.b, this);
    }
}
