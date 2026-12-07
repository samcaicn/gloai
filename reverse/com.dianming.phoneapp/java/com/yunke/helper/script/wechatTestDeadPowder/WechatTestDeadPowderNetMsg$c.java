package com.yunke.helper.script.wechatTestDeadPowder;
final class WechatTestDeadPowderNetMsg$c extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    synthetic Object a;
    final synthetic com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg b;
    int c;

    WechatTestDeadPowderNetMsg$c(com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.a = p2;
        this.c = (this.c | -2147483648);
        return com.yunke.helper.script.wechatTestDeadPowder.WechatTestDeadPowderNetMsg.e(this.b, this);
    }
}
